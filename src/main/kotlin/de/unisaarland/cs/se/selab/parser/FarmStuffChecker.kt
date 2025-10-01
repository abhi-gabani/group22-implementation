package de.unisaarland.cs.se.selab.parser

import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tile

/**
 * Auxiliary validation components for the farm parser.
 */
object FarmStuffChecker {
    /**
     * Performs extended valudation. It ensures that IDs of farms, sowing plans and machines are unique.
     * It also ensures that each farm owns land (in general) and has a farmstead with a shed.
     * We further ensure that at least one field tile in the sowing plan is owned by the farm that owns it.
     * Finally, we check the overlap of tiles between farms in the environment.
     * */
    fun performExtendedValidation(environment: Environment): Boolean {
        if (!checkUnique(environment)) return false
        for (farm in environment.farms) {
            if (!checkOwnsLand(farm.ownedTiles) ||
                !checkOwnsFarmstead(farm.ownedTiles)
            ) {
                return false
            }
            for (plan in farm.consideredSowingPlans) {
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
        for (i in e.farms.indices) {
            for (j in i + 1 until e.farms.size) {
                if (e.farms[i].ownedTiles.any { it in e.farms[j].ownedTiles }) {
                    return false
                }
            }
        }
        return true
    }

    private fun checkUnique(e: Environment): Boolean {
        val farmIdsSeen = mutableSetOf<Int>()
        for (farm in e.farms) {
            if (farmIdsSeen.contains(farm.id)) {
                return false
            }
            farmIdsSeen.add(farm.id)
            val machineIdsSeen = mutableSetOf<Int>()
            val planIdsSeen = mutableSetOf<Int>()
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
            }
        }
        return true
    }
}
