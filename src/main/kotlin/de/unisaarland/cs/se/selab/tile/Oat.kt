package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

class Oat (tick: Int): FieldPlant(PlantType.OAT) {

    override fun applyPollinationBonus(tick: Tick) {}

    override fun applyHarvestDelayDamage(tick: Tick): Boolean {
        var estimateChanged = false
        val currentTick = tick.currentTick

        val harvestingAppliedTick = lastActionTick[ActionType.HARVESTING]
        if(harvestingAppliedTick == null) {
            if(currentTick == harvestWeeks.max() || currentTick == harvestWeeks.max() + 1) {
                this.harvestPerTile = (this.harvestPerTile * 0.8).toLong()
                lastEstimateHarvestChange = tick
                estimateChanged = true
            }
            if(currentTick > harvestWeeks.max() + 1) {
                this.harvestPerTile = 0
                lastEstimateHarvestChange = tick
                estimateChanged = true
            }
        }
        return estimateChanged
    }

    override fun isActionRequired(action: ActionType, tick: Tick): Boolean {
        TODO("Not yet implemented")
    }

    override fun sowingApplied(tick: Tick) {
        var currentTick = tick.currentTick
        this.lastActionTick[ActionType.SOWING] = currentTick
        this.weedingWeeks = listOf<Int>(currentTick + 1, currentTick + 2, currentTick + 3)
    }
}