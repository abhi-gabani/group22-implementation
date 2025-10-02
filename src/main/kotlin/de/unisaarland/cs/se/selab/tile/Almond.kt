package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

const val ALMOND_SUNLIGHT_OPTIMAL = 130
const val ALMOND_MOISTURE_REQ = 400
const val ALMOND_INITIAL_HARVEST: Long = 800000
const val ALMOND_HARVEST_DELAY_DAMAGE: Long = 800000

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
        Month.JUNE.firstTick,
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
    override var initialHarvest: Long = ALMOND_INITIAL_HARVEST
    override var harvestPerTile: Long = initialHarvest
    override var moistureRequired = ALMOND_MOISTURE_REQ
    override var sunLightOptimal = ALMOND_SUNLIGHT_OPTIMAL

    override fun applyHarvestDelayDamage(tick: Tick): Boolean {
        var estimateChanged = false
        val currentTick = tick.currentTick

        // if it is not a current tick, a damage should not be applied
        val lastHarvestAppliedTick = lastActionTick[ActionType.HARVESTING]
        if (lastHarvestAppliedTick == null || lastHarvestAppliedTick < harvestWeeks.min()) {
            if (currentTick == harvestWeeks.max()) {
                this.harvestPerTile = (this.harvestPerTile * ALMOND_HARVEST_DELAY_DAMAGE).toLong()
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
            this.harvestPerTile = (this.harvestPerTile * ALMOND_HARVEST_DELAY_DAMAGE).toLong()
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
