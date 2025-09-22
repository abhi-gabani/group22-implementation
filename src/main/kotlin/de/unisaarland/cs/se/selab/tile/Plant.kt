package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType
import kotlin.math.pow

const val C25 = 25
const val C50 = 50
const val C100 = 100
const val C03 = 0.3
const val C08 = 0.8
const val C095 = 0.95
const val C3 = 3
const val C9 = 9

abstract class Plant(val plantType: PlantType) {
    var moistureRequired = 0
    protected var sunLightOptimal = 0
    var harvestPerTile: Long = 0
    abstract var bloomingWeeks: List<Int>
    abstract var harvestWeeks: List<Int>
    var lastPollination = Tick(0, 0, 0)
    var lastAnimalAttack = Tick(0, 0, 0)
    var pollinationEffect = 0.0
    protected var lastActionTick: MutableMap<ActionType, Int> = HashMap()
    var lastEstimateHarvestChange = Tick(0, 0, 0)

    protected fun applyExtraSunLightPenalty(hours: Int) {
        harvestPerTile = (harvestPerTile * 0.9.pow((sunLightOptimal - hours) / C25)).toLong()
    }

    protected fun applyMoistureDamage(moistureLevel: Int): Boolean {
        var estimateChanged = false
        if (moistureLevel <= moistureRequired - C100) {
            harvestPerTile -= C50 * ((moistureLevel - moistureRequired) / C100)
            estimateChanged = true
        }
        return estimateChanged
    }

    protected open fun applyPollinationBonus(tick: Tick) {
        // TODO Logic Implementation
        harvestPerTile = (harvestPerTile * pollinationEffect).toLong()
    }

    abstract fun updateHarvestEstimate(parentTile: Tile, tick: Tick)
    abstract fun isActionRequired(action: ActionType, parentTile: Tile?, tick: Tick): Boolean
    abstract fun harvestApplied(tick: Tick)
    protected abstract fun applyHarvestDelayDamage(tick: Tick): Boolean
    protected abstract fun applyAnimalAttackDamage(tick: Tick)
}
