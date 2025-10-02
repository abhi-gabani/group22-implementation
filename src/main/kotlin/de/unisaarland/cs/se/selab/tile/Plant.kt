package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

// this number just needs to be some negative number for initializing tick
const val INITIAL_TICK = -100
const val C095 = 0.95
const val C3 = 3
const val C9 = 9
const val YEAR = 24
const val FALLOWTICKS = 4
const val SUNLIGHT_DAMAGE_DIFF = 25
const val SUNLIGHT_DAMAGE_COEF = 0.9
const val MOISTURE_DAMAGE_DIFF = 100
const val MOISTURE_DAMAGE = 50
const val RESETTICK = 21
const val PERCENT = 100

/**
 * Abstract base class for all the plants in the simulation.
 *
 * Handles basic properties like moisture, sunlight, pollination,
 * and current estimated harvest.
 *
 * Has default functions common for all the plants in the simulation
 * (damages - extra sunlight and moisture)
 */
abstract class Plant(val plantType: PlantType) {
    abstract var moistureRequired: Int
    abstract var sunLightOptimal: Int
    abstract var harvestPerTile: Long
    abstract var bloomingWeeks: List<Int>
    abstract var harvestWeeks: List<Int>
    var lastPollination = Tick(INITIAL_TICK, INITIAL_TICK, INITIAL_TICK)
    var lastDrought = Tick(INITIAL_TICK, INITIAL_TICK, INITIAL_TICK)
    var lastAnimalAttack = Tick(INITIAL_TICK, INITIAL_TICK, INITIAL_TICK)
    var animalAttackCounter = 0
    val pollinationEffects = mutableListOf<Double>()
    val lastActionTick: MutableMap<ActionType, Int> = HashMap()
    val lastTickHarvestEstimate: MutableMap<Int, Long> = HashMap()
    abstract var initialHarvest: Long
    // in the field plants used only in updateHarvestEstimate to see
    // whether the harvest changed since the beginning of tick 0

    protected fun applyExtraSunLightPenalty(hours: Int) {
        var h = hours
        while (h >= SUNLIGHT_DAMAGE_DIFF) {
            harvestPerTile = (harvestPerTile * SUNLIGHT_DAMAGE_COEF).toLong()
            h -= SUNLIGHT_DAMAGE_DIFF
        }
    }

    protected fun applyMoistureDamage(moistureLevel: Int): Boolean {
        var estimateChanged = false
        if (harvestPerTile <= 0) return false
        if (moistureLevel <= 0 && harvestPerTile > 0) {
            harvestPerTile = 0
            return true
        }
        if (moistureLevel <= moistureRequired - MOISTURE_DAMAGE_DIFF) {
            harvestPerTile -= MOISTURE_DAMAGE * ((moistureRequired - moistureLevel) / PERCENT)
            if (harvestPerTile < 0) harvestPerTile = 0
            estimateChanged = true
        }
        return estimateChanged
    }

    protected open fun applyPollinationBonus(tick: Tick) {
        if (lastPollination.currentTick == tick.currentTick && bloomingWeeks.contains(tick.currentTick)) {
            val polEffectClone = pollinationEffects.toList()
            for (pollinationEffect in polEffectClone) {
                val mul = (pollinationEffect + PERCENT) / PERCENT.toDouble()
                harvestPerTile = (harvestPerTile * mul).toLong()
            }
            pollinationEffects.clear()
        }
    }

    protected abstract fun applyDroughtDamage(parentTile: Tile, tick: Tick)

    /**
     * Updates the estimated harvest amount based on current conditions,
     * such as sunlight, moisture, or delayed actions.
     *
     * Is different for plantation and filed plants but the same for the
     * subclasses (particular plants), so there has to be only two implementations.
     *
     * @param parentTile The tile the plant is on.
     * @param tick The current simulation tick.
     */
    abstract fun updateHarvestEstimate(parentTile: Tile, tick: Tick)

    /**
     * Checks if a specific action is required for this plant at the given time.
     *
     * Needs to be abstract, because is specific for all the plants in the simulation
     * (different actions might be required depending on the conditions)
     *
     * @param action The type of the action  (e.g., SOWING, WEEDING, HARVESTING).
     * @param parentTile The tile the plant is on (might be null for IRRIGATION action).
     * @param tick The current simulation tick.
     * @return True if the action should be performed now.
     */
    abstract fun isActionRequired(action: ActionType, parentTile: Tile?, tick: Tick): Boolean

    /**
     * Marks the plant as harvested for the current tick.
     *
     * Needs to be abstract since is different for
     * plantation and field plants
     *
     * @param tick The current simulation tick.
     */
    abstract fun harvestApplied(tick: Tick)

    /**
     * applies the harvest delay damage given the tick
     */
    abstract fun applyHarvestDelayDamage(tick: Tick): Boolean

    /**
     * If the animal attack incident happened last tick,
     * applies the damage depending on the plant
     *
     * @param tick The current simulation tick.
     */
    abstract fun applyAnimalAttackDamage(tick: Tick)

    /**
     * eriuvubie
     */
    open fun harvestInitialize(tick: Tick) {
        // empty
    }
}
