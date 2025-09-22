package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

class Pumpkin : FieldPlant(PlantType.PUMPKIN) {
    override var sowingWeeks: List<Int> = listOf(Month.MAY.secondTick, Month.JUNE.firstTick, Month.JUNE.secondTick)
    override var weedingWeeks: List<Int> = listOf()
    override var bloomingWeeks: List<Int> = listOf()
    override var harvestWeeks: List<Int> = listOf(Month.SEPTEMBER.firstTick, Month.SEPTEMBER.secondTick,
        Month.OCTOBER.firstTick, Month.OCTOBER.secondTick)

    override var sowingWeeks: List<Int> = listOf()
    override var weedingWeeks: List<Int> = listOf()
    override var harvestWeeks: List<Int> = listOf()
    override var bloomingWeeks: List<Int> = listOf()



    override fun applyHarvestDelayDamage(tick: Tick): Boolean {
        var estimateChanged = false
        val currentTick = tick.currentTick
        if(currentTick == harvestWeeks.max() && lastActionTick[ActionType.HARVESTING] == null) {
            harvestPerTile = 0
            lastEstimateHarvestChange = tick
            estimateChanged = true
        }
        return estimateChanged
    }

    override fun isActionRequired(action: ActionType, parentTile: Tile?, tick: Tick): Boolean {
        var actionRequired = false
        val currentTick = tick.currentTick
        if(action == ActionType.SOWING) {
            if(currentTick >= sowingWeeks.min() && currentTick <= sowingWeeks.max() + 2) {
                actionRequired = true
            }
        }
        if(action == ActionType.WEEDING) {
            if(weedingWeeks.contains(currentTick)) {
                actionRequired = true
            }
        }
        if(action == ActionType.IRRIGATING) {
            val plant = parentTile?.plant
            if(plant != null && parentTile.moisture!! < plant.moistureRequired) {
                actionRequired = true
            }
        }
        if(action == ActionType.HARVESTING) {
            if(currentTick >= sowingWeeks.min() && currentTick <= sowingWeeks.max()) {
                actionRequired = true
            }
        }
        return actionRequired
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