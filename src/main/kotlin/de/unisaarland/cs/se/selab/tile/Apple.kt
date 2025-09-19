package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

class Apple() : PlantationPlant(PlantType.APPLE) {
    override var cuttingWeeks: List<Int> = listOf(Month.NOVEMBER.firstTick,
        Month.NOVEMBER.secondTick, Month.FEBRUARY.firstTick, Month.FEBRUARY.secondTick)
    override var mowingWeeks: List<Int> = listOf(Month.JUNE.firstTick, Month.SEPTEMBER.firstTick)
    override var bloomingWeeks: List<Int> = listOf(Month.APRIL.secondTick, Month.MAY.firstTick)
    override var harvestWeeks: List<Int> = listOf(Month.SEPTEMBER.firstTick, Month.SEPTEMBER.secondTick,
        Month.OCTOBER.firstTick)
    override var pollinationWeeks: List<Int> = listOf(Month.APRIL.secondTick, Month.MAY.firstTick)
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