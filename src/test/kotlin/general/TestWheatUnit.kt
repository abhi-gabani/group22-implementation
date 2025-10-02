package general

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.tile.Month
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Wheat
import org.junit.jupiter.api.BeforeEach
import org.mockito.Mockito.mock
import kotlin.test.Test
import kotlin.test.assertEquals

const val INITIAL_HARVEST_WHEAT: Long = 1500000
const val REDUCED_HARVEST_WHEAT: Long = 1200000

class TestWheatUnit {
    private lateinit var wheat: Wheat
    private lateinit var tile: PlantationTile

    @BeforeEach
    fun setup() {
        wheat = Wheat()
        tile = mock()
    }

    @Test
    fun harvest_on_time_healthy_pumpkin () {
        val tick = Tick(Month.JUNE.firstTick, Month.JUNE.secondTick, Month.JUNE.secondTick)
        wheat.applyHarvestDelayDamage(tick)
        assertEquals(wheat.harvestPerTile, INITIAL_HARVEST_WHEAT)
    }

    @Test
    fun harvest_with_delay_healthy_pumpkin_tick_1 () {
        val tick = Tick(Month.JUNE.secondTick, Month.JULY.firstTick, Month.JULY.firstTick)
        wheat.applyHarvestDelayDamage(tick)
        assertEquals(wheat.harvestPerTile, REDUCED_HARVEST_WHEAT)
    }

    @Test
    fun poor_pumpkin () {
        val tick = Tick(Month.JULY.secondTick, Month.AUGUST.firstTick, Month.AUGUST.firstTick)
        wheat.applyHarvestDelayDamage(tick)
        assertEquals(wheat.harvestPerTile, 0)
    }

    @Test
    fun is_action_required_sowing () {
        val tick = Tick(Month.OCTOBER.firstTick, Month.OCTOBER.secondTick, Month.OCTOBER.secondTick)
        assertEquals(wheat.isActionRequired(ActionType.SOWING, tile, tick), true)
    }

    @Test
    fun is_action_required_sowing_delayed_1 () {
        val tick = Tick(Month.OCTOBER.secondTick, Month.NOVEMBER.firstTick, Month.NOVEMBER.firstTick)
        assertEquals(wheat.isActionRequired(ActionType.SOWING, tile, tick), true)
    }

    @Test
    fun is_action_required_sowing_delayed_2 () {
        val tick = Tick(Month.NOVEMBER.firstTick, Month.NOVEMBER.secondTick, Month.NOVEMBER.secondTick)
        assertEquals(wheat.isActionRequired(ActionType.SOWING, tile, tick), true)
    }

    @Test
    fun is_action_required_sowing_too_late () {
        val tick = Tick(Month.NOVEMBER.secondTick, Month.DECEMBER.firstTick, Month.DECEMBER.firstTick)
        assertEquals(wheat.isActionRequired(ActionType.SOWING, tile, tick), false)
    }

    @Test
    fun is_action_required_weeding () {
        val tick = Tick(Month.NOVEMBER.secondTick, Month.DECEMBER.firstTick, Month.DECEMBER.firstTick)
        wheat.weedingWeeks = listOf<Int>(Month.NOVEMBER.secondTick)
        assertEquals(wheat.isActionRequired(ActionType.WEEDING, tile, tick), false)
        wheat.weedingWeeks = listOf<Int>(Month.DECEMBER.firstTick)
        assertEquals(wheat.isActionRequired(ActionType.WEEDING, tile, tick), true)
    }
}
