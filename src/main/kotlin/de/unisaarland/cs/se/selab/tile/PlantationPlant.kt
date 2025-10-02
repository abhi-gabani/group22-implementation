package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.logger.Logger

const val PLANTATION_PLANTS_MOWING_DELAY_DAMAGE = 0.9
const val ANIMAL_ATTACK_DAMAGE_COEF = 0.9

/**
 * Abstract base class for plantation-type plants (grape, apple,
 * almond, and cherry)
 *
 * Adds logic for cutting and mowing actions for plantation-type
 * plants and how they affect harvest.
 *
 * Has a specific updateHarvestEstimate function for the
 * action needed to be done for the plantation plants.
 */
abstract class PlantationPlant(plantType: PlantType) : Plant(plantType) {
    abstract var cuttingWeeks: List<Int>
    abstract var mowingWeeks: List<Int>

    /**
     * applies the damage of missing the cutting
     * in case of no delay no damage is applied
     *
     * @param tick
     * @return void
     */
    fun applyCuttingDelayDamage(tick: Tick): Boolean {
        val lastCut: Int? = this.lastActionTick[ActionType.CUTTING]
        val firstCuttingTick = cuttingWeeks.min()
        val lastCuttingTick = cuttingWeeks.max()
        var estimateChanged = false
        // if we haven't performed cutting, or it was for the last iteration
        if (lastCut == null || lastCut < firstCuttingTick) {
            val currentTick = tick.currentTick
            // if currentTick == lastCuttingTick then we missed the cutting
            if (currentTick == lastCuttingTick) {
                this.harvestPerTile /= 2 // apply 50% damage
                estimateChanged = true
            }
        }
        return estimateChanged
    }

    /**
     * applies the damage of missing the cutting
     * (in case of no delay no damage is applied)
     *
     * @param tick
     * @return void
     */
    open fun applyMowingDelayDamage(tick: Tick): Boolean {
        val currentTick = tick.currentTick
        var estimateChanged = false
        // if the current tick is in the mowing tick
        if (mowingWeeks.contains(currentTick)) {
            val lastMow = this.lastActionTick[ActionType.MOWING]
            // if we didn't do cutting this tick even though we had to
            val condition = (lastMow == null || currentTick != lastMow) &&
                lastAnimalAttack.currentTick != currentTick &&
                lastAnimalAttack.currentTick + 1 != currentTick
            if (condition) {
                this.harvestPerTile = (this.harvestPerTile * PLANTATION_PLANTS_MOWING_DELAY_DAMAGE).toLong() // apply 10% damage
                estimateChanged = true
            }
        }
        return estimateChanged
    }

    /**
     * @param tick
     * @return void
     *
     * apply 10% damage for animal attack (except grape which we override in Grape class)
     * in case of no attack no damage is applied
     */
    override fun applyAnimalAttackDamage(tick: Tick) {
        repeat(animalAttackCounter) {
            val currentTick = tick.currentTick
            val bearAttackTime = this.lastAnimalAttack.currentTick
            if (currentTick == bearAttackTime) {
                this.harvestPerTile = (this.harvestPerTile * ANIMAL_ATTACK_DAMAGE_COEF).toLong()
            }
        }
        animalAttackCounter = 0
    }

    /**
     * @param parentTile    to get the moisture and sunlight of the tile
     * @return void         applies all the damages
     */
    override fun updateHarvestEstimate(parentTile: Tile, tick: Tick) {
        var irrigatingDelayed = false
        var cuttingDelayed = false
        var mowingDelayed = false
        var harvestDelayed = false

        if (harvestPerTile > 0 && lastDrought.currentTick != tick.currentTick) {
            // apply extra sunlight
            val tileSunlight = parentTile.sunlight
            val sunlightDiff = requireNotNull(tileSunlight) - sunLightOptimal // since the tile is a plantation !! is ok
            this.applyExtraSunLightPenalty(sunlightDiff)

            // apply moisture damage
            val tileMoisture = parentTile.moisture
            irrigatingDelayed = this.applyMoistureDamage(requireNotNull(tileMoisture))

            // delayed actions damages if the harvest is not 0 already
            // if (harvestPerTile != 0.toLong()) {
            cuttingDelayed = applyCuttingDelayDamage(tick)
            mowingDelayed = applyMowingDelayDamage(tick)
            harvestDelayed = applyHarvestDelayDamage(tick)
        }

        // incidents
        this.applyAnimalAttackDamage(tick)
        this.applyPollinationBonus(tick)
        this.applyDroughtDamage(parentTile, tick)

        // recording the harvest estimate for the current tick
        lastTickHarvestEstimate[tick.simulationTick] = harvestPerTile

        // Logging delayed actions
        val actionDelayed = mutableSetOf<String>()
        if (cuttingDelayed) actionDelayed.add("CUTTING")
        if (mowingDelayed) actionDelayed.add("MOWING")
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
        val condition = (
            !lastHarvestEstimateChanged && (
                lastActionTick[ActionType.HARVESTING] == null ||
                    lastActionTick[ActionType.HARVESTING] != tick.currentTick
                )
            ) || tick.currentYearTick == Month.NOVEMBER.firstTick
        if (condition) {
            Logger.getInstance().logHarvestEstimateChanged(
                parentTile.id,
                plantType.toString(),
                harvestPerTile
            )
        }
    }

    /**
     * sets the lastActionTick(harvesting) to the current tick and the estimated harvest to 0
     *
     * @param tick
     * @return void
     */
    override fun harvestApplied(tick: Tick) {
        this.lastActionTick.set(ActionType.HARVESTING, tick.currentTick)
        harvestPerTile = 0
    }

    /**
     * sets the lastActionTick(cutting) to the current tick
     *
     * @param tick
     * @return void
     */
    fun cuttingApplied(tick: Tick) {
        // assert(cuttingWeeks.contains(tick.currentTick), { "Cutting can't be applied" })
        this.lastActionTick[ActionType.CUTTING] = tick.currentTick
    }

    /**
     * sets the lastActionTick(mowing) to the current tick
     *
     * @param tick
     * @return void
     */
    fun mowingApplied(tick: Tick) {
        // assert(mowingWeeks.contains(tick.currentTick), { "Mowing can't be applied" })
        this.lastActionTick[ActionType.MOWING] = tick.currentTick
    }

    /**
     * handling drought inside the plantation plant
     *
     * @param parentTile, tick
     * @return void
     */
    override fun applyDroughtDamage(parentTile: Tile, tick: Tick) {
        if (lastDrought != tick) return
        parentTile.moisture = 0
        this.harvestPerTile = 0
        val parentPlantationTile = parentTile as? PlantationTile
        parentPlantationTile?.markDead()
        parentTile.plant = null
    }

    /**
     * this method is called in every year tick 21 to reset everything and also set the ticks
     * to the new year
     */
    fun nextYearReset() {
        harvestPerTile = initialHarvest
        cuttingWeeks = cuttingWeeks.map { it + YEAR }
        mowingWeeks = mowingWeeks.map { it + YEAR }
        harvestWeeks = harvestWeeks.map { it + YEAR }
        bloomingWeeks = bloomingWeeks.map { it + YEAR }
    }
}
