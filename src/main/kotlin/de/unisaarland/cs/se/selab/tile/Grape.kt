package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

class Grape() : PlantationPlant(PlantType.GRAPE) {
    override var cuttingWeeks: List<Int> = listOf()
    override var mowingWeeks: List<Int> = listOf()
    override var bloomingWeeks: List<Int> = listOf()
    override var harvestWeeks: List<Int> = listOf()
    override var pollinationWeeks: List<Int> = listOf()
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