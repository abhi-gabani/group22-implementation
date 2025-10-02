package general

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.tile.Grape
import de.unisaarland.cs.se.selab.tile.Month
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tick
import org.junit.jupiter.api.BeforeEach
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.Test
import kotlin.test.assertEquals

const val INITIAL_HARVEST_GRAPE: Long = 1200000
const val HARVEST_GRAPE_DELAY2: Long = 1083000
const val TEST_MOISTURE_200 = 200
const val TEST_CAPACITY_1000 = 1000
const val TEST_GRAPE_2_ANIMAL_ATTACKS: Long = 300000

class TestGrape {

    private lateinit var grape: Grape
    private lateinit var tile: PlantationTile

    @BeforeEach
    fun setup() {
        grape = Grape()
        tile = mock()
    }

    @Test
    fun `test initialization of grape on time`() {
        val tick = Tick(0, Month.SEPTEMBER.firstTick, Month.SEPTEMBER.firstTick)
        grape.harvestInitialize(tick)
        assertEquals(INITIAL_HARVEST_GRAPE, grape.harvestPerTile)
    }

    @Test
    fun `test initialize 2 ticks delay`() {
        val tick = Tick(0, Month.OCTOBER.firstTick, Month.OCTOBER.firstTick)
        grape.harvestInitialize(tick)
        assertEquals(grape.harvestPerTile, HARVEST_GRAPE_DELAY2)
    }

    @Test
    fun `is action required irrigating return true`() {
        whenever(tile.moisture).thenReturn(TEST_MOISTURE_200)
        whenever(tile.capacity).thenReturn(TEST_CAPACITY_1000)
        whenever(tile.plant).thenReturn(grape)
        whenever(tile.permanentlyDead).thenReturn(false)
        val tick = Tick(1, 1, 1)
        val result = grape.isActionRequired(ActionType.IRRIGATING, tile, tick)
        assert(result)
    }

    @Test
    fun `apply 2 animal attack damage`() {
        val tick = Tick(1, 1, 1)
        grape.animalAttackCounter = 2
        grape.lastAnimalAttack = tick
        grape.applyAnimalAttackDamage(tick)
        assertEquals(grape.harvestPerTile, TEST_GRAPE_2_ANIMAL_ATTACKS)
    }
}
