package net.iczelia.simulation

import net.iczelia.actions.ActionType
import net.iczelia.entity.Machine
import net.iczelia.tile.PlantType
import net.iczelia.tile.Tick
import net.iczelia.tile.Tile

class Farm (
    val id : Int,
    private val name : String,
    ) {
    private val ownedTiles: MutableList<Tile> = mutableListOf()
    private val ownedMachines: MutableList<Machine> = mutableListOf()
    private val consideredSowingPlans: MutableList<SowingPlan> = mutableListOf()
    private val recordedHarvest: MutableMap<PlantType, Int> = mutableMapOf()

    private fun moveMachines(e : Environment) : Unit {
        return
    }

    fun tick(e : Environment) : Unit {
        return
    }

    fun getOwnedTiles() : List<Tile> {
        return ownedTiles
    }

    fun registerOwnedTiles(tile: Tile) : Unit {
        return
    }

    fun registerOwnedMachine(machine : Machine) {
        return
    }

    fun getTotalRecordedHarvest(plant : PlantType) : Int {
        return recordedHarvest[plant] ?: 0
    }

    fun addSowingPlan(sowingPlan: SowingPlan) : Unit {
        return
    }

    fun updateRecordedHarvest(plant: PlantType, amount : Int) : Unit {
        return
    }

    private fun getSowingPlans(tick : Tick) : MutableList<SowingPlan>  {
        return consideredSowingPlans
    }

    private fun sowableTiles(plan : SowingPlan) : MutableList<Tile> {
        TODO()
    }

    private fun chooseMachine(action : ActionType,
                              availableMachines : MutableList<Machine>,
                              plant: PlantType) : Machine? {
        TODO()
    }

    private fun getHarvestablePlantationTiles(tick : Tick) : MutableList<Tile> {
        TODO()
    }

    private fun getHarvestableFieldTiles(tick : Tick) : MutableList<Tile> {
        TODO()
    }

    private fun getCuttablePlantationTiles(tick : Tick) : MutableList<Tile> {
        TODO()
    }

    private fun getIrrigationPlantationTiles(tick : Tick) : MutableList<Tile> {
        TODO()
    }

    private fun getIrrigationFieldTiles(tick : Tick) : MutableList<Tile> {
        TODO()
    }

    private fun getWeedingFieldTiles(tick : Tick) : MutableList<Tile> {
        TODO()
    }

    private fun getMowingPlantationTiles(tick : Tick) : MutableList<Tile> {
        TODO()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Farm) return false
        return id == other.id
    }
}