package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

class Almond() : PlantationPlant(PlantType.ALMOND) {
    override var cuttingWeeks: List<Int> = listOf(Month.NOVEMBER.firstTick,
        Month.NOVEMBER.secondTick, Month.FEBRUARY.firstTick, Month.FEBRUARY.secondTick)
    override var mowingWeeks: List<Int> = listOf(Month.JULY.firstTick, Month.SEPTEMBER.firstTick,
        Month.SEPTEMBER.secondTick)
    override var bloomingWeeks: List<Int> = listOf(Month.FEBRUARY.secondTick, Month.MARCH.firstTick)
    override var harvestWeeks: List<Int> = listOf(Month.AUGUST.secondTick, Month.SEPTEMBER.firstTick,
        Month.SEPTEMBER.secondTick, Month.OCTOBER.firstTick)
    override var pollinationWeeks: List<Int> = listOf(Month.FEBRUARY.secondTick, Month.MARCH.firstTick)
    override fun applyHarvestDelayDamage(tick: Tick): Boolean {
        TODO("Not yet implemented")
    }

    override fun isActionRequired(action: ActionType, parentTile: Tile?, tick: Tick): Boolean {
        TODO("Not yet implemented")
    }

    override fun reset(tick: Tick) {
        TODO("Not yet implemented")
    }
}