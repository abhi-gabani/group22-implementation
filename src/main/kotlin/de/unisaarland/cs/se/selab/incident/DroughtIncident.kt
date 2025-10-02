package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BFS
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tile

const val DELAY = 4

/**
 * Implements the "Drought" incident.
 */
class DroughtIncident(
    val p: BasicIncidentProperties,
    val location: Tile? = p.location,
    val radius: Int? = p.radius
) : Incident(p.id, p.tick, p.duration) {

    /**
     * Static properties of the class: the incident logging name.
     */
    companion object {
        const val NAME = "DROUGHT"
    }

    private fun execute(e: Environment): List<Int> {
        val affectedTileIds = mutableListOf<Int>()
        BFS.incidentTilesInRadius(e, requireNotNull(location), requireNotNull(radius)).forEach {
            if (it is PlantationTile) {
                if (requireNotNull(it.moisture) > 0) {
                    requireNotNull(it.plant).lastDrought = e.tick
                    // it.markDead()
                }
                affectedTileIds.add(it.id)
            } else if (it is FieldTile) {
                if (it.plant != null) {
                    requireNotNull(it.plant).lastDrought = e.tick
                } else {
                    it.moisture = 0
                }
                val t = e.tick
                it.settingFallowUntilTick(t)

                affectedTileIds.add(it.id)
            }
        }
        return affectedTileIds
    }

    /**
     * Execute the tick action on the specified tile.
     */
    override fun tick(e: Environment) {
        if (e.tick.simulationTick == p.tick) {
            val affectedTileIds = execute(e)
            Logger.getInstance().logIncidentTriggered(id, NAME, affectedTileIds.sorted())
            e.removeIncident(this)
        }
    }
}
