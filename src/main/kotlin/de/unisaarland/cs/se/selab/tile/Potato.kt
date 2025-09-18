package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

class Potato(): FieldPlant(PlantType.POTATO) {

    override fun applyPollinationBonus(tick: Tick) {}

    override fun applyHarvestDelayDamage(tick: Tick) {
        val currentTick = tick.currentTick
        if(currentTick >= harvestingWeeks.max() && lastActionTick[ActionType.HARVESTING] != null) {
            harvestPerTile = 0
            lastEstimateHarvestChange = tick
        }
    }

    override fun isActionRequired(action: ActionType, tick: Tick): Boolean {
        TODO("Not yet implemented")
    }

    override fun isActionDelayed(action: ActionType, tick: Tick): Boolean {
        TODO("Not yet implemented")
    }

    override fun harvestApplied(tick: Tick) {
        var currentTick = tick.currentTick
        this.lastActionTick[ActionType.HARVESTING] = currentTick
    }

    override fun sowingApplied(tick: Tick) {
        var currentTick = tick.currentTick
        this.lastActionTick[ActionType.SOWING] = currentTick
        val mutableWeedingWeeks: MutableList<Int> = mutableListOf()
        currentTick += 2
        while(currentTick <= Month.OCTOBER.secondTick) {
            mutableWeedingWeeks.add(currentTick)
            currentTick += 2
        }
        this.weedingWeeks = mutableWeedingWeeks
    }
}