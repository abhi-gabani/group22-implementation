package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

/**
 * Represents an almond plant and defines its life cycle,
 * includes all the needed information and functions
 * for the classes Machine and Farm
 */
class Almond : PlantationPlant(PlantType.ALMOND) {
    override var cuttingWeeks: List<Int> = listOf(
        Month.NOVEMBER.firstTick - YEAR,
        Month.NOVEMBER.secondTick - YEAR,
        Month.FEBRUARY.firstTick,
        Month.FEBRUARY.secondTick
    )
    override var mowingWeeks: List<Int> = listOf(
        Month.JULY.firstTick,
        Month.SEPTEMBER.firstTick
    )
    override var bloomingWeeks: List<Int> = listOf(
        Month.FEBRUARY.secondTick,
        Month.MARCH.firstTick
    )
    override var harvestWeeks: List<Int> = listOf(
        Month.AUGUST.secondTick,
        Month.SEPTEMBER.firstTick,
        Month.SEPTEMBER.secondTick,
        Month.OCTOBER.firstTick
    )
    override var initialHarvest: Long = C800000
    override var harvestPerTile: Long = initialHarvest
    override var moistureRequired = C400
    override var sunLightOptimal = C130

    override fun applyHarvestDelayDamage(tick: Tick): Boolean {
        var estimateChanged = false
        val currentTick = tick.currentTick

        // if it is not a current tick, a damage should not be applied
        val lastHarvestAppliedTick = lastActionTick[ActionType.HARVESTING]
        if (lastHarvestAppliedTick == null || lastHarvestAppliedTick < harvestWeeks.min()) {
            if (currentTick == harvestWeeks.max()) {
                this.harvestPerTile = (this.harvestPerTile * C09).toLong()
                estimateChanged = true
            }
            if (currentTick == harvestWeeks.max() + 1) {
                this.harvestPerTile = 0
                estimateChanged = true
            }
            if (currentTick > harvestWeeks.max() + 1 && currentTick < RESETTICK) {
                lastTickHarvestEstimate[-1] = 0
                harvestPerTile = 0
            }
        }
        return estimateChanged
    }

    override fun isActionRequired(action: ActionType, parentTile: Tile?, tick: Tick): Boolean {
        val plantationTile = requireNotNull(parentTile as? PlantationTile)
        if (plantationTile.permanentlyDead) return false
        if (harvestPerTile == 0.toLong() && action != ActionType.IRRIGATING) return false
        var actionRequired = false
        val currentTick = tick.currentTick
        when (action) {
            ActionType.CUTTING -> {
                if (cuttingWeeks.contains(currentTick)) {
                    actionRequired = true
                }
            }
            ActionType.MOWING -> {
                if (mowingWeeks.contains(currentTick)) {
                    actionRequired = true
                }
            }
            ActionType.HARVESTING -> {
                if (currentTick >= harvestWeeks.min() && currentTick <= harvestWeeks.max() + 1) {
                    actionRequired = true
                }
            }
            ActionType.IRRIGATING -> {
                val plant = parentTile?.plant
                if (plant != null && requireNotNull(parentTile.moisture) < plant.moistureRequired &&
                    requireNotNull(parentTile.moisture) != requireNotNull(
                        parentTile.capacity
                    )
                ) {
                    actionRequired = true
                }
            }
            else -> {}
        }
        return actionRequired
    }
}
