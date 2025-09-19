package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.logger.Logger

abstract class FieldPlant(private val plantType: PlantType): Plant(plantType) {
    protected var sowingWeeks: List<Int> = ArrayList() // currentYearTick is used (currentTick for everything else)
    protected var weedingWeeks: List<Int> = ArrayList()

    protected fun applyWeedingDelayDamage(tick: Tick): Boolean {
        var estimateChanged = false
        val currentTick = tick.currentTick
        if(weedingWeeks.contains(currentTick)) {
            val lastWeedingTick = lastActionTick[ActionType.WEEDING]
            if(lastWeedingTick != currentTick) {
                this.harvestPerTile = (this.harvestPerTile * 0.9).toLong()
                lastEstimateHarvestChange = tick
                estimateChanged = true
            }
        }
        return estimateChanged
    }

    protected fun applySowingDelayDamage(tick: Tick): Boolean {
        var estimateChanged = false
        val currentTick = tick.currentTick

        // if it is not a current tick, a damage should not be applied
        val sowingAppliedTick = lastActionTick[ActionType.SOWING]
        if(sowingAppliedTick != currentTick) return estimateChanged

        val lastSowingTick = sowingWeeks.max()
        if(currentTick == lastSowingTick + 1) {
            this.harvestPerTile = (this.harvestPerTile * 0.8).toLong()
            lastEstimateHarvestChange = tick
            estimateChanged = true
        }
        if(currentTick == lastSowingTick + 2){
            this.harvestPerTile = (this.harvestPerTile * 0.64).toLong()
            lastEstimateHarvestChange = tick
            estimateChanged = true
        }
        return estimateChanged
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
        val irrigatingDelayed = this.applyMoistureDamage(tileMoisture!!)

        //weeding delay damage
        val weedingDelayed = this.applyWeedingDelayDamage(tick)

        //harvest delay damage
        val harvestDelayed = this.applyHarvestDelayDamage(tick)

        //incidents applied
        this.applyAnimalAttackDamage(tick)
        this.applyPollinationBonus(tick)

        //Logging
        val actionDelayed = mutableSetOf<String>()
        if(weedingDelayed) actionDelayed.add("WEEDING")
        if(irrigatingDelayed) actionDelayed.add("IRRIGATING")
        if(harvestDelayed) actionDelayed.add("HARVESTING")
        Logger.getInstance().logRequiredActionsNotPerformed(parentTile.id, actionDelayed)
    }

    override fun applyAnimalAttackDamage(tick: Tick) {
        this.harvestPerTile /= 2
        lastEstimateHarvestChange = tick
    }

    abstract fun sowingApplied(tick: Tick)

    override fun harvestApplied(tick: Tick) {
        this.lastActionTick[ActionType.HARVESTING] = tick.currentTick
    }

    fun weedingApplied(tick: Tick) {
        this.lastActionTick[ActionType.WEEDING] = tick.currentTick
    }

    companion object {
        fun isSowingTime(plantType: PlantType, tick: Tick): Boolean {
            when(plantType) {
                PlantType.WHEAT -> {
                    val wheat = Wheat()
                    val currentTick = tick.currentYearTick
                    if(currentTick >= wheat.sowingWeeks.min() && currentTick <= wheat.sowingWeeks.max() +2) return true
                    return false
                }
                PlantType.POTATO -> {
                    val potato = Potato()
                    val currentTick = tick.currentYearTick
                    if(currentTick >= potato.sowingWeeks.min() && currentTick <= potato.sowingWeeks.max() +2) return true
                    return false
                }
                PlantType.OAT -> {
                    val oat = Oat()
                    val currentTick = tick.currentYearTick
                    if(currentTick >= oat.sowingWeeks.min() && currentTick <= oat.sowingWeeks.max() +2) return true
                    return false
                }
                PlantType.PUMPKIN -> {
                    val pumpkin = Pumpkin()
                    val currentTick = tick.currentYearTick
                    if(currentTick >= pumpkin.sowingWeeks.min() && currentTick <= pumpkin.sowingWeeks.max() +2) return true
                    return false
                }
                else -> return false
            }
        }
    }
}