package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

const val APPLE_SUNLIGHT_OPTIMAL = 50
const val APPLE_MOISTURE_REQ = 100
const val APPLE_INITIAL_HARVEST: Long = 1700000



/**
 * Represents an apple plant and defines its life cycle,
 * includes all the needed information and functions
 * for the classes Machine and Farm
 */
class Apple : PlantationPlant(PlantType.APPLE) {
    override var cuttingWeeks: List<Int> = listOf(
        Month.NOVEMBER.firstTick - YEAR,
        Month.NOVEMBER.secondTick - YEAR,
        Month.FEBRUARY.firstTick,
        Month.FEBRUARY.secondTick
    )

    // if the simulation starts between ticks 21 and 24, we need to call reset in the simulator,
    // so cutting weeks are current ticks and not curring year ticks

    override var mowingWeeks: List<Int> = listOf(
        Month.JUNE.firstTick,
        Month.SEPTEMBER.firstTick
    )
    override var bloomingWeeks: List<Int> = listOf(
        Month.APRIL.secondTick,
        Month.MAY.firstTick
    )
    override var harvestWeeks: List<Int> = listOf(
        Month.SEPTEMBER.firstTick,
        Month.SEPTEMBER.secondTick,
        Month.OCTOBER.firstTick
    )
    override var initialHarvest: Long = APPLE_INITIAL_HARVEST
    override var harvestPerTile: Long = initialHarvest
    override var moistureRequired = APPLE_MOISTURE_REQ
    override var sunLightOptimal = APPLE_SUNLIGHT_OPTIMAL

    public override fun applyHarvestDelayDamage(tick: Tick): Boolean {
        var estimateChanged = false
        val currentTick = tick.currentTick

        // if it is not a current tick, a damage should not be applied
        val lastHarvestAppliedTick = lastActionTick[ActionType.HARVESTING]
        if (lastHarvestAppliedTick == null || lastHarvestAppliedTick < harvestWeeks.min()) {
            if (currentTick == harvestWeeks.max()) {
                this.harvestPerTile /= 2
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
        val currentTick = tick.currentTick
        if (currentTick == harvestWeeks.max() + 1) {
            this.harvestPerTile /= 2
            lastTickHarvestEstimate[-1] = harvestPerTile
        }
        // for harvestMax + 2 and so on the harvest will reset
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
