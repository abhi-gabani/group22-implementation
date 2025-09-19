package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

class Grape() : PlantationPlant(PlantType.GRAPE) {
    override var cuttingWeeks: List<Int> = listOf(Month.JULY.secondTick, Month.AUGUST.firstTick,
        Month.AUGUST.secondTick)
    override var mowingWeeks: List<Int> = listOf(Month.APRIL.firstTick,Month.JULY.firstTick)
    override var bloomingWeeks: List<Int> = listOf(Month.JUNE.secondTick, Month.JULY.firstTick)
    override var harvestWeeks: List<Int> = listOf(Month.SEPTEMBER.firstTick)
    override var pollinationWeeks: List<Int> = listOf(Month.JUNE.secondTick, Month.JULY.firstTick)
    override fun applyHarvestDelayDamage(tick: Tick): Boolean {
        TODO("Not yet implemented")
    }

    override fun isActionRequired(action: ActionType, parentTile: Tile?, tick: Tick): Boolean {
        TODO("Not yet implemented")
    }

    override fun reset(tick: Tick) {
        TODO("Not yet implemented")
    }

    override fun applyAnimalAttackDamage(tick: Tick) {
        super.applyAnimalAttackDamage(tick)
    }

}