package de.unisaarland.cs.se.selab.simulation

import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.incident.Incident
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile

const val LAST_TICK = 24

/**
 * The environment contains all the tiles, farms, clouds, incidents and the current tick of the simulation
 */
class Environment : EnvironmentHandler() {
    override val tiles: MutableMap<Coordinate, Tile> = HashMap()
    override val farms: MutableList<Farm> = ArrayList()
    override val clouds: MutableList<Cloud> = ArrayList()
    override val incidents: MutableList<Incident> = ArrayList()
    var tick = Tick(0, 0, 0)

    /**
     * return the tile with the given coordinate or null if it doesn't exist
     * @param c: Coordinate
     * @return Tile?
     */
    fun getTileByCoordinate(c: Coordinate): Tile? {
        return tiles.getOrDefault(c, null)
    }

    /**a*/
    fun nextTick() {
        val yearTick = if (tick.currentYearTick == LAST_TICK) 1 else tick.currentYearTick + 1
        tick = Tick(tick.simulationTick + 1, tick.currentTick + 1, yearTick)
    }

    /**
     * return the farm by a given id if exists otherwise null
     * @param: farmId
     * return: Farm?
     */
    fun getFarmById(id: Int): Farm? {
        for (farm in farms) {
            if (farm.id == id) return farm
        }
        return null
    }

    /**
     * return the tile by a given id if exists otherwise null
     * @param: tileId
     * return: Tile?
     */
    fun getTileById(id: Int): Tile? {
        for (tile in tiles.values) {
            if (tile.id == id) return tile
        }
        return null
    }

    /**
     * return a list of tiles
     * @return List<Tile>
     */
    fun getAllTiles(): List<Tile> {
        return tiles.values.toList()
    }

    /**
     * adding a tile to the Environment
     */
    fun addTile(coordinate: Coordinate, tile: Tile) {
        tiles[coordinate] = tile
    }

    /**
     * return the list of all the tiles that a plant can grow
     * @return List<PlantableTiles>
     */
    fun getAllPlantableTiles(): List<Tile> {
        val allTiles = this.getAllTiles()
        val plantableTiles = allTiles.filter { it is PlantationTile || it is FieldTile }
        return plantableTiles
    }
}
