package net.iczelia.tile

import kotlin.math.pow
import net.iczelia.entity.ActionType

abstract class Plant(private val plantType: PlantType) {
    protected var moistureRequired = 0;
    protected var sunLightOptimal = 0;
    var harvestPerTile: Long = 0;
    protected var bloomStart = Tick(0, 0, 0);
    protected var bloomDuration = 0;
    protected var harvestWeeks = ArrayList<Int>();
    protected var pollinationWeeks = ArrayList<Int>();
    var lastPollination = Tick(0, 0, 0);
    var lastAnimalAttack = Tick(0, 0, 0);
    var pollinationEffect = 0.0;
    protected var lastActionTick: MutableMap<ActionType, Int> = HashMap();
    var lastEstimateHarvestChange = Tick(0, 0, 0);

    protected fun applyExtraSunLightPenalty(hours: Int) {
        harvestPerTile = (harvestPerTile * 0.9.pow(((sunLightOptimal - hours) / 25).toInt())).toLong();
    }

    protected fun applyMoistureDamage(moistureLevel: Int) {
        harvestPerTile -= (50 * ((moistureLevel - moistureRequired) / 100).toInt());
    }

    protected open fun applyPollinationBonus (tick: Tick){
        //TODO Logic Implementation
        harvestPerTile = (harvestPerTile * pollinationEffect).toLong();
    }

    abstract fun updateHarvestEstimate (parentTile: Tile, tick: Tick)
    abstract fun isActionRequired(action: ActionType, tick: Tick)
    abstract fun isActionDelayed(action: ActionType, tick: Tick)
    abstract fun harvestApplied(tick: Tick)
    protected abstract fun applyHarvestDelayDamage(tick: Tick)
    protected abstract fun applyAnimalAttackDamage(tick: Tick)

}