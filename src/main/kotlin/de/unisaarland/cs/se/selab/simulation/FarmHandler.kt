package de.unisaarland.cs.se.selab.simulation

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.Tile

/**
 * handling getters and setters mostly
 */
abstract class FarmHandler {
    abstract val ownedTiles: MutableList<Tile>
    abstract val ownedMachines: MutableList<Machine>
    abstract val consideredSowingPlans: MutableList<SowingPlan>
    abstract val recordedHarvest: MutableMap<PlantType, Int>

    /**
     * add tile
     */
    fun registerOwnedTile(tile: Tile) {
        ownedTiles.add(tile)
    }

    /**
     * add machine
     */
    fun registerOwnedMachine(machine: Machine) {
        ownedMachines.add(machine)
    }

    /**
     * remove machine from the ownedMachines
     */
    fun unregisterOwnedMachine(machine: Machine) {
        ownedMachines.remove(machine)
    }

    /**
     * get total harvest based on the plant
     */
    fun getTotalRecordedHarvest(plant: PlantType): Int {
        return recordedHarvest[plant] ?: 0
    }

    /**
     * add sowing plan
     */
    fun addSowingPlan(sowingPlan: SowingPlan) {
        consideredSowingPlans.add(sowingPlan)
    }

    /**
     * update recorded harvest
     */
    fun updateRecordedHarvest(plant: PlantType, amount: Int) {
        if (!recordedHarvest.contains(plant)) {
            recordedHarvest[plant] = amount
        } else {
            recordedHarvest[plant]?.plus(amount)
        }
    }
}
