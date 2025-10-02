package general

import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.incident.BasicIncidentProperties
import de.unisaarland.cs.se.selab.incident.CloudFormationIncident
import de.unisaarland.cs.se.selab.logger.Logger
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
import org.mockito.Mockito
import org.mockito.Mockito.RETURNS_DEEP_STUBS
import org.mockito.Mockito.mock
import org.mockito.Mockito.never
import org.mockito.Mockito.`when`
import org.mockito.kotlin.verify
import kotlin.test.assertFalse

class TestCloudFormation {
    private lateinit var env: Environment
    private lateinit var tick: Tick

    private fun <T> capture(captor: ArgumentCaptor<T>): T = captor.capture()
    private fun <T> any(type: Class<T>): T = Mockito.any<T>(type)

    @BeforeEach
    fun setup() {
        env = mock(Environment::class.java, RETURNS_DEEP_STUBS)
        tick = mock(Tick::class.java)
        `when`(env.tick).thenReturn(tick)
    }

    @Test
    fun `wrong tick is no-op`() {
        val t = BasicTile(BasicTileProperties(7, Coordinate(2, 2), TileShape.SQUARE), BasicTileType.ROAD, false, null)
        val p = BasicIncidentProperties(id = 9, tick = 10, duration = 1, location = t, radius = 1)
        val incident = CloudFormationIncident(p, amount = 2)

        `when`(tick.simulationTick).thenReturn(9)

        val sw = java.io.StringWriter()
        Logger.getInstance().output = java.io.PrintWriter(sw, true)

        incident.tick(env)

        // nothing invoked
        verify(env, never()).addCloud(any(Cloud::class.java))
        verify(env, never()).removeIncident(incident)
        assertFalse(sw.toString().contains("CLOUD_CREATION"))
    }

    @Test
    fun `forms cloud on non-village tile and logs`() {
        val t = BasicTile(BasicTileProperties(11, Coordinate(0, 0), TileShape.SQUARE), BasicTileType.ROAD, false, null)
        val t12props = BasicTileProperties(12, Coordinate(0, 1), TileShape.SQUARE)
        val n = BasicTile(t12props, BasicTileType.VILLAGE, false, null)
        t.neighbours[Direction.DEG_0] = n
        val p = BasicIncidentProperties(id = 10, tick = 5, duration = 3, location = t, radius = 0)
        val incident = CloudFormationIncident(p, amount = 2)
        `when`(tick.simulationTick).thenReturn(5)
        val sw = java.io.StringWriter()
        Logger.getInstance().output = java.io.PrintWriter(sw, true)

        incident.tick(env)

        val cloudCap: ArgumentCaptor<Cloud> = ArgumentCaptor.forClass(Cloud::class.java)
        verify(env).addCloud(capture(cloudCap))
        verify(env).removeIncident(incident)
        kotlin.test.assertEquals(t.coordinate, cloudCap.value.location.coordinate)
        val log = sw.toString()
        kotlin.test.assertTrue(log.contains("CLOUD_CREATION"))
        kotlin.test.assertTrue(log.contains("0"))
    }
}
