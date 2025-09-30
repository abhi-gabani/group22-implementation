package de.unisaarland.cs.se.selab.actions

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.tile.Tile

/**
 * The Object holds a static method of irrigation action
 */
object IrrigatingAction {
    /**
     * The method is responsible for performing the Irrigating action on a Tile
     */
    fun execute(machine: Machine, tile: Tile) {
        Logger.getInstance().logFarmMachineAction(
            machine.id,
            "IRRIGATING",
            tile.id,
            machine.usageDuration
        )

        // Calculating the Difference and increasing the Moisture of the Tile
        val capacity = tile.capacity
        val current = tile.moisture ?: 0
        val diff = (capacity ?: 0) - current
        if (diff > 0) {
            tile.increaseMoisture(diff)
        }
    }
}
