package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileProperties
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Tile
import kotlin.collections.remove

/**
 * city expansion
 */
class CityExpansionIncident(
    val p: BasicIncidentProperties
) : Incident(p.id, p.tick, p.duration) {
    /**
     * static NAME
     */
    companion object {
        const val NAME = "CITY_EXPANSION"
    }

    private fun fixUpIncidents1(e: Environment, tile: Tile, basicTile: Tile) {
        e.incidents.forEach {
            if (it is AnimalAttackIncident) {
                if (it.p.location == tile) {
                    it.p.location = basicTile
                }
            }
        }
    }

    private fun fixUpIncidents2(e: Environment, tile: Tile, basicTile: Tile) {
        e.incidents.forEach {
            if (it is BeeHappyIncident) {
                if (it.location == tile) {
                    it.location = basicTile
                }
            }
        }
    }

    private fun fixUpIncidents3(e: Environment, tile: Tile, basicTile: Tile) {
        e.incidents.forEach {
            if (it is DroughtIncident) {
                if (it.p.location == tile) {
                    it.p.location = basicTile
                }
            }
        }
    }

    private fun fixUpIncidents4(e: Environment, tile: Tile, basicTile: Tile) {
        e.incidents.forEach {
            if (it is CityExpansionIncident) {
                if (it.p.location == tile) {
                    it.p.location = basicTile
                }
            }
        }
    }

    private fun fixUpEnvironment(e: Environment, tile: Tile, basicTile: Tile) {
        e.clouds.forEach {
            if (it.location == tile) {
                Logger.getInstance().logCloudStuckDissipated(it.id, tile.id)
                it.dissipate(e)
            }
        }

        fixUpIncidents1(e, tile, basicTile)
        fixUpIncidents2(e, tile, basicTile)
        fixUpIncidents3(e, tile, basicTile)
        fixUpIncidents4(e, tile, basicTile)

        e.farms.forEach { farm ->
            farm.ownedTiles.remove(tile)
            farm.consideredSowingPlans.forEach { plan -> plan.fieldTiles.remove(tile) }
        }
    }

    /**
     * simulate the incident for 1 tick
     */
    override fun tick(e: Environment) {
        if (e.tick.simulationTick == p.tick) {
            // get the current tile at the location
            val tile = requireNotNull(p.location)

            // create new Village Tile with the same properties
            val tileProperties = BasicTileProperties(tile.id, tile.coordinate, tile.basicProperties.shape)
            val basicTile = BasicTile(tileProperties, BasicTileType.VILLAGE, false, tile.airflow)

            // getting the neighbours of the existing Tile
            val neighbours = tile.getNeighboursHashMap()

            // for each neighbours set instances of tile to basicTile:
            for (dir in neighbours.keys) {
                val neighbor = neighbours[dir]
                if (neighbor == tile) {
                    neighbours[dir] = basicTile
                }
            }

            // setting the neighbours for the new Tile
            basicTile.setNeighbours(neighbours)

            // add the Tile to the Environment
            e.tiles.remove(tile.coordinate)
            e.addTile(basicTile)

            // Logging the incident
            val affectedTiles = mutableListOf(tile.id)
            Logger.getInstance().logIncidentTriggered(p.id, NAME, affectedTiles)

            // Dissipate cloud if present on the now village tile.
            fixUpEnvironment(e, tile, basicTile)

            // removing the incident from the Environment
            e.removeIncident(this)
        }
    }
}
