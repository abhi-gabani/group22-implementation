package de.unisaarland.cs.se.selab.actions

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.tile.PlantationPlant
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile

object MowingAction {
        fun execute(machine: Machine, tile: Tile, tick: Tick): Unit {
            val plant = tile.plant!! as PlantationPlant
            plant.mowingApplied(tick)
        }
}