package de.unisaarland.cs.se.selab.tile

abstract class FieldPlant(private val plantType: PlantType) : Plant(plantType) {
    protected var sowingWeeks: List<Int> = ArrayList();
    protected var weedingWeeks: List<Int> = ArrayList();

    protected fun applyWeedingDelayDamage(tick: Tick) {} //TODO
    protected fun applySowingDelayDamage(tick: Tick) {} //TODO
    override fun updateHarvestEstimate(parentTile: Tile, tick: Tick) {} //TODO
    override fun applyAnimalAttackDamage(tick: Tick) {} //TODO
    abstract fun sowingApplied(tick: Tick)
    abstract fun weedingApplied(tick: Tick)
}