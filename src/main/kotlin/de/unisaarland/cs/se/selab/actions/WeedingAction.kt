package de.unisaarland.cs.se.selab.actions

import de.unisaarland.cs.se.selab.tile.FieldPlant
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile

/** Weeding action as described in the specs. */
object WeedingAction {
    /** applies weeding to the plant on the tile */
    fun execute(tile: Tile, tick: Tick) {
        val plant = (tile.plant ?: error("is null")) as FieldPlant
        plant.weedingApplied(tick)
    }
}
