package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

abstract class FieldPlant(private val plantType: PlantType) : Plant(plantType) {
    protected var sowingWeeks: List<Int> = ArrayList();
    protected var weedingWeeks: List<Int> = ArrayList();

    protected fun applyWeedingDelayDamage(tick: Tick) {
        val currentTick = tick.currentTick
        if(weedingWeeks.contains(currentTick)) {
            val lastWeedingTick = lastActionTick[ActionType.WEEDING]
            if(lastWeedingTick != currentTick) {
                this.harvestPerTile = (this.harvestPerTile * 0.9).toLong()
                lastEstimateHarvestChange = tick
            }
        }
    }

    protected fun applySowingDelayDamage(tick: Tick) {
        val currentTick = tick.currentTick

        // if it is not a current tick, a damage should not be applied
        val sowingAppliedTick = lastActionTick[ActionType.SOWING]
        if(sowingAppliedTick != currentTick) return

        val lastSowingTick = sowingWeeks.max()
        if(currentTick == lastSowingTick + 1) {
            this.harvestPerTile = (this.harvestPerTile * 0.8).toLong()
            lastEstimateHarvestChange = tick
        }
        if(currentTick == lastSowingTick + 2){
            this.harvestPerTile = (this.harvestPerTile * 0.64).toLong()
            lastEstimateHarvestChange = tick
        }
    }

    override fun updateHarvestEstimate(parentTile: Tile, tick: Tick) {
        //sowing delay damage
        this.applySowingDelayDamage(tick)

        //sunlight damage
        val tileSunlight = parentTile.sunlight
        val sunlightDiff = tileSunlight!! - sunLightOptimal
        this.applyExtraSunLightPenalty(sunlightDiff)

        //soil moisture damage
        val tileMoisture = parentTile.moisture
        this.applyMoistureDamage(tileMoisture!!)

        //weeding delay damage
        this.applyWeedingDelayDamage(tick)

        //harvest delay damage
        this.applyHarvestDelayDamage(tick)

        //incidents applied
        this.applyAnimalAttackDamage(tick)
        this.applyPollinationBonus(tick)
    }

    override fun applyAnimalAttackDamage(tick: Tick) {
        this.harvestPerTile /= 2
        lastEstimateHarvestChange = tick
    }

    abstract fun sowingApplied(tick: Tick)

    fun harvestApplied(tick: Tick) {
        this.lastActionTick[ActionType.HARVESTING] = tick.currentTick
    }

    fun weedingApplied(tick: Tick) {
        this.lastActionTick[ActionType.WEEDING] = tick.currentTick
    }
}