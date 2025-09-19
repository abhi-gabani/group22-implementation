package de.unisaarland.cs.se.selab.actions

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.tile.FieldPlant
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile

object WeedingAction {
    fun execute(machine: Machine, tile: Tile, tick: Tick) {
        val plant = tile.plant as FieldPlant
        plant.weedingApplied(tick)
    }
}