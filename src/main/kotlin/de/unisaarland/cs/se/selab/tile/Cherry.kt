package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

class Cherry() : PlantationPlant(PlantType.CHERRY) {
    override fun applyHarvestDelayDamage(tick: Tick): Boolean {
        var estimateChanged = false
        val currentTick = tick.currentTick

        // if it is not a current tick, a damage should not be applied
        val lastHarvestAppliedTick = lastActionTick[ActionType.HARVESTING]
        if(lastHarvestAppliedTick == null || (lastHarvestAppliedTick != null && lastHarvestAppliedTick < harvestWeeks.min())) {
            if(currentTick == harvestWeeks.max()) {
                this.harvestPerTile = (this.harvestPerTile * 0.3).toLong()
                lastEstimateHarvestChange = tick
                estimateChanged = true
            }
            if(currentTick > harvestWeeks.max()) {
                this.harvestPerTile = 0
                lastEstimateHarvestChange = tick
                estimateChanged = true
            }
        }
        return  estimateChanged
    }


    override fun isActionRequired(action: ActionType, parentTile: Tile?, tick: Tick): Boolean {
        TODO("Not yet implemented")
    }

    override fun reset(tick: Tick) {
        TODO("Not yet implemented")
    }
}