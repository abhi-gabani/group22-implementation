package general

import de.unisaarland.cs.se.selab.entity.Cloud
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
import kotlin.test.assertEquals

class SimulatorTestUnit {
    private lateinit var mockEnvironment: Environment
    private lateinit var mockTile1: PlantationTile
    private lateinit var mockTile2: PlantationTile
    private lateinit var mockTile3: FieldTile
    private lateinit var mockTile4: FieldTile
    private lateinit var tick: Tick

    private lateinit var mockCloud1: Cloud
    private lateinit var mockCloud2: Cloud

    @BeforeEach
    fun setup() {
        mockEnvironment = mock()
        mockTile1 = mock()
        mockTile2 = mock()
        mockTile3 = mock()
        mockTile4 = mock()
        tick = Tick(Month.JANUARY.firstTick, Month.JANUARY.secondTick, Month.JANUARY.secondTick)
        mockCloud1 = mock()
        mockCloud2 = mock()

        whenever(mockEnvironment.getAllTiles()).thenReturn(listOf(mockTile1, mockTile2, mockTile3, mockTile4))
        whenever(mockEnvironment.getAllPlantableTiles()).thenReturn(listOf(mockTile1, mockTile2, mockTile3, mockTile4))
        whenever(mockEnvironment.clouds).thenReturn(mutableListOf(mockCloud1, mockCloud2))
        whenever(mockEnvironment.tick).thenReturn(tick)
        whenever(mockTile1.plant).thenReturn(Grape())
        whenever(mockTile1.id).thenReturn(1)
        whenever(mockTile1.sunlight).thenReturn(Month.JANUARY.sunlightHours)
        whenever(mockTile1.moisture).thenReturn(50)
        whenever(mockTile2.sunlight).thenReturn(Month.JANUARY.sunlightHours)
        whenever(mockTile2.plant).thenReturn(null)
        whenever(mockTile2.id).thenReturn(2)
        whenever(mockTile2.moisture).thenReturn(50)
        whenever(mockTile3.plant).thenReturn(Wheat())
        whenever(mockTile3.id).thenReturn(3)
        whenever(mockTile3.sunlight).thenReturn(Month.JANUARY.sunlightHours)
        whenever(mockTile3.moisture).thenReturn(50)
        whenever(mockTile4.plant).thenReturn(null)
        whenever(mockTile4.id).thenReturn(4)
        whenever(mockTile4.sunlight).thenReturn(Month.JANUARY.sunlightHours)
        whenever(mockTile4.moisture).thenReturn(50)

        whenever(mockCloud1.location).thenReturn(mockTile1)
        whenever(mockCloud1.id).thenReturn(1)
        whenever(mockCloud2.location).thenReturn(mockTile4)
        whenever(mockCloud2.id).thenReturn(2)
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
        verify(mockTile2).resetSunlight(Month.JANUARY)
        verify(mockTile3).resetSunlight(Month.JANUARY)
        verify(mockTile4).resetSunlight(Month.JANUARY)

        assertEquals(mockTile1.sunlight, 98)
        assertEquals(mockTile2.sunlight, 98)
        assertEquals(mockTile3.sunlight, 98)
        assertEquals(mockTile4.sunlight, 98)
    }

//    @Test
//    fun testFinalReduceSunlight() {
//        tick = mock()
//        whenever(tick.currentYearTick).thenReturn(7)
//        whenever(tick.currentTick).thenReturn(7)
//        val simulator = Simulator(mockEnvironment, tick)
//        simulator.resetSunLightAllTiles()
//
//        simulator.finalReduceSunlight()
//
//        verify(mockTile1).reduceSunlight(50)
//        verify(mockTile4).reduceSunlight(50)
//    }
}
