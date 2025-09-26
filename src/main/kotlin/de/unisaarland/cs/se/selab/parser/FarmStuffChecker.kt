package de.unisaarland.cs.se.selab.parser

import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType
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
        val planIdsSeen = mutableSetOf<Int>()
        for (farm in environment.farms) {
            if (farmIdsSeen.contains(farm.id) ||
                !checkOwnsLand(farm.ownedTiles) ||
                !checkOwnsFarmstead(farm.ownedTiles)
            ) {
                return false
            }
            farmIdsSeen.add(farm.id)
            for (machine in farm.ownedMachines) {
                if (machineIdsSeen.contains(machine.id)) {
                    return false
                }
                machineIdsSeen.add(machine.id)
            }
            for (plan in farm.consideredSowingPlans) {
                if (planIdsSeen.contains(plan.id)) {
                    return false
                }
                planIdsSeen.add(plan.id)
                if (plan.fieldTiles.none { it in farm.ownedTiles }) {
                    return false
                }
            }
        }
        return checkOverlapOfTiles(environment)
    }

    private fun checkOwnsFarmstead(tiles: MutableList<Tile>): Boolean {
        return tiles.any { it is BasicTile && it.type == BasicTileType.FARMSTEAD && it.hasShed }
    }

    private fun checkOwnsLand(tiles: MutableList<Tile>): Boolean {
        return tiles.any { it is PlantationTile || it is FieldTile }
    }

    private fun checkOverlapOfTiles(e: Environment): Boolean {
        // for each e.farms.ownedTiles check if any tile is in another e.farms.ownedTiles
        for (i in e.farms.indices) {
            for (j in i + 1 until e.farms.size) {
                if (e.farms[i].ownedTiles.any { it in e.farms[j].ownedTiles }) {
                    return false
                }
            }
        }
        return true
    }
}
