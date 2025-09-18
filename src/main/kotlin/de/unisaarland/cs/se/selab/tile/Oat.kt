package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

class Oat (tick: Int): FieldPlant(PlantType.OAT) {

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
        var currentTick = tick.currentTick
        this.lastActionTick[ActionType.SOWING] = currentTick
        this.weedingWeeks = listOf<Int>(currentTick + 1, currentTick + 2, currentTick + 3)
    }
}