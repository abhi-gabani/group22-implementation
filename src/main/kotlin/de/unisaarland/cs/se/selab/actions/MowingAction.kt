package de.unisaarland.cs.se.selab.actions

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.tile.PlantationPlant
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile

/**
 * Object responsible for the mowing action.
 */
object MowingAction {
    /**
     * Execute the mowing action on the specified tile.
     */
    fun execute(machine: Machine, tile: Tile, tick: Tick) {
        Logger.getInstance().logFarmMachineAction(
            machine.id,
            "MOWING",
            tile.id,
            machine.usageDuration
        )

        val plant = requireNotNull(tile.plant) as PlantationPlant
        plant.mowingApplied(tick)
    }
}
