package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BFS
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tile

/**
 * Implements the "Bee Happy" incident.
 */
class BeeHappyIncident(
    val p: BasicIncidentProperties,
    val effect: Float,
    var location: Tile? = p.location,
    val radius: Int? = p.radius
) : Incident(p.id, p.tick, p.duration) {
    /**
     * Static properties of the class: the incident logging name.
     */
    companion object {
        const val NAME = "BEE_HAPPY"
    }

    /** checks if the tile contains a blooming plant and that the plant was not affected by drought */
    private fun isTileValidForBeeHappy(
        tile: Tile,
        e: Environment,
        pollinatablePlants: List<PlantType>
    ): Boolean {
        // immediately return false if there is no plant on the tile,
        // the plant is not blooming or the plant is not pollinatable
        val plant = tile.plant ?: return false
        val isBlooming = plant.bloomingWeeks.contains(e.tick.currentTick)
        val isPollinatable = pollinatablePlants.contains(plant.plantType)

        if (!isBlooming || !isPollinatable || plant.harvestPerTile <= 0) {
            return false
        }

        // Check if alive: not dead on plantation and not hit by drought on field this tick
        return when (tile) {
            is PlantationTile -> !tile.permanentlyDead
            is FieldTile -> true
            else -> false
        }
    }

    private fun execute(e: Environment): List<Int> {
        // when printing the effected tiles only the tiles containing the following plants are affected
        val pollinatablePlants = listOf(
            PlantType.PUMPKIN,
            PlantType.ALMOND,
            PlantType.APPLE,
            PlantType.CHERRY,
            PlantType.POTATO
        )
        // Get all meadows within location and radius
        val meadows = BFS.incidentTilesInRadius(e, requireNotNull(location), requireNotNull(radius))
            .filter { it is BasicTile && it.type == BasicTileType.MEADOW }
        // Get all fields and plantations within 2 tile distance of those meadows
        val affectedTiles = mutableSetOf<Tile>()
        meadows.forEach { meadow ->
            val nearbyTiles = BFS.incidentTilesInRadius(e, meadow, 2)
                // tiles are only affected if they have a plant that needs pollination with insects
                // and pollination affects them
                .filter { isTileValidForBeeHappy(it, e, pollinatablePlants) }
            affectedTiles.addAll(nearbyTiles)
        }
        // Apply effect to those tiles
        affectedTiles.forEach { tile ->
            if (tile is FieldTile || tile is PlantationTile) {
//              if (tile.plant != null && requireNotNull(tile.plant).lastPollination != e.tick) {
//                  val plant = requireNotNull(tile.plant)
//                  plant.lastPollination = e.tick
//                  plant.pollinationEffect = effect.toDouble()
//              }
                val plant = requireNotNull(tile.plant)
                if (plant.pollinationEffects.add(effect.toDouble())) {
                    plant.lastPollination = e.tick
                }
            }
        }
        return affectedTiles.map { it.id }.sorted()
    }

    /**
     * Execute the tick action on the specified tile.
     */
    override fun tick(e: Environment) {
        if (e.tick.simulationTick == p.tick) {
            val affectedTiles = execute(e)
            Logger.getInstance().logIncidentTriggered(id, BeeHappyIncident.NAME, affectedTiles)
            e.removeIncident(this)
        }
    }
}
