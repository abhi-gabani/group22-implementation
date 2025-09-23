package de.unisaarland.cs.se.selab.simulation

import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantType

/**
 * sowing plan class
 */
class SowingPlan(
    val id: Int,
    val simulationTick: Int,
    val plantType: PlantType,
    val fieldTiles: MutableList<FieldTile>
) {
    var fulfilled: Boolean = false
}
