package general

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Potato
import de.unisaarland.cs.se.selab.tile.Tick
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNotEquals
import org.junit.jupiter.api.BeforeEach
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PotatoTest {

    private lateinit var potato: Potato
    private lateinit var tick: Tick
    private lateinit var plantationTile: PlantationTile

    @BeforeEach
    fun setup() {
        potato = Potato()
        tick = mock()
        plantationTile = mock {
            on { permanentlyDead } doReturn false
            on { plant } doReturn potato
        }
    }

    // --- isActionRequired() tests ---

    @Test
    fun `SOWING required in sowing period`() {
        whenever(tick.currentYearTick).thenReturn(potato.sowingWeeks.first())
        assertTrue(potato.isActionRequired(ActionType.SOWING, plantationTile, tick))

        whenever(tick.currentYearTick).thenReturn(potato.sowingWeeks.max() + 1)
        assertTrue(potato.isActionRequired(ActionType.SOWING, plantationTile, tick))

        whenever(tick.currentYearTick).thenReturn(potato.sowingWeeks.max() + 5)
        assertFalse(potato.isActionRequired(ActionType.SOWING, plantationTile, tick))
    }

    @Test
    fun `WEEDING required only on generated weeding weeks`() {
        // simulate sowing applied at tick 10
        val sowTick = 10
        potato.sowingApplied(Tick(11, sowTick, 10))
        val firstWeeding = potato.weedingWeeks.first()

        whenever(tick.currentTick).thenReturn(firstWeeding)
        assertTrue(potato.isActionRequired(ActionType.WEEDING, plantationTile, tick))

        whenever(tick.currentTick).thenReturn(firstWeeding + 1)
        assertFalse(potato.isActionRequired(ActionType.WEEDING, plantationTile, tick))
    }

    @Test
    fun `IRRIGATING required when moisture below requirement`() {
        whenever(plantationTile.moisture).thenReturn(0)
        whenever(plantationTile.capacity).thenReturn(200)
        whenever(tick.currentYearTick).thenReturn(1)
        assertTrue(potato.isActionRequired(ActionType.IRRIGATING, plantationTile, tick))

        whenever(plantationTile.moisture).thenReturn(potato.moistureRequired)
        assertFalse(potato.isActionRequired(ActionType.IRRIGATING, plantationTile, tick))

        whenever(plantationTile.moisture).thenReturn(50)
        whenever(plantationTile.capacity).thenReturn(50)
        assertFalse(potato.isActionRequired(ActionType.IRRIGATING, plantationTile, tick))
    }

    @Test
    fun `HARVESTING required only within harvest period`() {
        whenever(tick.currentYearTick).thenReturn(potato.harvestWeeks.first())
        assertTrue(potato.isActionRequired(ActionType.HARVESTING, plantationTile, tick))

        whenever(tick.currentYearTick).thenReturn(potato.harvestWeeks.max())
        assertTrue(potato.isActionRequired(ActionType.HARVESTING, plantationTile, tick))

        whenever(tick.currentYearTick).thenReturn(potato.harvestWeeks.max() + 5)
        assertFalse(potato.isActionRequired(ActionType.HARVESTING, plantationTile, tick))
    }

    // --- applyHarvestDelayDamage() tests ---

    @Test
    fun `harvest goes to zero at last harvest week if not harvested`() {
        val lastWeek = potato.harvestWeeks.max()
        whenever(tick.currentYearTick).thenReturn(lastWeek)

        val before = potato.harvestPerTile
        val changed = potato.applyHarvestDelayDamage(tick)

        assertTrue(changed)
        assertEquals(0, potato.harvestPerTile)
        assertNotEquals(before, potato.harvestPerTile)
    }

    @Test
    fun `applyHarvestDelayDamage does nothing before last harvest`() {
        whenever(tick.currentYearTick).thenReturn(potato.harvestWeeks.first())

        val before = potato.harvestPerTile
        val changed = potato.applyHarvestDelayDamage(tick)

        assertFalse(changed)
        assertEquals(before, potato.harvestPerTile)
    }

    // --- sowingApplied() tests ---

    @Test
    fun `sowingApplied sets blooming and weeding weeks`() {
        val sowTick = 20
        potato.sowingApplied(Tick(21, sowTick, 20))

        assertEquals(listOf(sowTick + 3 + 1), potato.bloomingWeeks)
        assertTrue(potato.weedingWeeks.isNotEmpty())
        assertEquals(potato.lastActionTick[ActionType.SOWING], sowTick)
    }
}
