package de.unisaarland.cs.se.selab.parser

import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tile

/**a*/
object FarmStuffChecker {
    /**a*/
    fun checkStuff(environment: Environment): Boolean {
        // ensure every farm and machine has an unique id
        val farmIdsSeen = mutableSetOf<Int>()
        val machineIdsSeen = mutableSetOf<Int>()
        for (farm in environment.farms) {
            if (farmIdsSeen.contains(farm.id) || !checkFarmHasOneFarmsteadOrPlantation(farm.ownedTiles)) {
                return false
            }
            farmIdsSeen.add(farm.id)
            for (machine in farm.ownedMachines) {
                if (machineIdsSeen.contains(machine.id)) {
                    return false
                }
                machineIdsSeen.add(machine.id)
            }
        }
        return true
    }

    private fun checkFarmHasOneFarmsteadOrPlantation(tiles: MutableList<Tile>): Boolean {
        return tiles.any { it is PlantationTile || it is FieldTile }
    }
}
