package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileProperties
import de.unisaarland.cs.se.selab.tile.BasicTileType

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

    /**
     * simulate the incident for 1 tick
     */
    override fun tick(e: Environment) {
        if (e.tick.simulationTick == p.tick) {
            // get the current tile at the location
            val tile = requireNotNull(e.getTileById(requireNotNull(p.location).id))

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
            e.addTile(basicTile)

            // Dissipate cloud if present on the now village tile.
            e.clouds.forEach {
                if (it.location == tile) {
                    Logger.getInstance().logCloudStuckDissipated(it.id, tile.id)
                    Logger.getInstance().logCloudDurationDissipated(it.id, tile.id)
                    it.dissipate(e)
                }
            }

            // Logging the incident
            val affectedTiles = mutableListOf(p.location.id)
            Logger.getInstance().logIncidentTriggered(p.id, NAME, affectedTiles)

            // removing the incident from the Environment
            e.removeIncident(this)
        }
    }
}
