package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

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
    override var initialHarvest: Long = C1000000
    override var harvestPerTile: Long = initialHarvest
    override var moistureRequired = C500
    override var sunLightOptimal = C130

    override fun applyPollinationBonus(tick: Tick) {
        // does not do anything and is not dependent on the Bee Happy incident
    }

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
        when (action) {
            ActionType.SOWING -> {
                if (currentTick >= sowingWeeks.min() && currentTick <= sowingWeeks.max() + 2) {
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
                if (plant != null && requireNotNull(parentTile.moisture) < plant.moistureRequired) {
                    actionRequired = true
                }
            }
            ActionType.HARVESTING -> {
                if (tick.currentYearTick >= harvestWeeks.min() && tick.currentYearTick <= harvestWeeks.max()) {
                    actionRequired = true
                }
            }
            else -> {}
        }
        return actionRequired
    }

    override fun sowingApplied(tick: Tick) {
        var currentTick = tick.currentTick
        this.lastActionTick[ActionType.SOWING] = currentTick
        val mutableWeedingWeeks: MutableList<Int> = mutableListOf()
        currentTick += 2
        while (currentTick <= Month.OCTOBER.secondTick) {
            mutableWeedingWeeks.add(currentTick)
            currentTick += 2
        }
        this.weedingWeeks = mutableWeedingWeeks
    }
}
