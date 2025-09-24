package de.unisaarland.cs.se.selab.parser

import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.Direction
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tile
import de.unisaarland.cs.se.selab.tile.TileShape

/**a*/
object MapStuffChecker {
    private fun checkShape(tile: Tile, shape: TileShape): Boolean {
        // FARMSTEAD: square, FIELD: octagon, FOREST: any, MEADOW: square,
        // ROAD: any, VILLAGE: any, PLANTATION: octagon
        if (tile is FieldTile || tile is PlantationTile) {
            return shape == TileShape.OCTAGON
        }
        if (tile is BasicTile) {
            return when (tile.type) {
                BasicTileType.FARMSTEAD, BasicTileType.MEADOW -> shape == TileShape.SQUARE
                BasicTileType.FOREST, BasicTileType.ROAD, BasicTileType.VILLAGE -> true
            }
        }
        return false
    }

    private fun anyDisallowed(neighbours: HashMap<Direction, Tile>, disallowed: Set<BasicTileType>): Boolean {
        neighbours.values.forEach { neighbor ->
            if (neighbor is BasicTile && disallowed.contains(neighbor.type)) {
                return false
            }
        }
        return true
    }

    private fun checkNeighbours(tile: Tile, neighbours: HashMap<Direction, Tile>): Boolean {
        if (tile is PlantationTile || tile is FieldTile) {
            return true
        }
        return when ((tile as BasicTile).type) {
            BasicTileType.FARMSTEAD, BasicTileType.MEADOW -> {
                anyDisallowed(neighbours, setOf(BasicTileType.FARMSTEAD, BasicTileType.MEADOW))
            }

            BasicTileType.FOREST -> {
                anyDisallowed(neighbours, setOf(BasicTileType.VILLAGE))
            }

            BasicTileType.VILLAGE -> {
                anyDisallowed(neighbours, setOf(BasicTileType.FOREST))
            }

            BasicTileType.ROAD -> {
                true
            }
        }
    }

    /**a*/
    fun checkStuff(environment: Environment): Boolean {
        val ids = mutableSetOf<Int>()
        val coords = mutableSetOf<Coordinate>()
        environment.getAllTiles().forEach {
            if (!checkShape(it, it.basicProperties.shape)) {
                return false
            }
            if (!checkNeighbours(it, it.neighbours)) {
                return false
            }
            if (ids.contains(it.id)) {
                return false
            }
            if (coords.contains(it.coordinate)) {
                return false
            }
            coords.add(it.coordinate)
            ids.add(it.id)
        }
        return true
    }
}
