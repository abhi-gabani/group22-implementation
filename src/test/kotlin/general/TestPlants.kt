import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Simulator
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Grape
import de.unisaarland.cs.se.selab.tile.Tile
import de.unisaarland.cs.se.selab.tile.Tick
import kotlin.test.Test

class TestPlantsMockito {

    @Test
    fun testReduceSoilMoistureCallsTileMethod() {
        // 1. Mock dependencies
        val mockEnvironment: Environment = mock()
        val mockTile1: PlantationTile = mock()

        // 2. Define mock behavior
        whenever(mockEnvironment.getAllTiles()).thenReturn(listOf(mockTile1))
        whenever(mockTile1.plant).thenReturn(Grape())
        // 3. Create simulator with mocked environment
        val simulator = Simulator(mockEnvironment, Tick(0, 0, 0))

        // 4. Call method under test
        simulator.reduceSoilMoisture()

        // 5. Verify interaction
        verify(mockTile1).reduceMoisture(100)
    }
}
