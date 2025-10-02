package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType
import kotlin.compareTo
import kotlin.text.compareTo

const val OAT_SUNLIGHT_OPTIMAL = 90
const val OAT_MOISTURE_REQ = 300
const val OAT_INITIAL_HARVEST: Long = 1200000
const val OAT_WEEDING_AFTER_SOWING_WEEKS = 3
const val OAT_HARVEST_DELAY_DAMAGE = 0.8

/**
 * Represents an oat plant and defines its life cycle,
 * includes all the needed information and functions
 * for the classes Machine and Farm
 */
class Oat : FieldPlant(PlantType.OAT) {
    override var sowingWeeks: List<Int> = listOf(Month.MARCH.secondTick)
    override var weedingWeeks: List<Int> = emptyList()
    override var bloomingWeeks: List<Int> = emptyList()
    override var harvestWeeks: List<Int> = listOf(
        Month.JULY.firstTick,
        Month.JULY.secondTick,
        Month.AUGUST.firstTick,
        Month.AUGUST.secondTick
    )
    override var initialHarvest: Long = OAT_INITIAL_HARVEST
    override var harvestPerTile: Long = initialHarvest
    override var moistureRequired = OAT_MOISTURE_REQ
    override var sunLightOptimal = OAT_SUNLIGHT_OPTIMAL

    override fun applyPollinationBonus(tick: Tick) {
        // does not do anything and is not dependent on the Bee Happy incident
    }

    override fun applyHarvestDelayDamage(tick: Tick): Boolean {
        var estimateChanged = false
        val currentYearTick = tick.currentYearTick

        val harvestingAppliedTick = lastActionTick[ActionType.HARVESTING]
        if (harvestingAppliedTick == null) {
            if (currentYearTick == harvestWeeks.max()) {
                this.harvestPerTile = (this.harvestPerTile * OAT_HARVEST_DELAY_DAMAGE).toLong()
                estimateChanged = true
            }
            if (currentYearTick == harvestWeeks.max() + 1) {
                this.harvestPerTile = (this.harvestPerTile * OAT_HARVEST_DELAY_DAMAGE).toLong()
                estimateChanged = true
            }
            if (currentYearTick == harvestWeeks.max() + 2) {
                this.harvestPerTile = 0
                estimateChanged = true
            }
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
                if (currentYearTick >= harvestWeeks.min() && currentYearTick <= harvestWeeks.max() + 2) {
                    actionRequired = true
                }
            }
            else -> {}
        }
        return actionRequired
    }

    override fun sowingApplied(tick: Tick) {
        val currentTick = tick.currentTick
        this.lastActionTick[ActionType.SOWING] = currentTick
        this.weedingWeeks = listOf<Int>(currentTick + 1, currentTick + 2, currentTick + OAT_WEEDING_AFTER_SOWING_WEEKS)
    }
}
