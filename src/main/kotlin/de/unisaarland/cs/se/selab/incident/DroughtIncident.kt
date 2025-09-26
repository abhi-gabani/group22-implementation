package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.LAST_TICK
import de.unisaarland.cs.se.selab.tile.BFS
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile

const val DELAY = 4

/**
 * drough incident
 */
class DroughtIncident(
    val p: BasicIncidentProperties,
    val location: Tile? = p.location,
    val radius: Int? = p.radius
) : Incident(p.id, p.tick, p.duration) {

    /**
     * static NAME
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
                    it.markDead()
                }
                affectedTileIds.add(it.id)
            } else if (it is FieldTile) {
                if (it.plant != null) {
                    requireNotNull(it.plant).lastDrought = e.tick
                }
                val t = e.tick
                val yearTick = ((t.currentYearTick + DELAY) % LAST_TICK) + 1
                it.fallowUntilTick = Tick(t.simulationTick + DELAY, t.currentTick + DELAY, yearTick)
                affectedTileIds.add(it.id)
            }
        }
        return affectedTileIds
    }

    /**
     * tick
     */
    override fun tick(e: Environment) {
        if (e.tick.simulationTick == p.tick) {
            val affectedTileIds = execute(e)
            Logger.getInstance().logIncidentTriggered(id, NAME, affectedTileIds)
            e.removeIncident(this)
        }
    }
}
