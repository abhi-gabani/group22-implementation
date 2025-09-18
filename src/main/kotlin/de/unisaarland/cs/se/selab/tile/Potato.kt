package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

class Potato() : FieldPlant(PlantType.POTATO) {

    override fun applyPollinationBonus(tick: Tick) {}

    override fun applyHarvestDelayDamage(tick: Tick) {
        TODO("Not yet implemented")
    }

    override fun isActionRequired(action: ActionType, tick: Tick): Boolean {
        TODO("Not yet implemented")
    }

    override fun isActionDelayed(action: ActionType, tick: Tick) {
        TODO("Not yet implemented")
    }

    override fun harvestApplied(tick: Tick) {
        TODO("Not yet implemented")
    }

    override fun sowingApplied(tick: Tick) {
        TODO("Not yet implemented")
    }

    override fun weedingApplied(tick: Tick) {
        TODO("Not yet implemented")
    }
}