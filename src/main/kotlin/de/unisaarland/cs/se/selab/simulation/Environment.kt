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
class Environment {
    val tiles: MutableMap<Coordinate, Tile> = HashMap()
    val farms: MutableList<Farm> = ArrayList()
    val clouds: MutableList<Cloud> = ArrayList()
    val incidents: MutableList<Incident> = ArrayList()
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


    /**a*/
    fun addTile(tile: Tile) {
        val c: Coordinate = tile.coordinate
        tiles[c] = tile
    }

    /**a*/
    fun addFarm(farm: Farm) {
        farms.add(farm)
    }

    /**a*/
    fun addCloud(cloud: Cloud) {
        clouds.add(cloud)
    }

    /**a*/
    fun addIncident(inc: Incident) {
        incidents.add(inc)
    }

    /**a*/
    fun removeIncident(inc: Incident) {
        assert(incidents.contains(inc), ({ "incident doesn't exist" }))
        incidents.remove(inc)
    }

    /**a*/
    fun removeCloud(cloud: Cloud) {
        assert(clouds.contains(cloud), ({ "cloud doesn't exist" }))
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
     * return the list of all the tiles that a plant can grow
     * @return List<PlantableTiles>
     */
    fun getAllPlantableTiles(): List<Tile> {
        val allTiles = this.getAllTiles()
        val plantableTiles = allTiles.filter { it is PlantationTile || it is FieldTile }
        return plantableTiles
    }
}
