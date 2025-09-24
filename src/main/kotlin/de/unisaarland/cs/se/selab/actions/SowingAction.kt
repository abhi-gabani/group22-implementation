package de.unisaarland.cs.se.selab.actions

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.tile.Oat
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.Potato
import de.unisaarland.cs.se.selab.tile.Pumpkin
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile
import de.unisaarland.cs.se.selab.tile.Wheat
import kotlin.toString

/** Sowing action as described in the specs. Defined by dedicated sowing plan */
object SowingAction {
    /** creates a new plant and sets it on the tile */
    fun execute(machine: Machine, plantType: PlantType, tile: Tile, tick: Tick, planId: Int) {
        Logger.getInstance().logFarmMachineAction(
            machine.id,
            "SOWING",
            tile.id,
            machine.usageDuration,
        )
        Logger.getInstance().logFarmMachineSowed(machine.id, plantType.toString(), planId)

        val plant = when (plantType) {
            PlantType.POTATO -> Potato()
            PlantType.WHEAT -> Wheat()
            PlantType.OAT -> Oat()
            PlantType.PUMPKIN -> Pumpkin()
            else -> return
        }

        // marking the associated plan as complete actually happens in the farm class so that we
        // don't need to pass the plan here

        // set the plant on the tile and record the sowing tick
        tile.plant = plant
        plant.sowingApplied(tick)
    }
}
