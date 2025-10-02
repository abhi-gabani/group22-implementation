package general

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.tile.Apple
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tick
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.BeforeEach
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class AppleTest {

    private lateinit var apple: Apple
    private lateinit var tick: Tick
    private lateinit var plantationTile: PlantationTile

    @BeforeEach
    fun setup() {
        apple = Apple()
        tick = mock()
        plantationTile = mock {
            on { permanentlyDead } doReturn false
            on { plant } doReturn apple
        }
    }

    // --- isActionRequired() tests ---

    @Test
    fun `CUTTING required only on defined cutting weeks`() {
        whenever(tick.currentTick).thenReturn(apple.cuttingWeeks.first())
        assertTrue(apple.isActionRequired(ActionType.CUTTING, plantationTile, tick))

        whenever(tick.currentTick).thenReturn(apple.cuttingWeeks.first() + 5)
        assertFalse(apple.isActionRequired(ActionType.CUTTING, plantationTile, tick))
    }

    @Test
    fun `MOWING required only on mowing weeks and not after animal attack`() {
        whenever(tick.currentTick).thenReturn(apple.mowingWeeks.first())
        apple.lastAnimalAttack = Tick(100, 99, 99) // far away
        assertTrue(apple.isActionRequired(ActionType.MOWING, plantationTile, tick))

        // simulate animal attack on same tick
        apple.lastAnimalAttack = Tick(apple.mowingWeeks.first(), apple.mowingWeeks.first(), apple.mowingWeeks.first())
        whenever(tick.currentTick).thenReturn(apple.mowingWeeks.first())
        assertFalse(apple.isActionRequired(ActionType.MOWING, plantationTile, tick))
    }

    @Test
    fun `HARVESTING required between harvest weeks`() {
        whenever(tick.currentTick).thenReturn(apple.harvestWeeks.first())
        assertTrue(apple.isActionRequired(ActionType.HARVESTING, plantationTile, tick))

        whenever(tick.currentTick).thenReturn(apple.harvestWeeks.max() + 1)
        assertTrue(apple.isActionRequired(ActionType.HARVESTING, plantationTile, tick))

        whenever(tick.currentTick).thenReturn(apple.harvestWeeks.max() + 5)
        assertFalse(apple.isActionRequired(ActionType.HARVESTING, plantationTile, tick))
    }

    @Test
    fun `IRRIGATING required when moisture below requirement`() {
        whenever(plantationTile.moisture).thenReturn(0)
        whenever(plantationTile.capacity).thenReturn(200)
        whenever(tick.currentTick).thenReturn(1)
        assertTrue(apple.isActionRequired(ActionType.IRRIGATING, plantationTile, tick))

        // moisture meets requirement
        whenever(plantationTile.moisture).thenReturn(apple.moistureRequired)
        assertFalse(apple.isActionRequired(ActionType.IRRIGATING, plantationTile, tick))

        // moisture equals capacity (even if below requirement → no irrigation)
        whenever(plantationTile.moisture).thenReturn(50)
        whenever(plantationTile.capacity).thenReturn(50)
        assertFalse(apple.isActionRequired(ActionType.IRRIGATING, plantationTile, tick))
    }

    @Test
    fun `no action required when permanently dead`() {
        whenever(plantationTile.permanentlyDead).thenReturn(true)
        whenever(tick.currentTick).thenReturn(apple.harvestWeeks.first())
        assertFalse(apple.isActionRequired(ActionType.HARVESTING, plantationTile, tick))
    }

    // --- applyHarvestDelayDamage() tests ---

    @Test
    fun `harvest halves at last harvest week`() {
        val lastWeek = apple.harvestWeeks.max()
        whenever(tick.currentTick).thenReturn(lastWeek)

        val before = apple.harvestPerTile
        val changed = apple.applyHarvestDelayDamage(tick)

        assertTrue(changed)
        assertEquals(before / 2, apple.harvestPerTile)
    }

    @Test
    fun `harvest becomes zero at last harvest week plus one`() {
        val week = apple.harvestWeeks.max() + 1
        whenever(tick.currentTick).thenReturn(week)

        val changed = apple.applyHarvestDelayDamage(tick)

        assertTrue(changed)
        assertEquals(0, apple.harvestPerTile)
    }

    // --- harvestInitialize() tests ---

    @Test
    fun `harvestInitialize halves harvest on lastHarvest plus one`() {
        val week = apple.harvestWeeks.max() + 1
        whenever(tick.currentTick).thenReturn(week)

        val before = apple.harvestPerTile
        apple.harvestInitialize(tick)

        assertEquals(before / 2, apple.harvestPerTile)
        assertEquals(before / 2, apple.lastTickHarvestEstimate[-1])
    }

    @Test
    fun `harvestInitialize does nothing beyond lastHarvest plus two`() {
        val week = apple.harvestWeeks.max() + 5
        whenever(tick.currentTick).thenReturn(week)

        val before = apple.harvestPerTile
        apple.harvestInitialize(tick)

        // should remain unchanged (reset happens in simulator later)
        assertEquals(before, apple.harvestPerTile)
    }
}
