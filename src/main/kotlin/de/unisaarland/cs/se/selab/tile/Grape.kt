package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

class Grape() : PlantationPlant(PlantType.GRAPE) {
    init {
        cuttingWeeks = ArrayList()
    }
    override fun applyPollinationBonus(tick: Tick) {}

    override fun applyHarvestDelayDamage(tick: Tick) {
        TODO("Not yet implemented")
    }

    override fun isActionRequired(action: ActionType, tick: Tick): Boolean {
        TODO("Not yet implemented")
    }

    override fun isActionDelayed(action: ActionType, tick: Tick): Boolean {
        TODO("Not yet implemented")
    }

    override fun applyAnimalAttackDamage(tick: Tick) {
        super.applyAnimalAttackDamage(tick)
    }

    override fun reset(tick: Tick) {
        TODO("Not yet implemented")
    }
}