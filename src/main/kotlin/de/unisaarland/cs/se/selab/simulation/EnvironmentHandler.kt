package de.unisaarland.cs.se.selab.simulation

import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.incident.Incident
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile

abstract class EnvironmentHandler {
    abstract val tiles: MutableMap<Coordinate, Tile>
    abstract val farms: MutableList<Farm>
    abstract val clouds: MutableList<Cloud>
    abstract val incidents: MutableList<Incident>
    fun addTile(tile: Tile) {
        val c: Coordinate = tile.coordinate
        tiles[c] = tile
    }

    fun addFarm(farm: Farm) {
        farms.add(farm)
    }

    fun addCloud(cloud: Cloud) {
        clouds.add(cloud)
    }

    fun addIncident(inc: Incident) {
        incidents.add(inc)
    }

    fun removeIncident(inc: Incident) {
        assert(incidents.contains(inc), ({ "incident doesn't exist" }))
        incidents.remove(inc)
    }

    fun removeCloud(cloud: Cloud) {
        assert(clouds.contains(cloud), ({ "cloud doesn't exist" }))
    }
}