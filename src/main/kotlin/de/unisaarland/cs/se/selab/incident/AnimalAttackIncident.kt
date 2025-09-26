package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BFS

/**a*/
class AnimalAttackIncident(
    private val p: BasicIncidentProperties
) : Incident(p.id, p.tick, p.duration) {
    /**a*/
    companion object {
        const val NAME = "ANIMAL_ATTACK"
    }

    /**a*/
    override fun tick(e: Environment) {
        if (e.tick.simulationTick == p.tick) {
            // first we extract all the tiles within the radius and the respective tick from the environment
            val tiles = BFS.incidentTilesInRadius(
                e,
                requireNotNull(p.location),
                requireNotNull(p.radius)
            ).filter { it.plant != null }
            val tick = e.tick

            /** we keep a list of affectedTiles to store their IDs for logging and loop over every Tile to update the
             * animalAttack tick
             */
            val affectedTiles = mutableListOf<Int>()
            for (tile in tiles) {
                tile.plant?.lastAnimalAttack = tick
                affectedTiles.add(tile.id)
            }
            // Logging the incident
            Logger.getInstance().logIncidentTriggered(p.id, NAME, affectedTiles)

            // removing the incident from the environment
            e.removeIncident(this)
        }
    }
}
