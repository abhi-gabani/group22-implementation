package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

// this number just needs to be some negative number for initializing tick
const val INITIAL_TICK = -100
const val C50 = 50
const val C90 = 90
const val C100 = 100
const val C120 = 120
const val C130 = 130
const val C150 = 150
const val C250 = 250
const val C300 = 300
const val C400 = 400
const val C450 = 450
const val C500 = 500
const val C600 = 600
const val C03 = 0.3
const val C08 = 0.8
const val C09 = 0.9
const val C095 = 0.95
const val C3 = 3
const val C9 = 9
const val C500000: Long = 500000
const val C800000: Long = 800000
const val C1000000: Long = 1000000
const val C1200000: Long = 1200000
const val C1500000: Long = 1500000
const val C1700000: Long = 1700000
const val YEAR = 24
const val FALLOWTICKS = 4
const val SUNLIGHT_DAMAGE_DIFF = 25
const val MOISTURE_DAMAGE_DIFF = 100
const val MOISTURE_DAMAGE = 50
const val RESETTICK = 21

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
            harvestPerTile = (harvestPerTile * C09).toLong()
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
            harvestPerTile -= MOISTURE_DAMAGE * ((moistureRequired - moistureLevel) / C100)
            if (harvestPerTile < 0) harvestPerTile = 0
            estimateChanged = true
        }
        return estimateChanged
    }

    protected open fun applyPollinationBonus(tick: Tick) {
        if (lastPollination.currentTick == tick.currentTick && bloomingWeeks.contains(tick.currentTick)) {
            val polEffectClone = pollinationEffects.toList()
            for (pollinationEffect in polEffectClone) {
                val mul = (pollinationEffect + C100) / C100.toDouble()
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
