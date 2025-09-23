package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BFS
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tile

/**a*/
class BeeHappyIncident(
    p: BasicIncidentProperties,
    val effect: Float,
    val location: Tile? = p.location,
    val radius: Int? = p.radius
) : Incident(p.id, p.tick, p.duration) {
    /**a*/
    companion object {
        const val NAME = "BEE_HAPPY"
    }

    /**a*/
    override fun tick(e: Environment) {
        /*
        Bee5
        happy is an incident that impacts a tile and a specified radius around the tile (for which6
        it has a location and radius property). It lasts for a single tick in which the bees from7
        all MEADOW tiles within the affected tiles swarm the FIELD and PLANTATION tiles within 28
        tile distance from those MEADOW tiles and excessively pollinate the plants. In case the plants9
        on such a tile require pollination by insects and the plants are blooming, this leads to an10
        increase in harvest specified in percent by the effect property. There must be at least one11
        MEADOW tile in the affected tiles. The effects occur only once per incident and per FIELD12
        and PLANTATION tile, no matter how many affected MEADOW tiles are within 2 tile distance.13
        There can be multiple incidents of this type, both within a tick and within the blooming14
        phase of a plant
         */

        // Get all meadows within location and radius
        val meadows = BFS.tilesInRadius(requireNotNull(location), requireNotNull(radius))
            .filter { it is BasicTile && it.type == BasicTileType.MEADOW }
        // Get all fields and plantations within 2 tile distance of those meadows
        val affectedTiles = mutableSetOf<Tile>()
        meadows.forEach { meadow ->
            val nearbyTiles = BFS.tilesInRadius(meadow, 2)
                .filter { it is FieldTile || it is PlantationTile }
            affectedTiles.addAll(nearbyTiles)
        }
        // Apply effect to those tiles
        affectedTiles.forEach { tile ->
            if (tile is FieldTile) {
                if (tile.plant != null) {
                    val plant = requireNotNull(tile.plant)
                    plant.lastPollination = e.tick
                    plant.harvestPerTile = (plant.harvestPerTile * (1 + effect)).toLong()
                }
            } else if (tile is PlantationTile) {
                if (tile.plant != null) {
                    val plant = requireNotNull(tile.plant)
                    plant.lastPollination = e.tick
                    plant.harvestPerTile = (plant.harvestPerTile * (1 + effect)).toLong()
                }
            }
        }

        // Check out
        Logger.getInstance().logIncidentTriggered(id, DroughtIncident.Companion.NAME, affectedTiles.map { it.id })
        e.removeIncident(this)
    }
}
