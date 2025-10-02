package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BFS
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantationTile

/**
 * The class defining the Animal Attack Incident,
 */
class AnimalAttackIncident(
    val p: BasicIncidentProperties
) : Incident(p.id, p.tick, p.duration) {
    /**
     * Static properties of the class: the incident logging name.
     */
    companion object {
        const val NAME = "ANIMAL_ATTACK"
    }

    /**
     * Execute the tick action on the specified tile.
     */
    override fun tick(e: Environment) {
        if (e.tick.simulationTick == p.tick) {
            // first we extract all the forest tiles within the radius
            val forestTilesInRadius = BFS.incidentTilesInRadius(
                e,
                requireNotNull(p.location),
                requireNotNull(p.radius)
            ).filter { it is BasicTile && it.type == BasicTileType.FOREST }

            val affectedTiles = mutableSetOf<Int>()

            val tick = e.tick

            /** we keep a list of affectedTiles to store their IDs for logging and loop over every Tile to update the
             * animalAttack tick
             */
            for (tile in forestTilesInRadius) {
                for (tileWithPlant in tile.getNeighboursAsList().filter { it is PlantationTile || it is FieldTile }) {
                    affectedTiles.add(tileWithPlant.id)
                }
            }

            for (tile in affectedTiles) {
                e.getTileById(tile)?.plant?.lastAnimalAttack = tick
                if (e.getTileById(tile)?.plant != null) {
                    e.getTileById(tile)?.plant?.animalAttackCounter++
                }
            }

            val logAffectedTiles = affectedTiles.toList()

            // Logging the incident
            Logger.getInstance().logIncidentTriggered(p.id, NAME, logAffectedTiles)

            // removing the incident from the environment
            e.incidents.remove(this)
        }
    }
}
