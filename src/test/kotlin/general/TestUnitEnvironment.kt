package general

import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Simulator
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.Grape
import de.unisaarland.cs.se.selab.tile.Month
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Wheat
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.mockito.Mockito.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import java.io.PrintWriter
import java.io.StringWriter
import kotlin.test.Test

class TestUnitEnvironment {
    private lateinit var mockEnvironment: Environment
    private lateinit var mockTile1: PlantationTile
    private lateinit var mockTile2: PlantationTile
    private lateinit var mockTile3: FieldTile
    private lateinit var mockTile4: FieldTile
    private lateinit var tick: Tick

    @BeforeEach
    fun setup() {
        mockEnvironment = mock()
        mockTile1 = mock()
        mockTile2 = mock()
        mockTile3 = mock()
        mockTile4 = mock()
        tick = mock()

        whenever(mockEnvironment.getAllTiles()).thenReturn(listOf(mockTile1, mockTile2, mockTile3, mockTile4))
        whenever(tick.currentTick).thenReturn(1)
        whenever(tick.currentYearTick).thenReturn(1)
        whenever(mockEnvironment.tick).thenReturn(tick)

        whenever(mockTile1.plant).thenReturn(Grape())
        whenever(mockTile1.moisture).thenReturn(50)
        whenever(mockTile2.plant).thenReturn(null)
        whenever(mockTile2.moisture).thenReturn(50)
        whenever(mockTile3.plant).thenReturn(Wheat())
        whenever(mockTile3.moisture).thenReturn(50)
        whenever(mockTile4.plant).thenReturn(null)
        whenever(mockTile4.moisture).thenReturn(50)
    }

    @Test
    fun testReduceSoilMoistureCallsTileMethod() {
        val sw = StringWriter()
        val pw = PrintWriter(sw, true)
        Logger.getInstance().output = pw

        val simulator = Simulator(mockEnvironment, Tick(0, 1, 1))

        simulator.reduceSoilMoisture()

        verify(mockTile1).reduceMoisture(100)
        verify(mockTile2).reduceMoisture(70)
        verify(mockTile3).reduceMoisture(100)
        verify(mockTile4).reduceMoisture(70)

        val logOutput = sw.toString()
        assertTrue(
            logOutput
                .contains(
                    "[INFO] Soil Moisture: " +
                        "The soil moisture is below threshold in 1 FIELD and 1 PLANTATION tiles."
                )
        )
    }

    @Test
    fun testResetSunlightAllTiles() {
        val simulator = Simulator(mockEnvironment, tick)

        simulator.resetSunLightAllTiles()

        verify(mockTile1).resetSunlight(Month.JANUARY)
        verify(mockTile1).resetSunlight(Month.JANUARY)
        verify(mockTile1).resetSunlight(Month.JANUARY)
        verify(mockTile1).resetSunlight(Month.JANUARY)

        whenever(mockTile1.sunlight).thenReturn(98)
    }
}
