package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType
import kotlin.math.pow

abstract class Plant(private val plantType: PlantType) {
    var moistureRequired = 0;
    protected var sunLightOptimal = 0;
    var harvestPerTile: Long = 0;
    protected var bloomingWeeks = ArrayList<Int>()
    var harvestWeeks = ArrayList<Int>();
    protected var pollinationWeeks = ArrayList<Int>();
    var lastPollination = Tick(0, 0, 0);
    var lastAnimalAttack = Tick(0, 0, 0);
    var pollinationEffect = 0.0;
    protected var lastActionTick: MutableMap<ActionType, Int> = HashMap();
    var lastEstimateHarvestChange = Tick(0, 0, 0);

    protected fun applyExtraSunLightPenalty(hours: Int) {
        harvestPerTile = (harvestPerTile * 0.9.pow(((sunLightOptimal - hours) / 25).toInt())).toLong();
    }

    protected fun applyMoistureDamage(moistureLevel: Int): Boolean {
        var estimateChanged = false
        if(moistureLevel <= moistureRequired - 100){
            harvestPerTile -= (50 * ((moistureLevel - moistureRequired) / 100).toInt());
            estimateChanged = true
        }
        return estimateChanged
    }

    protected open fun applyPollinationBonus(tick: Tick) {
        //TODO Logic Implementation
        harvestPerTile = (harvestPerTile * pollinationEffect).toLong();
    }

    abstract fun updateHarvestEstimate(parentTile: Tile, tick: Tick)
    abstract fun isActionRequired(action: ActionType, parentTile: Tile, tick: Tick): Boolean
    abstract fun harvestApplied(tick: Tick)
    protected abstract fun applyHarvestDelayDamage(tick: Tick): Boolean
    protected abstract fun applyAnimalAttackDamage(tick: Tick)

}