package de.unisaarland.cs.se.selab.actions

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile

const val FALLOW_TIME = 4
const val C24 = 24

/**
 * Method responsible for performing Harvest on a tile
 */
object HarvestingAction {
    /** The method is responsible for performing the Harvesting action on a Tile  */
    fun execute(machine: Machine, farm: Farm, tile: Tile, tick: Tick) {
        // logging the starting of the action
        Logger.getInstance().logFarmMachineAction(
            machine.id,
            "HARVESTING",
            tile.id,
            machine.usageDuration
        )

        // getting the amount of Harvest available for the plant
        val plant = tile.plant
        val harvestOnTile = plant?.harvestPerTile

        // loading the Harvest on the Machine
        if (harvestOnTile != null) {
            machine.increaseTotalHarvest(harvestOnTile)
        }

        // logging about the Harvest collected by Machine
        Logger.getInstance().logFarmMachineHarvested(
            machine.id,
            requireNotNull(harvestOnTile).toInt(),
            requireNotNull(tile.plant?.plantType).name
        )

        // adding the Harvest to the Farm
        farm.updateRecordedHarvest(requireNotNull(tile.plant?.plantType), harvestOnTile.toInt())

        // setting the fallowTick since the field will be fallow for 4 ticks
        if (tile is FieldTile) {
            // resetting the plant to null
            tile.plant = null

            tile.fallowUntilTick =
                Tick(
                    tick.simulationTick + FALLOW_TIME,
                    tick.currentTick + FALLOW_TIME,
                    ((tick.currentYearTick + FALLOW_TIME) % C24) + 1
                )
        } else { // calling Harvesting applied to record the Harvesting was done this Tick
            requireNotNull(tile.plant).harvestApplied(tick)
        }
    }
}
