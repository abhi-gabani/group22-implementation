package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

class Pumpkin() : FieldPlant(PlantType.PUMPKIN) {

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
        val mutableWeedingWeeks: MutableList<Int> = mutableListOf()
        currentTick += 2
        while(currentTick <= Month.OCTOBER.secondTick) {
            mutableWeedingWeeks.add(currentTick)
            currentTick += 2
        }
        this.weedingWeeks = mutableWeedingWeeks
    }
}