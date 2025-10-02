package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

const val CHERRY_SUNLIGHT_OPTIMAL = 120
const val CHERRY_MOISTURE_REQ = 150
const val CHERRY_INITIAL_HARVEST: Long = 1200000
const val CHERRY_HARVEST_DELAY_DAMAGE = 0.3

/**
 * Represents a cherry plant and defines its life cycle,
 * includes all the needed information and functions
 * for the classes Machine and Farm
 */
class Cherry : PlantationPlant(PlantType.CHERRY) {
    override var cuttingWeeks: List<Int> = listOf(
        Month.NOVEMBER.firstTick - YEAR,
        Month.NOVEMBER.secondTick - YEAR,
        Month.FEBRUARY.firstTick,
        Month.FEBRUARY.secondTick
    )
    override var mowingWeeks: List<Int> = listOf(
        Month.JUNE.firstTick
    )
    override var bloomingWeeks: List<Int> = listOf(
        Month.APRIL.secondTick,
        Month.MAY.firstTick
    )
    override var harvestWeeks: List<Int> = listOf(
        Month.JULY.firstTick,
        Month.JULY.secondTick
    )
    override var initialHarvest: Long = CHERRY_INITIAL_HARVEST
    override var harvestPerTile: Long = initialHarvest
    override var moistureRequired = CHERRY_MOISTURE_REQ
    override var sunLightOptimal = CHERRY_SUNLIGHT_OPTIMAL

    override fun applyHarvestDelayDamage(tick: Tick): Boolean {
        var estimateChanged = false
        val currentTick = tick.currentTick

        // if it is not a current tick, a damage should not be applied
        val lastHarvestAppliedTick = lastActionTick[ActionType.HARVESTING]
        if (lastHarvestAppliedTick == null || lastHarvestAppliedTick < harvestWeeks.min()) {
            if (currentTick == harvestWeeks.max()) {
                this.harvestPerTile = (this.harvestPerTile * CHERRY_HARVEST_DELAY_DAMAGE).toLong()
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

    /** c */
    override fun harvestInitialize(tick: Tick) {
        val currentTick = tick.currentYearTick
        if (currentTick == harvestWeeks.max() + 1) {
            harvestPerTile = (harvestPerTile * CHERRY_HARVEST_DELAY_DAMAGE).toLong()
            lastTickHarvestEstimate[-1] = harvestPerTile
        }
        if (currentTick > harvestWeeks.max() + 1 && currentTick < Month.NOVEMBER.firstTick) {
            harvestPerTile = 0
            lastTickHarvestEstimate[-1] = harvestPerTile
        }
    }

    override fun isActionRequired(action: ActionType, parentTile: Tile?, tick: Tick): Boolean {
        val plantationTile = requireNotNull(parentTile as? PlantationTile)
        if (plantationTile.permanentlyDead) return false
        if (harvestPerTile == 0.toLong() && action != ActionType.IRRIGATING) return false
        var actionRequired = false
        val currentTick = tick.currentTick
        val lastTickAction = this.lastActionTick.getOrDefault(action, INITIAL_TICK)
        when (action) {
            ActionType.CUTTING -> {
                actionRequired = cuttingWeeks.contains(currentTick) && lastTickAction < cuttingWeeks.min()
            }
            ActionType.MOWING -> {
                actionRequired = mowingWeeks.contains(currentTick) &&
                    !(currentTick == lastAnimalAttack.currentTick || currentTick == lastAnimalAttack.currentTick + 1)
            }
            ActionType.HARVESTING -> {
                actionRequired = currentTick >= harvestWeeks.min() && currentTick <= harvestWeeks.max() + 1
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
