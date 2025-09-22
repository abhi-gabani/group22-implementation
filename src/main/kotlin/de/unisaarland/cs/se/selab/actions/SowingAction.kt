package de.unisaarland.cs.se.selab.actions

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.tile.FieldPlant
import de.unisaarland.cs.se.selab.tile.Oat
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.Potato
import de.unisaarland.cs.se.selab.tile.Pumpkin
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile
import de.unisaarland.cs.se.selab.tile.Wheat

object SowingAction {
    fun execute(plantType: PlantType, tile: Tile, tick: Tick) {
        // assuming the tile we get is sowable
        //val fieldPlant = plant as FieldPlant
        //fieldPlant.sowingApplied(tick)

        when (plantType) {
            PlantType.POTATO -> tile.plant = Potato()
            PlantType.WHEAT -> tile.plant = Wheat()
            PlantType.OAT -> tile.plant = Oat()
            PlantType.PUMPKIN -> tile.plant = Pumpkin()
            else -> {
                return
            }
        }
        val newPlant = tile.plant as FieldPlant
        newPlant.sowingApplied(tick)
        // marking the associated plan as complete as well as loggin actually happens in the farm class so that we don't
        // need to pass the plan here

        // set the plant on the tile
        //tile.plant = plant
    }
}