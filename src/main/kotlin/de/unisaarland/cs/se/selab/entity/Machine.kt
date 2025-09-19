package de.unisaarland.cs.se.selab.entity

import de.unisaarland.cs.se.selab.actions.*
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.tile.*

class Machine(
    val id: Int,
    private val availableActions: Set<ActionType>,
    private val availablePlantTypes: Set<PlantType>,
    private val usageDuration: Int,
    private var location: Tile
) {
    var totalHarvest: Long = 0

    var plant: PlantType? = null

    private var latestShed: Tile = location

    /** performs specific action available to the machine to target location and resumes with continuous action */
    fun performAction(
        actionType: ActionType,
        plant: Plant?,
        mapData: Pair<Tile, MutableList<Tile>>,
        // we actually need the `availableMachines` list from the farm.tick here because we need to remove it from there
        // only if machine successfully moved to shed again
        farmData: Pair<MutableList<Machine>, Farm>,
        timeData: Pair<Tick, Int>
    ) {
        val (tick, remainingDays) = timeData
        val (tile, availableTiles) = mapData
        val (availableMachines, farm) = farmData

        // check preconditions first: target tile should be reachable
        // and action has to be performed completely in remaining time
        if (BFS.isReachable(location, tile) && remainingDays >= usageDuration) {
            // execute action on current tile
            when (actionType) {
                ActionType.SOWING -> SowingAction.execute(this, tile, plant!!, tick)
                ActionType.HARVESTING -> HarvestingAction.execute(this, farm, tile, tick)
                ActionType.IRRIGATING -> IrrigatingAction.execute(this, tile)
                ActionType.MOWING -> MowingAction.execute(this, tile, tick)
                ActionType.CUTTING -> CuttingAction.execute(this, tile, tick)
                ActionType.WEEDING -> WeedingAction.execute(this, tile, tick)
            }

            // mark tile as processed move machine to it
            availableTiles.remove(tile)
            location = tile

            // check if more tiles are in radius of 2 to perform continuous action on
            val nextTile =
                BFS.tilesInRadius(tile, 2)
                .intersect(availableTiles.toSet()) // only consider available tiles
                .sortedBy { it.id } // sort by id first
                // for irrigation: sort by field tiles first
                .sortedBy { if (actionType == ActionType.IRRIGATING) it is FieldTile else false }
                .elementAtOrNull(0)

            if (nextTile != null) {
                performAction(
                    actionType,
                    plant,
                    Pair(nextTile, availableTiles),
                    Pair(availableMachines, farm),
                    Pair(tick, remainingDays - usageDuration)
                )

                // return here so that only the deepest resursive call will call the post-action stuff below
                return
            }
        }

        moveToShed(farm)
        // remove machine because it performed an action in this tick
        availableMachines.remove(this)
    }

    /** tries to move machine back to shed and updates latest associated.
     * unsuccessful if machine has harvest and has to travers over village tiles*/
    private fun moveToShed(farm: Farm) {
        if (totalHarvest != null) {
            // move to latest shed if reachable without traversing village
            if (BFS.isReachableWithoutVillageTile(location, latestShed, farm)) {
                location = latestShed
            } else {
                // in case the latest shed is not reachable,
                // loop through all tiles of farm and filter for tiles with shed
                val availableShedTiles = farm.getOwnedTiles().sortedBy { it.id }.filter { it.hasShed }

                // check again if any of the shed tiles is reachable
                // and move to the first reachable one
                var foundShed = false
                for (tile in availableShedTiles) {
                    if (BFS.isReachableWithoutVillageTile(location, tile, farm)) {
                        location = tile
                        latestShed = tile
                        foundShed = true
                        break
                    }
                }

                // log if no shed is reachable
                if (!foundShed) {
                    // remove machine from farm because it cannot be considered for the whole simulation anymore
                    farm.ownedMachines.remove(this)
                    Logger.getInstance().logFarmMachineFailedToReturnToShed(id)
                    return
                }
            }
        } else {
            // simply update location to latest shed if we did not collect any harvest
            location = latestShed
        }

        // log if machine successfully returned to shed
        Logger.getInstance().logFarmMachineReturnToShed(id, latestShed.id)

        unloadHarvest()
    }

    /** updates total harvest collect */
    private fun increaseTotalHarvest(harvest: Long) {
        totalHarvest += harvest
    }

    /** logs collected harvest and resets processed harvest and plant */
    private fun unloadHarvest() {
        // log if we were actually able to collect harvest
        if (totalHarvest > 0 && plant != null) {
            Logger.getInstance().logFarmMachineUnloadedHarvest(id, totalHarvest.toInt(), plant!!.name)
        }

        totalHarvest = 0
        plant = null
    }
}