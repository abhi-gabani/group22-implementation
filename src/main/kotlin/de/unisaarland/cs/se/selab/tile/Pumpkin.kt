package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

const val PUMPKIN_SUNLIGHT_OPTIMAL = 120
const val PUMPKIN_MOISTURE_REQ = 600
const val PUMPKIN_INITIAL_HARVEST: Long = 500000

/**
 * Represents a pumpkin plant and defines its life cycle,
 * includes all the needed information and functions
 * for the classes Machine and Farm
 */
class Pumpkin : FieldPlant(PlantType.PUMPKIN) {
    override var sowingWeeks: List<Int> = listOf(
        Month.MAY.secondTick,
        Month.JUNE.firstTick,
        Month.JUNE.secondTick
    )
    override var weedingWeeks: List<Int> = emptyList()
    override var bloomingWeeks: List<Int> = emptyList()
    override var harvestWeeks: List<Int> = listOf(
        Month.SEPTEMBER.firstTick,
        Month.SEPTEMBER.secondTick,
        Month.OCTOBER.firstTick,
        Month.OCTOBER.secondTick
    )

    override var initialHarvest: Long = PUMPKIN_INITIAL_HARVEST
    override var harvestPerTile: Long = initialHarvest
    override var moistureRequired = PUMPKIN_MOISTURE_REQ
    override var sunLightOptimal = PUMPKIN_SUNLIGHT_OPTIMAL

    override fun applyHarvestDelayDamage(tick: Tick): Boolean {
        var estimateChanged = false
        val currentYearTick = tick.currentYearTick
        if (currentYearTick == harvestWeeks.max() && lastActionTick[ActionType.HARVESTING] == null) {
            harvestPerTile = 0
            estimateChanged = true
        }
        return estimateChanged
    }

    override fun isActionRequired(action: ActionType, parentTile: Tile?, tick: Tick): Boolean {
        var actionRequired = false
        val currentTick = tick.currentTick
        val currentYearTick = tick.currentYearTick
        when (action) {
            ActionType.SOWING -> {
                if (currentYearTick >= sowingWeeks.min() && currentYearTick <= sowingWeeks.max() + 2) {
                    actionRequired = true
                }
            }
            ActionType.WEEDING -> {
                if (weedingWeeks.contains(currentTick)) {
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
            ActionType.HARVESTING -> {
                if (currentYearTick >= harvestWeeks.min() && currentYearTick <= harvestWeeks.max()) {
                    actionRequired = true
                }
            }
            else -> {}
        }
        return actionRequired
    }

    override fun sowingApplied(tick: Tick) {
        var currentTick = tick.currentTick
        this.bloomingWeeks = listOf(currentTick + 2 + 1, currentTick + 3 + 1)
        this.lastActionTick[ActionType.SOWING] = currentTick
        val mutableWeedingWeeks: MutableList<Int> = mutableListOf()
        currentTick += 2
        while (currentTick <= harvestWeeks.max() + tick.currentTick) {
            mutableWeedingWeeks.add(currentTick)
            currentTick += 2
        }
        this.weedingWeeks = mutableWeedingWeeks
    }
}
