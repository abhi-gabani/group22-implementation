package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BFS
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType

/**
 * Implements the "Cloud Formation" incident.
 */
class CloudFormationIncident(
    val p: BasicIncidentProperties,
    val amount: Int
) : Incident(p.id, p.tick, p.duration) {

    /**
     * Static properties of the class: the incident logging name.
     */
    companion object {
        const val NAME = "CLOUD_CREATION"
    }

    /**
     * Execute the tick action on the specified tile.
     */
    override fun tick(e: Environment) {
        if (e.tick.simulationTick == p.tick) {
            // first we get all the tiles which are affected
            val affectedTiles = BFS.incidentTilesInRadius(e, requireNotNull(p.location), requireNotNull(p.radius))
            val affectedTilesWithoutVillage = affectedTiles.filter {
                if (it is BasicTile) it.type != BasicTileType.VILLAGE else true
            }.sortedBy { it.id }

            // we store the id for logging
            val affectedTilesID = affectedTilesWithoutVillage.map { it.id }

            // logging the incident
            Logger.getInstance().logIncidentTriggered(p.id, NAME, affectedTilesID)

            // Creating clouds on all the affected Tiles
            for (tile in affectedTilesWithoutVillage) {
                val cloud = Cloud(tile, p.duration, amount, null, 0)
                e.addCloud(cloud)
                cloud.tryMerge(e)
            }
            // removing the incident from the Environment
            e.removeIncident(this)
        }
    }
}
