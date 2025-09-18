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
    var totalHarvest: Long? = null

    var plant: PlantType? = null

    private var latestShed: Tile = location

    /** performs specific action available to the machine to target location and resumes with continuous action */
    fun performAction(
        actionType: ActionType,
        plant: Plant?,
        mapData: Pair<Tile, MutableList<Tile>>,
        farm: Farm,
        timeData: Pair<Tick, Int>
    ) {
        val (tick, remainingDays) = timeData
        val (tile, availableTiles) = mapData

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
            // assuming `BFS.tilesInRadius` returns in order of lowest id
            val nextTile = BFS.tilesInRadius(tile, 2).intersect(availableTiles.toSet()).elementAtOrNull(0)

            if (nextTile != null) {
                performAction(
                    actionType,
                    plant,
                    Pair(nextTile, availableTiles),
                    farm,
                    Pair(tick, remainingDays - usageDuration)
                )
            }
        }
    }

    /** tries to move machine back to shed and updates latest associated.
     * unsuccessful if machine has harvest and has to travers over village tiles*/
    private fun moveToShed(farm: Farm) {

        if (totalHarvest != null) {
            if (BFS.isReachableWithoutVillageTile(location, latestShed, farm)) {
                location = latestShed
            } else {
                val availableShedTiles = farm.getOwnedTiles().sortedBy { it.id }.filter { it.hasShed }

                var foundShed = false
                for (tile in availableShedTiles) {
                    if (BFS.isReachableWithoutVillageTile(location, tile, farm)) {
                        location = tile
                        latestShed = tile
                        foundShed = true
                        break
                    }
                }

                if (!foundShed) {
                    Logger.getInstance().logFarmMachineFailedToReturnToShed(id); return
                }
            }

        } else {
            location = latestShed

        }
        Logger.getInstance().logFarmMachineReturnToShed(id, latestShed.id)
    }

    /** updates total harvest collect */
    private fun increaseTotalHarvest(harvest: Long) {}

    /** resets total harvest collected and plant processed */
    private fun unloadHarvest() {}
}