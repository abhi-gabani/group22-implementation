package de.unisaarland.cs.se.selab.actions

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.tile.FieldPlant
import de.unisaarland.cs.se.selab.tile.Plant
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile

object SowingAction {
    fun execute(machine: Machine, tile: Tile, plant: Plant, tick: Tick) {
        // assuming the tile we get is sowable
        val fieldPlant = plant as FieldPlant
        fieldPlant.sowingApplied(tick)

        // marking the associated plan as complete as well as loggin actually happens in the farm class so that we don't
        // need to pass the plan here

        // set the plant on the tile
        tile.plant = plant
    }
}