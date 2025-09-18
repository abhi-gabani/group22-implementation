package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

class Wheat() : FieldPlant(PlantType.WHEAT) {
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
        val currentTick = tick.currentTick
        this.lastActionTick[ActionType.SOWING] = currentTick
        this.weedingWeeks = listOf<Int>(currentTick + 3, currentTick + 9)
    }
}