package net.iczelia.simulation

import net.iczelia.tile.PlantType
import net.iczelia.tile.Tile

class SowingPlan (val id: Int,
                  val simulationTick: Int,
                  val plantType: PlantType,
                  val fieldTiles: MutableList<Tile>
) {
    var fulfilled: Boolean = false
}