package de.unisaarland.cs.se.selab.entity

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.actions.CuttingAction
import de.unisaarland.cs.se.selab.actions.HarvestingAction
import de.unisaarland.cs.se.selab.actions.IrrigatingAction
import de.unisaarland.cs.se.selab.actions.MowingAction
import de.unisaarland.cs.se.selab.actions.SowingAction
import de.unisaarland.cs.se.selab.actions.WeedingAction
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.tile.BFS
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile

/**
 * Represents a machine instance as specified in farm.json
 */
class Machine(
    val id: Int,
    val availableActions: Set<ActionType>,
    val availablePlantTypes: Set<PlantType>,
    val usageDuration: Int,
    var location: Tile
) {
    var totalHarvest: Long = 0

    var latestShed: Tile = location

    /** checks whether a tile is reachable from current location considering the current harvest */
    private fun isReachable(target: Tile, farm: Farm): Boolean {
        return if (totalHarvest > 0) {
            // for harvesting, the tile has to be reachable without traversing village tiles when it has harvest
            BFS.isReachableWithoutVillageTile(location, target, farm)
        } else {
            BFS.isReachable(location, target, farm)
        }
    }

    /** Returns next tile considered for continuous action
     * @param plantType only necessary for sowing action and harvesting action
     */
    private fun getNextTile(
        actionType: ActionType,
        availableTiles: List<Tile>,
        plantType: PlantType?,
        farm: Farm
    ): Tile? {
        // filter first for tiles with plant types matching the machines available plant types
        // for sowing, the plant type is given by the plan

        val relevantTiles =
            availableTiles
                // for harvesting: only consider tiles growing the specified plant type
                .filter { if (actionType == ActionType.HARVESTING) it.plant?.plantType == plantType else true }
                // for sowing: match against specified plant type otherwise against the plant type of the plant growing
                .filter {
                    run {
                        val effectivePlantType = if (actionType == ActionType.SOWING) {
                            plantType
                        } else {
                            it.plant?.plantType
                        }

                        return@filter effectivePlantType in availablePlantTypes
                    }
                }

        // check if more tiles are in radius of 2 to perform continuous action on
        val nextTile =
            BFS.tilesInRadius(location, 2)
                .intersect(relevantTiles.toSet()) // only consider available tiles that match the plant type
                .sortedWith(
                    // for irrigation: prefer field tiles over plantation tiles as highest priority
                    compareByDescending<Tile> {
                        if (actionType == ActionType.IRRIGATING) it is FieldTile else true
                    }
                        // then sort by id
                        .thenBy { it.id }
                )
                .filter { isReachable(it, farm) }
                .firstOrNull()

        return nextTile
    }

    /** performs specific action available to the machine to target location and resumes with continuous action */
    tailrec fun performAction(
        actionData: Pair<ActionType, Int?>,
        plantType: PlantType?,
        mapData: Pair<Tile, MutableList<Tile>>,
        farm: Farm,
        timeData: Pair<Tick, Int>
    ) {
        val (actionType, planId) = actionData
        val (tick, remainingDays) = timeData
        val (tile, availableTiles) = mapData

        // check preconditions first: target tile should be reachable
        // and action has to be performed completely in remaining time
        if (remainingDays >= usageDuration) {
            // execute action on current tile
            when (actionType) {
                ActionType.SOWING -> SowingAction.execute(
                    this,
                    plantType ?: error("not of type plant"),
                    tile,
                    tick,
                    planId ?: error("null assertion message")
                )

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
            val nextTile = getNextTile(
                actionType,
                availableTiles,
                plantType,
                farm
            )

            if (nextTile != null && !(actionType == ActionType.HARVESTING && nextTile.plant?.plantType != plantType)) {
                performAction(
                    Pair(actionType, planId),
                    plantType,
                    Pair(nextTile, availableTiles),
                    farm,
                    Pair(tick, remainingDays - usageDuration)
                )

                // return here so that only the deepest recursive call will call the post-action stuff below
                return
            }
        }

        moveToShed(actionType, farm, plantType)
    }

    /** tries to move machine back to shed and updates latest associated.
     * unsuccessful if machine has harvest and has to travers over village tiles*/
    private fun moveToShed(actionType: ActionType, farm: Farm, plantType: PlantType?) {
        // check if any of the available shed tiles is reachable and move to it
        val getNearestShed: () -> Tile? = {
            val shedTiles = farm.ownedTiles.sortedBy { it.id }.filter { it.hasShed }

            var nearestShed: Tile? = null
            for (tile in shedTiles) {
                if (BFS.isReachableWithoutVillageTile(location, tile, farm)) {
                    nearestShed = tile
                    break
                }
            }

            nearestShed
        }

        if (totalHarvest > 0) {
            // move to latest shed if reachable without traversing village
            if (BFS.isReachableWithoutVillageTile(location, latestShed, farm)) {
                location = latestShed
            } else {
                // in case the latest shed is not reachable,
                // loop through all tiles of farm and filter for tiles with shed
                val nearestShed = getNearestShed()

                // log if no shed is reachable
                if (nearestShed == null) {
                    // remove machine from farm because it cannot be considered for the whole simulation anymore
                    farm.ownedMachines.remove(this)
                    Logger.getInstance().logFarmMachineFailedToReturnToShed(id)
                    return
                }

                // move to nearest shed
                location = nearestShed
                latestShed = nearestShed
            }
        } else {
            // simply update location to latest shed if we did not collect any harvest
            location = latestShed
        }

        // log if machine successfully returned to shed
        Logger.getInstance().logFarmMachineReturnToShed(id, latestShed.id)

        unloadHarvest(actionType, plantType)
    }

    /** updates total harvest collect */
    fun increaseTotalHarvest(harvest: Long) {
        totalHarvest += harvest
    }

    /** logs collected harvest and resets processed harvest and plant */
    private fun unloadHarvest(actionType: ActionType, plantType: PlantType?) {
        // log if we were actually able to collect harvest
        if (actionType == ActionType.HARVESTING && totalHarvest > 0 && plantType != null) {
            Logger.getInstance().logFarmMachineUnloadedHarvest(id, totalHarvest.toInt(), plantType.toString())
        }

        totalHarvest = 0
    }
}
