package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

const val GRAPE_INITIAL_HARVEST: Long = 1200000
const val GRAPE_MOISTURE_REQ = 250
const val GRAPE_SUNLIGHT_OPTIMAL = 150
const val GRAPE_MOWING_DELAY_DAMAGE = 0.9
const val GRAPE_HARVESTING_DELAY_DAMAGE = 0.95
const val GRAPE_HARVESTING_DELAY_WEEKS = 3

/**
 * Represents a grape plant and defines its life cycle,
 * includes all the needed information and functions
 * for the classes Machine and Farm
 */

class Grape : PlantationPlant(PlantType.GRAPE) {
    override var cuttingWeeks: List<Int> = listOf(
        Month.JULY.secondTick,
        Month.AUGUST.firstTick,
        Month.AUGUST.secondTick
    )
    override var mowingWeeks: List<Int> = listOf(
        Month.APRIL.firstTick,
        Month.JULY.firstTick
    )
    override var bloomingWeeks: List<Int> = listOf(
        Month.JUNE.secondTick,
        Month.JULY.firstTick
    )
    override var harvestWeeks: List<Int> = listOf(
        Month.SEPTEMBER.firstTick
    )
    override var initialHarvest: Long = GRAPE_INITIAL_HARVEST
    override var harvestPerTile: Long = initialHarvest
    override var moistureRequired = GRAPE_MOISTURE_REQ
    override var sunLightOptimal = GRAPE_SUNLIGHT_OPTIMAL

    override fun applyHarvestDelayDamage(tick: Tick): Boolean {
        var estimateChanged = false
        val currentTick = tick.currentTick

        // if it is not a current tick, a damage should not be applied
        val lastHarvestAppliedTick = lastActionTick[ActionType.HARVESTING]
        if (lastHarvestAppliedTick == null || lastHarvestAppliedTick < harvestWeeks.min()) {
            if (currentTick >= harvestWeeks.max() && currentTick <= harvestWeeks.max() + 2) {
                this.harvestPerTile = (this.harvestPerTile * GRAPE_HARVESTING_DELAY_DAMAGE).toLong()
                estimateChanged = true
            }
            if (currentTick == harvestWeeks.max() + GRAPE_HARVESTING_DELAY_WEEKS) {
                this.harvestPerTile = 0
                estimateChanged = true
            }
            if (currentTick > harvestWeeks.max() + GRAPE_HARVESTING_DELAY_WEEKS && currentTick < RESETTICK) {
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
            this.harvestPerTile = (this.harvestPerTile * GRAPE_HARVESTING_DELAY_DAMAGE).toLong()
            lastTickHarvestEstimate[-1] = harvestPerTile
        }
        if (currentTick == harvestWeeks.max() + 2) {
            this.harvestPerTile = (this.harvestPerTile * GRAPE_HARVESTING_DELAY_DAMAGE).toLong()
            this.harvestPerTile = (this.harvestPerTile * GRAPE_HARVESTING_DELAY_DAMAGE).toLong()
            lastTickHarvestEstimate[-1] = harvestPerTile
        }
        if (currentTick == harvestWeeks.max() + 3) {
            this.harvestPerTile = (this.harvestPerTile * GRAPE_HARVESTING_DELAY_DAMAGE).toLong()
            this.harvestPerTile = (this.harvestPerTile * GRAPE_HARVESTING_DELAY_DAMAGE).toLong()
            this.harvestPerTile = (this.harvestPerTile * GRAPE_HARVESTING_DELAY_DAMAGE).toLong()
            lastTickHarvestEstimate[-1] = harvestPerTile
        }
        if (currentTick > harvestWeeks.max() + 3 && currentTick < Month.NOVEMBER.firstTick) {
            this.harvestPerTile = 0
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
                actionRequired = mowingWeeks.contains(currentTick)
            }
            ActionType.HARVESTING -> {
                actionRequired = currentTick >= harvestWeeks.min() &&
                    currentTick <= harvestWeeks.max() + GRAPE_HARVESTING_DELAY_WEEKS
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

    override fun applyMowingDelayDamage(tick: Tick): Boolean {
        val currentTick = tick.currentTick
        var estimateChanged = false
        // if the current tick is in the mowing tick
        if (mowingWeeks.contains(currentTick)) {
            val lastMow = this.lastActionTick[ActionType.MOWING]
            // if we didn't do cutting this tick even though we had to
            val condition = lastMow == null || currentTick != lastMow
            if (condition) {
                this.harvestPerTile = (this.harvestPerTile * GRAPE_MOWING_DELAY_DAMAGE).toLong() // apply 10% damage
                estimateChanged = true
            }
        }
        return estimateChanged
    }

    override fun applyAnimalAttackDamage(tick: Tick) {
        repeat(animalAttackCounter) {
            val currentTick = tick.currentTick
            val bearAttackTime = this.lastAnimalAttack.currentTick
            if (currentTick == bearAttackTime) {
                this.harvestPerTile /= 2
            }
        }
        animalAttackCounter = 0
    }

    override fun applyPollinationBonus(tick: Tick) {
        // does not do anything and is not dependent on the Bee Happy incident
    }
}
