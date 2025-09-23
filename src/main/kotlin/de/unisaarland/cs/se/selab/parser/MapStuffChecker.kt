package de.unisaarland.cs.se.selab.parser

import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.TileShape

/**a*/
object MapStuffChecker {
    private fun checkVillageForest(environment: Environment): Boolean {
        // No village neighbours a forest
        val villages = environment.getAllTiles().filter { it is BasicTile }.filter {
            (it as BasicTile).type == BasicTileType.VILLAGE
        }
        villages.forEach { village ->
            village.neighbours.values.forEach { neighbor ->
                if (neighbor is BasicTile && neighbor.type == BasicTileType.FOREST) {
                    return false
                }
            }
        }
        return true
    }

    private fun validateFarmstead(tile: BasicTile): Boolean {
        if (tile.basicProperties.shape != TileShape.SQUARE) {
            return false
        }
        tile.neighbours.values.forEach { neighbor ->
            if (neighbor is BasicTile) {
                if (neighbor.type == BasicTileType.FARMSTEAD || neighbor.type == BasicTileType.MEADOW) {
                    return false
                }
            }
        }
        return true
    }

    private fun checkFarmsteads(environment: Environment): Boolean {
        // Tile must be square and adjoin anything but farmstead and meadow
        val farmsteads = environment.getAllTiles().filter { it is BasicTile }.filter {
            (it as BasicTile).type == BasicTileType.FARMSTEAD
        }
        farmsteads.forEach { farmstead ->
            if (!validateFarmstead(farmstead as BasicTile)) {
                return false
            }
        }
        // ensure that each farmstead is owned by only one farm
        val alreadyOwnedFarmsteads = mutableSetOf<Int>()
        environment.farms.forEach { farm ->
            val ownedFarmsteads = farm.ownedTiles.filter { it is BasicTile && it.type == BasicTileType.FARMSTEAD }
            ownedFarmsteads.forEach { farmstead ->
                if (alreadyOwnedFarmsteads.contains(farmstead.basicProperties.id)) {
                    return false
                } else {
                    alreadyOwnedFarmsteads.add(farmstead.basicProperties.id)
                }
            }
        }
        return true
    }

    private fun checkFields(environment: Environment): Boolean {
        // always octagonal
        val fields = environment.getAllTiles().filter { it is FieldTile }
        fields.forEach { field ->
            if (field.basicProperties.shape != TileShape.OCTAGON) {
                return false
            }
        }
        // and owned by exactly one farm
        val alreadyOwnedFields = mutableSetOf<Int>()
        environment.farms.forEach { farm ->
            val ownedFields = farm.ownedTiles.filter { it is FieldTile }
            ownedFields.forEach { field ->
                if (alreadyOwnedFields.contains(field.basicProperties.id)) {
                    return false
                } else {
                    alreadyOwnedFields.add(field.basicProperties.id)
                }
            }
        }
        return true
    }

    private fun checkMeadow(meadow: BasicTile): Boolean {
        if (meadow.basicProperties.shape != TileShape.SQUARE) {
            return false
        }
        meadow.neighbours.values.forEach { neighbor ->
            if (neighbor is BasicTile) {
                if (neighbor.type == BasicTileType.FARMSTEAD || neighbor.type == BasicTileType.MEADOW) {
                    return false
                }
            }
        }
        return true
    }

    private fun checkMeadows(environment: Environment): Boolean {
        // always square and Adjoining tiles can be any but FARMSTEAD
        // or MEADOW tiles.
        val meadows = environment.getAllTiles().filter { it is BasicTile }.filter {
            (it as BasicTile).type == BasicTileType.MEADOW
        }
        meadows.forEach { meadow ->
            if (!checkMeadow(meadow as BasicTile)) {
                return false
            }
        }
        return true
    }

    private fun checkPlantations(environment: Environment): Boolean {
        // always octagonal
        val plantations = environment.getAllTiles().filter { it is BasicTile }.filter {
            it is PlantationTile
        }
        plantations.forEach { plantation ->
            if (plantation.basicProperties.shape != TileShape.OCTAGON) {
                return false
            }
        }
        // and owned by exactly one farm
        val alreadyOwnedPlantations = mutableSetOf<Int>()
        environment.farms.forEach { farm ->
            val ownedPlantations = farm.ownedTiles.filter { it is PlantationTile }
            ownedPlantations.forEach { plantation ->
                if (alreadyOwnedPlantations.contains(plantation.basicProperties.id)) {
                    return false
                } else {
                    alreadyOwnedPlantations.add(plantation.basicProperties.id)
                }
            }
        }
        return true
    }

    /**a*/
    fun checkStuff(environment: Environment): Boolean {
        return checkVillageForest(environment) &&
            checkFarmsteads(environment) &&
            checkFields(environment) &&
            checkMeadows(environment) &&
            checkPlantations(environment)
    }
}
