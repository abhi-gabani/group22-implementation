package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.logger.Logger

const val WEEDING_FACTOR = 0.9
const val SOWING_FACTOR1 = 0.8
const val SOWING_FACTOR2 = 0.64
const val C08 = 0.8
const val C3 = 3
const val C9 = 9

abstract class FieldPlant(plantType: PlantType) : Plant(plantType) {
    abstract var sowingWeeks: List<Int>
    abstract var weedingWeeks: List<Int>

    protected fun applyWeedingDelayDamage(tick: Tick): Boolean {
        var estimateChanged = false
        val currentTick = tick.currentTick
        if (weedingWeeks.contains(currentTick)) {
            val lastWeedingTick = lastActionTick[ActionType.WEEDING]
            if (lastWeedingTick != currentTick) {
                this.harvestPerTile = (this.harvestPerTile * WEEDING_FACTOR).toLong()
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
        if (sowingAppliedTick != currentTick) return estimateChanged

        val lastSowingTick = sowingWeeks.max()
        if (currentTick == lastSowingTick + 1) {
            this.harvestPerTile = (this.harvestPerTile * SOWING_FACTOR1).toLong()
            lastEstimateHarvestChange = tick
            estimateChanged = true
        }
        if (currentTick == lastSowingTick + 2) {
            this.harvestPerTile = (this.harvestPerTile * SOWING_FACTOR2).toLong()
            lastEstimateHarvestChange = tick
            estimateChanged = true
        }
        return estimateChanged
    }

    override fun updateHarvestEstimate(parentTile: Tile, tick: Tick) {
        // sowing delay damage
        this.applySowingDelayDamage(tick)

        // sunlight damage
        val tileSunlight = parentTile.sunlight
        val sunlightDiff = tileSunlight!! - sunLightOptimal
        this.applyExtraSunLightPenalty(sunlightDiff)

        // soil moisture damage
        val tileMoisture = parentTile.moisture
        val irrigatingDelayed = this.applyMoistureDamage(tileMoisture!!)

        // weeding delay damage
        val weedingDelayed = this.applyWeedingDelayDamage(tick)

        // harvest delay damage
        val harvestDelayed = this.applyHarvestDelayDamage(tick)

        // incidents applied
        this.applyAnimalAttackDamage(tick)
        this.applyPollinationBonus(tick)

        // Logging
        val actionDelayed = mutableSetOf<String>()
        if (weedingDelayed) actionDelayed.add("WEEDING")
        if (irrigatingDelayed) actionDelayed.add("IRRIGATING")
        if (harvestDelayed) actionDelayed.add("HARVESTING")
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
            when (plantType) {
                PlantType.WHEAT -> {
                    val wheat = Wheat()
                    val currentTick = tick.currentYearTick
                    if (currentTick >= wheat.sowingWeeks.min() && currentTick <= wheat.sowingWeeks.max() + 2) {
                        return true
                    }
                    return false
                }
                PlantType.POTATO -> {
                    val potato = Potato()
                    val currentTick = tick.currentYearTick
                    if (currentTick >= potato.sowingWeeks.min() && currentTick <= potato.sowingWeeks.max() + 2) {
                        return true
                    }
                    return false
                }
                PlantType.OAT -> {
                    val oat = Oat()
                    val currentTick = tick.currentYearTick
                    if (currentTick >= oat.sowingWeeks.min() && currentTick <= oat.sowingWeeks.max() + 2) {
                        return true
                    }
                    return false
                }
                PlantType.PUMPKIN -> {
                    val pumpkin = Pumpkin()
                    val currentTick = tick.currentYearTick
                    if (currentTick >= pumpkin.sowingWeeks.min() && currentTick <= pumpkin.sowingWeeks.max() + 2) return true
                    return false
                }
                else -> {
                    return false
                }
            }
        }
    }
}
