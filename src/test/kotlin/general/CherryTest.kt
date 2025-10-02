package general

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.tile.Cherry
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tick
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import kotlin.test.assertEquals

class CherryTest {

    private lateinit var cherry: Cherry
    private lateinit var plantationTile: PlantationTile

    @BeforeEach
    fun setup() {
        cherry = Cherry()

        plantationTile = mock {
            on { permanentlyDead } doReturn false
            on { plant } doReturn cherry
            on { capacity } doReturn 200
            on { moisture } doReturn 100
        }
    }

    // --- CUTTING tests ---

    @Test
    fun `CUTTING required at first cutting week`() {
        val tick = Tick(12, cherry.cuttingWeeks.first(), cherry.cuttingWeeks.first())
        assertTrue(cherry.isActionRequired(ActionType.CUTTING, plantationTile, tick))
    }

    @Test
    fun `CUTTING not required outside cutting weeks`() {
        val tick = Tick(34, cherry.cuttingWeeks.first() + 10, cherry.cuttingWeeks.first() + 10)
        assertFalse(cherry.isActionRequired(ActionType.CUTTING, plantationTile, tick))
    }

    // --- MOWING tests ---

    @Test
    fun `MOWING required during mowing weeks`() {
        val tick = Tick(43, cherry.mowingWeeks.first(), cherry.mowingWeeks.first())
        cherry.lastAnimalAttack = Tick(22, 23, 23) // far away
        assertTrue(cherry.isActionRequired(ActionType.MOWING, plantationTile, tick))
    }

    @Test
    fun `MOWING not required when animal attacked this tick`() {
        val tick = Tick(56, cherry.mowingWeeks.first(), cherry.mowingWeeks.first())
        cherry.lastAnimalAttack = tick
        assertFalse(cherry.isActionRequired(ActionType.MOWING, plantationTile, tick))
    }

    @Test
    fun `MOWING not required outside mowing weeks`() {
        val tick = Tick(34, cherry.mowingWeeks.first() + 50, cherry.mowingWeeks.first() + 50)
        assertFalse(cherry.isActionRequired(ActionType.MOWING, plantationTile, tick))
    }

    // --- HARVESTING tests ---

    @Test
    fun `HARVESTING required at first harvest week`() {
        val tick = Tick(3235, cherry.harvestWeeks.first(), cherry.harvestWeeks.first())
        assertTrue(cherry.isActionRequired(ActionType.HARVESTING, plantationTile, tick))
    }

    @Test
    fun `HARVESTING still required at last harvest week`() {
        val tick = Tick(345, cherry.harvestWeeks.max(), cherry.harvestWeeks.max())
        assertTrue(cherry.isActionRequired(ActionType.HARVESTING, plantationTile, tick))
    }

    @Test
    fun `HARVESTING still required at last harvest plus one`() {
        val tick = Tick(567, cherry.harvestWeeks.max() + 1, cherry.harvestWeeks.max() + 1)
        assertTrue(cherry.isActionRequired(ActionType.HARVESTING, plantationTile, tick))
    }

    @Test
    fun `HARVESTING not required after last harvest plus one`() {
        val tick = Tick(34, cherry.harvestWeeks.max() + 2, cherry.harvestWeeks.max() + 2)
        assertFalse(cherry.isActionRequired(ActionType.HARVESTING, plantationTile, tick))
    }

    // --- IRRIGATING tests ---

    @Test
    fun `IRRIGATING required when moisture below requirement`() {
        plantationTile.moisture = cherry.moistureRequired - 10
        val tick = Tick(1, 2, 2)
        assertTrue(cherry.isActionRequired(ActionType.IRRIGATING, plantationTile, tick))
    }

//    @Test
//    fun `IRRIGATING not required when moisture equals requirement`() {
//        plantationTile.moisture = cherry.moistureRequired
//        val tick = Tick(1, 3, 3)
//        assertFalse(cherry.isActionRequired(ActionType.IRRIGATING, plantationTile, tick))
//    }
//
//    @Test
//    fun `IRRIGATING not required when moisture equals capacity`() {
//        plantationTile.moisture = plantationTile.capacity
//        val tick = Tick(1, 5, 6)
//        assertFalse(cherry.isActionRequired(ActionType.IRRIGATING, plantationTile, tick))
//    }

    // --- applyHarvestDelayDamage tests ---

    @Test
    fun `applyHarvestDelayDamage reduction harvest at last harvest week`() {
        val tick = Tick(25, cherry.harvestWeeks.max(), cherry.harvestWeeks.max())
        val before = cherry.harvestPerTile
        val changed = cherry.applyHarvestDelayDamage(tick)
        assertTrue(changed)
        assertEquals((before * 0.3).toLong(), cherry.harvestPerTile)
    }

    @Test
    fun `applyHarvestDelayDamage sets harvest to zero at last harvest plus one`() {
        val tick = Tick(33, cherry.harvestWeeks.max() + 1, cherry.harvestWeeks.max() + 1)
        val changed = cherry.applyHarvestDelayDamage(tick)
        assertTrue(changed)
        assertEquals(0, cherry.harvestPerTile)
    }

    @Test
    fun `applyHarvestDelayDamage does nothing after harvest window if already zero`() {
        cherry.harvestPerTile = 0
        val tick = Tick(33, cherry.harvestWeeks.max() + 5, cherry.harvestWeeks.max() + 5)
        val changed = cherry.applyHarvestDelayDamage(tick)
        assertFalse(changed)
        assertEquals(0, cherry.harvestPerTile)
    }

    // --- harvestInitialize tests ---

    @Test
    fun `harvestInitialize halves harvest at last plus one`() {
        val tick = Tick(36, cherry.harvestWeeks.max() + 1, cherry.harvestWeeks.max() + 1)
        val before = cherry.harvestPerTile
        cherry.harvestInitialize(tick)
        assertEquals((before * 0.3).toLong(), cherry.harvestPerTile)
    }

    @Test
    fun `harvestInitialize sets harvest to zero at last plus two`() {
        val tick = Tick(67, cherry.harvestWeeks.max() + 2, cherry.harvestWeeks.max() + 2)
        cherry.harvestPerTile = cherry.initialHarvest
        cherry.harvestInitialize(tick)
        assertEquals(0, cherry.harvestPerTile)
    }
}
