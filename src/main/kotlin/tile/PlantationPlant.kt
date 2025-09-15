package net.iczelia.tile

abstract class PlantationPlant (private val plantType: PlantType) : Plant(plantType) {
    protected var cuttingWeeks: List<Int> = ArrayList();
    protected var mowingWeeks: List<Int> = ArrayList();

    protected fun applyCuttingDelayDamage(tick: Tick) {} //TODO
    protected fun applyMowingDelayDamage(tick: Tick) {} //TODO
    override fun applyAnimalAttackDamage(tick: Tick) {} //TODO
    override fun updateHarvestEstimate(parentTile: Tile, tick: Tick) {} //TODO
    override fun harvestApplied(tick: Tick) {} //TODO
    fun cuttingApplied(tick: Tick) {} //TODO
    fun mowingApplied(tick: Tick) {} //TODO
}