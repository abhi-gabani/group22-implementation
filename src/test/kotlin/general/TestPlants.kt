package general

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.tile.Month
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile
import de.unisaarland.cs.se.selab.tile.Wheat
import org.junit.jupiter.api.BeforeEach
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.Test
import kotlin.test.assertEquals

const val YEAR = 24
const val WHEAT_HARVEST_DAMAGE_1: Long = 1200000
const val WHEAT_HARVEST_DAMAGE_2: Long = 960000

class TestPlants {

    private lateinit var wheat: Wheat
    private lateinit var tick: Tick
    private lateinit var tile: Tile

    @BeforeEach
    fun setup() {
        wheat = Wheat()
        tick = mock()
        tile = mock()
    }

    @Test
    fun `sowing required with delay`() {
        whenever(tick.currentYearTick).thenReturn(Month.NOVEMBER.firstTick)
        val required = wheat.isActionRequired(ActionType.SOWING, tile, tick)
        assert(required)
    }

    @Test
    fun `sow applied`() {
        val tick = Tick(0, Month.OCTOBER.secondTick, Month.OCTOBER.secondTick)
        wheat.sowingApplied(tick)
        val weedingWeeks = wheat.weedingWeeks
        assertEquals(weedingWeeks[0], Month.DECEMBER.firstTick)
        assertEquals(weedingWeeks[1], Month.MARCH.firstTick + YEAR)
    }

    @Test
    fun `apply harvest delay damage 2 ticks`() {
        val tick = Tick(0, Month.JULY.firstTick, Month.JULY.firstTick)
        wheat.applyHarvestDelayDamage(tick)
        assertEquals(wheat.harvestPerTile, WHEAT_HARVEST_DAMAGE_1)
        val nextTick = Tick(1, Month.JULY.secondTick, Month.JULY.secondTick)
        wheat.applyHarvestDelayDamage(nextTick)
        assertEquals(wheat.harvestPerTile, WHEAT_HARVEST_DAMAGE_2)
        val nextNextTick = Tick(
            2,
            Month.AUGUST.firstTick,
            Month.AUGUST.firstTick
        )
        wheat.applyHarvestDelayDamage(nextNextTick)
        assertEquals(0, wheat.harvestPerTile)
    }
}
