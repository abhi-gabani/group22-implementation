package de.unisaarland.cs.se.selab.simulation

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.Tile

abstract class FarmHandler {
    abstract val ownedTiles: MutableList<Tile>
    abstract val ownedMachines: MutableList<Machine>
    abstract val consideredSowingPlans: MutableList<SowingPlan>
    abstract val recordedHarvest: MutableMap<PlantType, Int>

    fun getOwnedTiles(): MutableList<Tile> {
        return ownedTiles
    }

    fun registerOwnedTile(tile: Tile) {
        ownedTiles.add(tile)
    }

    fun registerOwnedMachine(machine: Machine) {
        ownedMachines.add(machine)
    }

    fun getTotalRecordedHarvest(plant: PlantType): Int {
        return recordedHarvest[plant] ?: 0
    }

    fun addSowingPlan(sowingPlan: SowingPlan) {
        consideredSowingPlans.add(sowingPlan)
    }

    fun updateRecordedHarvest(plant: PlantType, amount: Int) {
        if (recordedHarvest.contains(plant))
            recordedHarvest[plant] = amount
        else
            recordedHarvest[plant]?.plus(amount)
    }
}
