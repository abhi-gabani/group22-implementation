package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

const val POTATO_SUNLIGHT_OPTIMAL = 130
const val POTATO_MOISTURE_REQ = 500
const val POTATO_INITIAL_HARVEST: Long = 1000000
const val POTATO_BLOOMING_WEEKS_DIFF = 4

/**
 * Represents a potato plant and defines its life cycle,
 * includes all the needed information and functions
 * for the classes Machine and Farm
 */
class Potato : FieldPlant(PlantType.POTATO) {
    override var sowingWeeks: List<Int> = listOf(
        Month.APRIL.firstTick,
        Month.APRIL.secondTick,
        Month.MAY.firstTick,
        Month.MAY.secondTick
    )
    override var weedingWeeks: List<Int> = emptyList()
    override var bloomingWeeks: List<Int> = emptyList()
    override var harvestWeeks: List<Int> = listOf(
        Month.SEPTEMBER.firstTick,
        Month.SEPTEMBER.secondTick,
        Month.OCTOBER.firstTick,
        Month.OCTOBER.secondTick
    )
    override var initialHarvest: Long = POTATO_INITIAL_HARVEST
    override var harvestPerTile: Long = initialHarvest
    override var moistureRequired = POTATO_MOISTURE_REQ
    override var sunLightOptimal = POTATO_SUNLIGHT_OPTIMAL

    override fun applyPollinationBonus(tick: Tick) {
        // does not do anything and is not dependent on the Bee Happy incident
    }

    override fun applyHarvestDelayDamage(tick: Tick): Boolean {
        var estimateChanged = false
        val currentYearTick = tick.currentYearTick

        val harvestingAppliedTick = lastActionTick[ActionType.HARVESTING]
        if (currentYearTick == harvestWeeks.max() && harvestingAppliedTick == null) {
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
        val currentTickClone = tick.currentTick
        this.bloomingWeeks = listOf(currentTick + POTATO_BLOOMING_WEEKS_DIFF)
        this.lastActionTick[ActionType.SOWING] = currentTick
        val mutableWeedingWeeks: MutableList<Int> = mutableListOf()
        currentTick += 2
        while (currentTick <= harvestWeeks.max() + currentTickClone) {
            mutableWeedingWeeks.add(currentTick)
            currentTick += 2
        }
        this.weedingWeeks = mutableWeedingWeeks
    }
}
