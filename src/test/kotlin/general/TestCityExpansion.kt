package general

import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.incident.BasicIncidentProperties
import de.unisaarland.cs.se.selab.incident.CityExpansionIncident
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileProperties
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.Direction
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.TileShape
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.ArgumentCaptor
import org.mockito.Mockito.RETURNS_DEEP_STUBS
import org.mockito.Mockito.mock
import org.mockito.Mockito.never
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`
import kotlin.test.assertEquals

class TestCityExpansion {
    private lateinit var env: Environment
    private lateinit var tick: Tick

    private fun <T> capture(captor: ArgumentCaptor<T>): T = captor.capture()

    @BeforeEach
    fun setup() {
        env = mock(Environment::class.java, RETURNS_DEEP_STUBS)
        tick = mock(Tick::class.java)
        `when`(env.tick).thenReturn(tick)
    }

    @Test
    fun `incident triggers and replaces tile with village`() {
        // real old tile
        val coord = Coordinate(1, 2)
        val oldProps = BasicTileProperties(99, coord, TileShape.SQUARE)
        val oldTile = BasicTile(oldProps, BasicTileType.ROAD, false, null)

        // incident with real location
        val p = BasicIncidentProperties(id = 1, tick = 5, duration = 0, location = oldTile, radius = null)
        val incident = CityExpansionIncident(p)

        `when`(tick.simulationTick).thenReturn(5)

        // run
        incident.tick(env)

        // capture the tile added to env
        val captor: ArgumentCaptor<BasicTile> = ArgumentCaptor.forClass(BasicTile::class.java)
        verify(env).addTile(capture(captor))
        verify(env).removeIncident(incident)

        val newTile = captor.value
        assertEquals(BasicTileType.VILLAGE, newTile.type)
        assertEquals(99, newTile.id)
        assertEquals(coord, newTile.coordinate)
    }

    @Test
    fun `neighbors rewired to new village`() {
        val coord = Coordinate(0, 0)
        val old = BasicTile(BasicTileProperties(1, coord, TileShape.SQUARE), BasicTileType.ROAD, false, null)
        val n1 = BasicTile(BasicTileProperties(2, Coordinate(0, 1), TileShape.SQUARE), BasicTileType.ROAD, false, null)
        val n2 = BasicTile(BasicTileProperties(3, Coordinate(1, 0), TileShape.SQUARE), BasicTileType.ROAD, false, null)

        // symmetric neighbor maps
        old.setNeighbours(hashMapOf(Direction.DEG_0 to n1, Direction.DEG_90 to n2))
        n1.setNeighbours(hashMapOf(Direction.DEG_180 to old))
        n2.setNeighbours(hashMapOf(Direction.DEG_270 to old))

        `when`(env.tick.simulationTick).thenReturn(5)
        val p = BasicIncidentProperties(10, 0, 5, old, null)
        CityExpansionIncident(p).tick(env)

        val captor: ArgumentCaptor<BasicTile> = ArgumentCaptor.forClass(BasicTile::class.java)
        verify(env).addTile(capture(captor))
        val newTile = captor.value

        assertEquals(newTile, n1.getNeighboursHashMap()[Direction.DEG_180])
        assertEquals(newTile, n2.getNeighboursHashMap()[Direction.DEG_270])
        assertEquals(setOf(n1, n2).toSet(), newTile.getNeighboursHashMap().values.toSet())
    }

    @Test
    fun `does nothing on wrong tick`() {
        val coord = Coordinate(2, 2)
        val old = BasicTile(BasicTileProperties(5, coord, TileShape.SQUARE), BasicTileType.ROAD, false, null)

        val p = BasicIncidentProperties(id = 21, tick = 10, duration = 0, location = old, radius = null)
        val incident = CityExpansionIncident(p)

        // wrong tick
        `when`(tick.simulationTick).thenReturn(9)

        val sw = java.io.StringWriter()
        Logger.getInstance().output = java.io.PrintWriter(sw, true)

        incident.tick(env)

        // no removal
        verify(env, never()).removeIncident(incident)
        // no CITY_EXPANSION log
        assertFalse(sw.toString().contains("CITY_EXPANSION"))
    }

    @Test
    fun `clouds on old tile dissipate and are logged`() {
        val coord = Coordinate(0, 0)
        val old = BasicTile(BasicTileProperties(1, coord, TileShape.SQUARE), BasicTileType.ROAD, false, null)

        // clouds: two on old tile, one elsewhere
        val cloud1 = mock(Cloud::class.java).apply {
            `when`(id).thenReturn(7)
            `when`(location).thenReturn(old)
        }
        val cloud2 = mock(Cloud::class.java).apply {
            `when`(id).thenReturn(8)
            `when`(location).thenReturn(old)
        }
        val props = BasicTileProperties(2, Coordinate(1, 1), TileShape.SQUARE)
        val otherTile = BasicTile(props, BasicTileType.ROAD, false, null)
        val cloudElse = mock(Cloud::class.java).apply {
            `when`(id).thenReturn(9)
            `when`(location).thenReturn(otherTile)
        }
        `when`(env.clouds).thenReturn(mutableListOf(cloud1, cloud2, cloudElse))

        `when`(tick.simulationTick).thenReturn(5)
        val p = BasicIncidentProperties(id = 22, tick = 5, duration = 0, location = old, radius = null)

        val sw = java.io.StringWriter()
        Logger.getInstance().output = java.io.PrintWriter(sw, true)

        val instance = CityExpansionIncident(p)
        instance.tick(env)

        // clouds on old tile dissipated
        verify(cloud1).dissipate(env)
        verify(cloud2).dissipate(env)
        verify(cloudElse, never()).dissipate(env)

        // incident completed
        verify(env).removeIncident(instance)

        // logs include dissipations and incident
        val log = sw.toString()
        assertTrue(log.contains("got stuck on tile"))
        assertTrue(log.contains("CITY_EXPANSION"))

        val captor: ArgumentCaptor<BasicTile> = ArgumentCaptor.forClass(BasicTile::class.java)
        verify(env).addTile(capture(captor))
        assertEquals(BasicTileType.VILLAGE, captor.value.type)
        assertEquals(old.id, captor.value.id)
    }
}
