package general

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.tile.Almond
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tick
import org.junit.jupiter.api.BeforeEach
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AlmondTest {

    private lateinit var almond: Almond
    private lateinit var tick: Tick
    private lateinit var plantationTile: PlantationTile

    @BeforeEach
    fun setup() {
        almond = Almond()
        tick = mock()
        plantationTile = mock {
            on { permanentlyDead } doReturn false
            on { plant } doReturn almond
        }
    }

    // isActionRequired() tests

    @Test
    fun `HARVESTING required between harvest weeks`() {
        whenever(tick.currentTick).thenReturn(almond.harvestWeeks.first())
        assertTrue(almond.isActionRequired(ActionType.HARVESTING, plantationTile, tick))

        whenever(tick.currentTick).thenReturn(almond.harvestWeeks.max() + 1)
        assertTrue(almond.isActionRequired(ActionType.HARVESTING, plantationTile, tick))

        whenever(tick.currentTick).thenReturn(almond.harvestWeeks.max() + 5)
        assertFalse(almond.isActionRequired(ActionType.HARVESTING, plantationTile, tick))
    }

    @Test
    fun `IRRIGATING required when moisture below requirement`() {
        whenever(plantationTile.moisture).thenReturn(0)
        whenever(plantationTile.capacity).thenReturn(200)
        whenever(tick.currentTick).thenReturn(1)
        assertTrue(almond.isActionRequired(ActionType.IRRIGATING, plantationTile, tick))

        whenever(plantationTile.moisture).thenReturn(almond.moistureRequired)
        assertFalse(almond.isActionRequired(ActionType.IRRIGATING, plantationTile, tick))

        whenever(plantationTile.moisture).thenReturn(50)
        whenever(plantationTile.capacity).thenReturn(50)
        assertFalse(almond.isActionRequired(ActionType.IRRIGATING, plantationTile, tick))
    }

    @Test
    fun `MOWING required only on mowing weeks and not after animal attack`() {
        val firstMowWeek = almond.mowingWeeks.first()
        almond.lastAnimalAttack = Tick(100, 99, 99)
        whenever(tick.currentTick).thenReturn(firstMowWeek)
        assertTrue(almond.isActionRequired(ActionType.MOWING, plantationTile, tick))

        // simulate animal attack on the same week → mowing not required
        almond.lastAnimalAttack = Tick(firstMowWeek, firstMowWeek, firstMowWeek)
        whenever(tick.currentTick).thenReturn(firstMowWeek)
        assertFalse(almond.isActionRequired(ActionType.MOWING, plantationTile, tick))
    }

    @Test
    fun `no action required when permanently dead`() {
        whenever(plantationTile.permanentlyDead).thenReturn(true)
        whenever(tick.currentTick).thenReturn(almond.harvestWeeks.first())
        assertFalse(almond.isActionRequired(ActionType.HARVESTING, plantationTile, tick))
    }

    //  applyHarvestDelayDamage()

    @Test
    fun `harvest reduces at last harvest week`() {
        val lastWeek = almond.harvestWeeks.max()
        whenever(tick.currentTick).thenReturn(lastWeek)

        val before = almond.harvestPerTile
        val changed = almond.applyHarvestDelayDamage(tick)

        assertTrue(changed)
        assertEquals((before * 0.9).toLong(), almond.harvestPerTile)
    }

    @Test
    fun `harvest becomes zero after last harvest week plus one`() {
        val week = almond.harvestWeeks.max() + 1
        whenever(tick.currentTick).thenReturn(week)

        val changed = almond.applyHarvestDelayDamage(tick)

        assertTrue(changed)
        assertEquals(0, almond.harvestPerTile)
    }

    // harvestInitialize tests

    @Test
    fun `harvestInitialize reduces harvest on lastHarvest plus one`() {
        val week = almond.harvestWeeks.max() + 1
        whenever(tick.currentTick).thenReturn(week)

        val before = almond.harvestPerTile
        almond.harvestInitialize(tick)

        assertEquals((before * 0.9).toLong(), almond.harvestPerTile)
        assertEquals((before * 0.9).toLong(), almond.lastTickHarvestEstimate[-1])
    }

    @Test
    fun `harvestInitialize does nothing beyond lastHarvest plus two`() {
        val week = almond.harvestWeeks.max() + 5
        whenever(tick.currentTick).thenReturn(week)

        val before = almond.harvestPerTile
        almond.harvestInitialize(tick)

        assertEquals(before, almond.harvestPerTile)
    }
}
