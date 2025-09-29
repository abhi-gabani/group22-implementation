package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.logger.Logger

const val WEEDING_FACTOR = 0.9
const val SOWING_FACTOR1 = 0.8
const val SOWING_FACTOR2 = 0.64

/**
 * Abstract base class for field-type plants (wheat, potato,
 * pumpkin, and oat)
 *
 * Adds logic for sowing and weeding actions for field-type
 * plants and how they affect harvest.
 *
 * Has a specific updateHarvestEstimate function for the
 * action needed to be done for the field plants.
 */
abstract class FieldPlant(plantType: PlantType) : Plant(plantType) {
    abstract var sowingWeeks: List<Int> // currentYearTick is used here(depends on the time of the year)
    abstract var weedingWeeks: List<Int> // currentTick is used here(depends on the time of sowing)

    protected fun applyWeedingDelayDamage(tick: Tick): Boolean {
        var estimateChanged = false
        val currentTick = tick.currentTick
        if (weedingWeeks.contains(currentTick)) {
            val lastWeedingTick = lastActionTick[ActionType.WEEDING]
            if (lastWeedingTick != currentTick) {
                this.harvestPerTile = (this.harvestPerTile * WEEDING_FACTOR).toLong()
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
            this.initialHarvest = harvestPerTile
            estimateChanged = true
        }
        if (currentTick == lastSowingTick + 2) {
            this.harvestPerTile = ((this.harvestPerTile * SOWING_FACTOR1).toLong() * SOWING_FACTOR1).toLong()
            this.initialHarvest = harvestPerTile
            estimateChanged = true
        }
        return estimateChanged
    }

    override fun updateHarvestEstimate(parentTile: Tile, tick: Tick) {
        // sowing delay damage
        this.applySowingDelayDamage(tick)

        // sunlight damage
        val tileSunlight = parentTile.sunlight
        val sunlightDiff = requireNotNull(tileSunlight) - sunLightOptimal
        this.applyExtraSunLightPenalty(sunlightDiff)

        // soil moisture damage
        val tileMoisture = parentTile.moisture
        val irrigatingDelayed = this.applyMoistureDamage(requireNotNull(tileMoisture))

        // weeding delay damage
        val weedingDelayed = this.applyWeedingDelayDamage(tick)

        // harvest delay damage
        val harvestDelayed = this.applyHarvestDelayDamage(tick)

        // incidents applied
        this.applyAnimalAttackDamage(tick)
        this.applyPollinationBonus(tick)
        this.applyDroughtDamage(parentTile, tick)

        // recording the harvest estimate for the current tick
        lastTickHarvestEstimate[tick.simulationTick] = requireNotNull(parentTile.plant).harvestPerTile

        // Logging
        val actionDelayed = mutableSetOf<String>()
        if (weedingDelayed) actionDelayed.add("WEEDING")
        if (irrigatingDelayed) actionDelayed.add("IRRIGATING")
        if (harvestDelayed) actionDelayed.add("HARVESTING")
        if (actionDelayed.isNotEmpty()) {
            Logger.getInstance().logRequiredActionsNotPerformed(
                parentTile.id,
                actionDelayed
            )
        }

        val lastHarvestEstimateChanged = lastTickHarvestEstimate
            .getOrDefault(tick.simulationTick - 1, initialHarvest) == lastTickHarvestEstimate[tick.simulationTick]
        if (!lastHarvestEstimateChanged &&
            (
                lastActionTick[ActionType.HARVESTING] == null ||
                    lastActionTick[ActionType.HARVESTING] != tick.currentTick
                )
        ) {
            Logger.getInstance().logHarvestEstimateChanged(
                parentTile.id,
                plantType.toString(),
                harvestPerTile
            )
        }

        // checking if the harvest was reduced to 0 last tick,
        // so we can set fallow period and set the plant to null
        if (lastTickHarvestEstimate[tick.simulationTick] == 0.toLong()) {
            val parentFieldTile = parentTile as? FieldTile
            parentFieldTile?.settingFallowUntilTick(tick)
            parentTile.plant = null
        }
    }

    override fun applyAnimalAttackDamage(tick: Tick) {
        repeat(animalAttackCounter) {
            if (tick.currentTick == lastAnimalAttack.currentTick) {
                this.harvestPerTile /= 2
            }
        }
        animalAttackCounter = 0
    }

    /**
     * handling drought inside the field plant
     *
     * @param parentTile, tick
     * @return void
     * */
    override fun applyDroughtDamage(parentTile: Tile, tick: Tick) {
        if (lastDrought != tick) return
        parentTile.moisture = 0
        this.harvestPerTile = 0
    }

    /**
     * sets the lastActionTick(sowing) to the current tick and,
     * depending on the plant, sets weeding weeks,
     * since they are dependent on the sowing time
     *
     * @param tick
     * @return void
     */
    abstract fun sowingApplied(tick: Tick)

    // Harvesting applied is called during the HarvestingAction
    override fun harvestApplied(tick: Tick) {
        this.lastActionTick[ActionType.HARVESTING] = tick.currentTick
    }

    /**
     * sets the lastActionTick(weeding) to the current tick
     *
     * @param tick
     * @return void
     */
    fun weedingApplied(tick: Tick) {
        this.lastActionTick[ActionType.WEEDING] = tick.currentTick
    }

    /**
     * Contains method related to field plants, can be used statically,
     * since does not depend on any specific instance of a FieldPlant class.
     */
    companion object {
        /**
         * Checks if the current tick is within or near the sowing period
         * for a given plant type.
         *
         * This helps determine if a sowing action is allowed or expected
         * at the current time.
         *
         * Needed for chooseMachine.
         *
         * @param plantType The type of plant.
         * @param tick The current simulation tick.
         * @return Boolean that depends on whether
         * it is sowing time for the given plant type.
         */
        fun isSowingTime(plantType: PlantType, tick: Tick): Boolean {
            var isSowingTime = false
            when (plantType) {
                PlantType.WHEAT -> {
                    val wheat = Wheat()
                    val currentTick = tick.currentYearTick
                    if (currentTick >= wheat.sowingWeeks.min() && currentTick <= wheat.sowingWeeks.max() + 2) {
                        isSowingTime = true
                    }
                }
                PlantType.POTATO -> {
                    val potato = Potato()
                    val currentTick = tick.currentYearTick
                    if (currentTick >= potato.sowingWeeks.min() && currentTick <= potato.sowingWeeks.max() + 2) {
                        isSowingTime = true
                    }
                }
                PlantType.OAT -> {
                    val oat = Oat()
                    val currentTick = tick.currentYearTick
                    if (currentTick >= oat.sowingWeeks.min() && currentTick <= oat.sowingWeeks.max() + 2) {
                        isSowingTime = true
                    }
                }
                PlantType.PUMPKIN -> {
                    val pumpkin = Pumpkin()
                    val currentTick = tick.currentYearTick
                    if (currentTick >= pumpkin.sowingWeeks.min() && currentTick <= pumpkin.sowingWeeks.max() + 2) {
                        isSowingTime = true
                    }
                }
                else -> {}
            }
            return isSowingTime
        }
    }
}
