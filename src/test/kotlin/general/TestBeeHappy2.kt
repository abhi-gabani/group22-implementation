package general

import de.unisaarland.cs.se.selab.incident.BasicIncidentProperties
import de.unisaarland.cs.se.selab.incident.BeeHappyIncident
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BFS
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Tick
import org.mockito.Mockito.mock
import org.mockito.Mockito.mockStatic
import org.mockito.Mockito.never
import org.mockito.kotlin.any
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import kotlin.test.Test

class TestBeeHappy2 {

    @Test
    fun `Bee Happy does nothing when simulationTick does not match`() {
        // mocking the Environment first
        val env = mock<Environment>()
        val tick = mock<Tick>()

        whenever(tick.currentTick).thenReturn(10)
        whenever(tick.simulationTick).thenReturn(99)
        whenever(env.tick).thenReturn(tick)

        // creating a mock Tile for meadow
        val center = mock<BasicTile>()
        whenever(center.id).thenReturn(500)
        whenever(center.type).thenReturn(BasicTileType.MEADOW)

        // incident which should take place in tick 42
        val p = BasicIncidentProperties(0, 1, 42, center, 2)
        val incident = BeeHappyIncident(p, 5.0f)

        // mocking the static bfs and logger
        mockStatic(BFS::class.java).use { bfsStatic ->
            mockStatic(Logger::class.java).use { loggerStatic ->

                // executing the tick method of incident to see that it is not applied
                incident.tick(env)

                // No BFS calls should be made, no log, no removal
                bfsStatic.verifyNoInteractions()
                loggerStatic.verifyNoInteractions()
                verify(env, never()).removeIncident(any())
            }
        }
    }
}
