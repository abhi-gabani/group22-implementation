package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

class Grape() : PlantationPlant(PlantType.GRAPE) {
    override var cuttingWeeks: List<Int> = listOf()
    override var mowingWeeks: List<Int> = listOf()
    override var bloomingWeeks: List<Int> = listOf()
    override var harvestWeeks: List<Int> = listOf()
    override var pollinationWeeks: List<Int> = listOf()

    override fun applyPollinationBonus(tick: Tick) {}

    override fun applyHarvestDelayDamage(tick: Tick): Boolean {
        var estimateChanged = false
        val currentTick = tick.currentTick

        // if it is not a current tick, a damage should not be applied
        val lastHarvestAppliedTick = lastActionTick[ActionType.HARVESTING]
        if(lastHarvestAppliedTick == null || lastHarvestAppliedTick < harvestWeeks.min()) {
            if(currentTick >= harvestWeeks.max() && currentTick <= harvestWeeks.max() + 2) {
                this.harvestPerTile = (this.harvestPerTile * 0.95).toLong()
                lastEstimateHarvestChange = tick
                estimateChanged = true
            }
            if(currentTick == harvestWeeks.max() + 3) {
                this.harvestPerTile = 0
                lastEstimateHarvestChange = tick
                estimateChanged = true
            }
        }
        return estimateChanged
    }


    override fun isActionRequired(action: ActionType, parentTile: Tile?, tick: Tick): Boolean {
        var actionRequired = false
        val currentTick = tick.currentTick
        if(action == ActionType.CUTTING) {
            if(cuttingWeeks.contains(currentTick)) {
                actionRequired = true
            }
        }
        if(action == ActionType.MOWING) {
            if(mowingWeeks.contains(currentTick)) {
                actionRequired = true
            }
        }
        if(action == ActionType.HARVESTING) {
            if(currentTick >= harvestWeeks.min() && currentTick <= harvestWeeks.max() + 3) {
                actionRequired = true
            }
        }
        if(action == ActionType.IRRIGATING) {
            val plant = parentTile?.plant
            if(plant != null && parentTile.moisture!! < plant.moistureRequired) {
                actionRequired = true
            }
        }
        return actionRequired
    }

    override fun applyAnimalAttackDamage(tick: Tick) {
        super.applyAnimalAttackDamage(tick)
    }

    override fun reset(tick: Tick) {
        TODO("Not yet implemented")
    }
}