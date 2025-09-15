package net.iczelia.tile

import net.iczelia.entity.ActionType

abstract class PlantationPlant (private val plantType: PlantType) : Plant(plantType) {
    protected var cuttingWeeks: List<Int> = ArrayList();
    protected var mowingWeeks: List<Int> = ArrayList();

    protected fun applyCuttingDelayDamage(tick: Tick) {
        val lastCut: Int? = this.lastActionTick.get(ActionType.CUTTING)
        val firstCuttingTick = cuttingWeeks.min()
        val lastCuttingTick = cuttingWeeks.max()
        if(lastCut == null || lastCut!! < firstCuttingTick) {
            val currentTick = tick.currentTick
            if(currentTick == lastCuttingTick){
                this.harvestPerTile /= 2
            }
        }

    }
    protected fun applyMowingDelayDamage(tick: Tick) {
        val currentTick = tick.currentTick
        if (mowingWeeks.contains(currentTick)){
            val lastMow = this.lastActionTick.get(ActionType.MOWING)
            if (lastMow != null && currentTick != lastMow!!) {
                this.harvestPerTile = (this.harvestPerTile * 0.9).toLong()
            }
        }
    }
    override fun applyAnimalAttackDamage(tick: Tick) {} //TODO
    override fun updateHarvestEstimate(parentTile: Tile, tick: Tick) {} //TODO
    override fun harvestApplied(tick: Tick) {} //TODO
    fun cuttingApplied(tick: Tick) {} //TODO
    fun mowingApplied(tick: Tick) {} //TODO
}