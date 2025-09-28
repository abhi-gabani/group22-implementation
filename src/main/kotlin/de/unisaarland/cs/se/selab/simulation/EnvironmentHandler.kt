package de.unisaarland.cs.se.selab.simulation

import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.incident.Incident
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.Tile

/**
 * environment handler mostly for getters and setters
 */
abstract class EnvironmentHandler {
    abstract val tiles: MutableMap<Coordinate, Tile>
    abstract val farms: MutableList<Farm>
    abstract val clouds: MutableList<Cloud>
    abstract val incidents: MutableList<Incident>

    /**
     * add tile
     */
    fun addTile(tile: Tile) {
        val c: Coordinate = tile.coordinate
        tiles[c] = tile
    }

    /**
     * add farm
     */
    fun addFarm(farm: Farm) {
        farms.add(farm)
    }

    /**
     * add cloud
     */
    fun addCloud(cloud: Cloud) {
        clouds.add(cloud)
    }

    /**
     * add incident
     */
    fun addIncident(inc: Incident) {
        incidents.add(inc)
    }

    /**
     * remove incident
     */
    fun removeIncident(inc: Incident) {
        assert(incidents.contains(inc), { "incident doesn't exist" })
        incidents.remove(inc)
    }

    /**
     * remove cloud
     */
    fun removeCloud(cloud: Cloud) {
        // assert(clouds.contains(cloud), { "cloud doesn't exist" })
        clouds.remove(cloud)
    }
}
