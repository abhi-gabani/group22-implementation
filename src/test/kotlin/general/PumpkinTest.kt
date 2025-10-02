package general

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Pumpkin
import de.unisaarland.cs.se.selab.tile.Tick
import org.junit.jupiter.api.BeforeEach
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PumpkinTest {

    private lateinit var pumpkin: Pumpkin
    private lateinit var tick: Tick
    private lateinit var plantationTile: PlantationTile

    @BeforeEach
    fun setup() {
        pumpkin = Pumpkin()
        tick = mock()
        plantationTile = mock {
            on { plant } doReturn pumpkin
        }
    }

    // --- SOWING checks ---

    @Test
    fun `SOWING required at sowing min and up to +2, not beyond`() {
        val sowMin = pumpkin.sowingWeeks.min()
        val sowMax = pumpkin.sowingWeeks.max()

        whenever(tick.currentYearTick).thenReturn(sowMin)
        assertTrue(pumpkin.isActionRequired(ActionType.SOWING, plantationTile, tick))

        whenever(tick.currentYearTick).thenReturn(sowMax + 2)
        assertTrue(pumpkin.isActionRequired(ActionType.SOWING, plantationTile, tick))

        whenever(tick.currentYearTick).thenReturn(sowMax + 3)
        assertFalse(pumpkin.isActionRequired(ActionType.SOWING, plantationTile, tick))
    }

    // --- WEEDING checks ---

    @Test
    fun `WEEDING not required before sowing, required on weeding weeks after sowingApplied`() {
        whenever(tick.currentTick).thenReturn(10)
        assertFalse(pumpkin.isActionRequired(ActionType.WEEDING, plantationTile, tick))

        val sowTick = 10
        val tickForSow: Tick = mock { on { currentTick } doReturn sowTick }
        pumpkin.sowingApplied(tickForSow)

        val expectedWeeding = sowTick + 2
        val first = pumpkin.weedingWeeks.first()
        assertEquals(expectedWeeding, first)

        whenever(tick.currentTick).thenReturn(expectedWeeding)
        assertTrue(pumpkin.isActionRequired(ActionType.WEEDING, plantationTile, tick))

        whenever(tick.currentTick).thenReturn(expectedWeeding - 1)
        assertFalse(pumpkin.isActionRequired(ActionType.WEEDING, plantationTile, tick))
    }

    // --- IRRIGATING checks ---

    @Test
    fun `IRRIGATING required when moisture below requirement and not at capacity, otherwise not`() {
        whenever(plantationTile.moisture).thenReturn(0)
        whenever(plantationTile.capacity).thenReturn(200)
        whenever(tick.currentYearTick).thenReturn(1)
        assertTrue(pumpkin.isActionRequired(ActionType.IRRIGATING, plantationTile, tick))

        whenever(plantationTile.moisture).thenReturn(pumpkin.moistureRequired)
        assertFalse(pumpkin.isActionRequired(ActionType.IRRIGATING, plantationTile, tick))

        whenever(plantationTile.moisture).thenReturn(50)
        whenever(plantationTile.capacity).thenReturn(50)
        assertFalse(pumpkin.isActionRequired(ActionType.IRRIGATING, plantationTile, tick))
    }

    @Test
    fun `IRRIGATING returns false when parentTile is null`() {
        whenever(tick.currentYearTick).thenReturn(1)
        assertFalse(pumpkin.isActionRequired(ActionType.IRRIGATING, null, tick))
    }

    // --- HARVESTING checks ---

    @Test
    fun `HARVESTING required inside harvest window and up to +2, not beyond`() {
        val harvestMin = pumpkin.harvestWeeks.min()
        val harvestMax = pumpkin.harvestWeeks.max()

        whenever(tick.currentYearTick).thenReturn(harvestMin)
        assertTrue(pumpkin.isActionRequired(ActionType.HARVESTING, plantationTile, tick))

        whenever(tick.currentYearTick).thenReturn(harvestMax + 1)
        assertFalse(pumpkin.isActionRequired(ActionType.HARVESTING, plantationTile, tick))
    }

    @Test
    fun `applyHarvestDelayDamage does not change harvest if already harvested`() {
        val harvestedTick = pumpkin.harvestWeeks.max()
        pumpkin.lastActionTick[ActionType.HARVESTING] = harvestedTick

        val before = pumpkin.harvestPerTile
        whenever(tick.currentYearTick).thenReturn(harvestedTick)

        val changed = pumpkin.applyHarvestDelayDamage(tick)
        assertFalse(changed)
        assertEquals(before, pumpkin.harvestPerTile)
    }

    // --- sowingApplied tests ---

    @Test
    fun `sowingApplied records lastActionTick and sets weedingWeeks correctly`() {
        val sowTick = 10
        val tickForSow: Tick = mock { on { currentTick } doReturn sowTick }

        pumpkin.sowingApplied(tickForSow)

        assertEquals(sowTick, pumpkin.lastActionTick[ActionType.SOWING])
        val second = pumpkin.weedingWeeks.first()
        assertEquals(sowTick + 2, second)
    }
}
