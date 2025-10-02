package general

import de.unisaarland.cs.se.selab.incident.BasicIncidentProperties
import de.unisaarland.cs.se.selab.incident.CityExpansionIncident
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileProperties
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.Direction
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.TileShape
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.ArgumentCaptor
import org.mockito.Mockito.RETURNS_DEEP_STUBS
import org.mockito.Mockito.mock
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
}
