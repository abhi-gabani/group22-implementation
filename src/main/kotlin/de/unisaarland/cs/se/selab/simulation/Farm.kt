package de.unisaarland.cs.se.selab.simulation

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.tile.BFS
import de.unisaarland.cs.se.selab.tile.FieldPlant
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile
import kotlin.comparisons.compareBy

const val WEEKDAYS = 14

/**
 * farm logic
 */
class Farm(
    val id: Int,
) : FarmHandler() {
    override val ownedTiles: MutableList<Tile> = mutableListOf()
    override val ownedMachines: MutableList<Machine> = mutableListOf()
    override val consideredSowingPlans: MutableList<SowingPlan> = mutableListOf()
    override val recordedHarvest: MutableMap<PlantType, Int> = mutableMapOf()

    /**
     * given the actions cutting,  harvesting
     */
    private fun chooseMachineAndPerform(
        tick: Tick,
        availableMachines: MutableList<Machine>,
        tiles: MutableList<Tile>,
        action: ActionType,
        plantType: PlantType?
    ): Machine? {
        val tileClone = tiles.toList()
        for (tile in tileClone) {
            if (!tiles.contains(tile)) continue
            val machine = chooseMachine(action, availableMachines, plantType, tile, tick)
            machine?.performAction(
                action,
                // TODO plant cant be given!! do when statement in sowingAction
                // plantType is needed instead
                null,
                Pair(tile, tiles),
                this,
                Pair(tick, WEEKDAYS)
            )
            if (machine != null) {
                availableMachines.remove(machine)
                return machine
            }
        }
        return null
    }

    private fun moveMachineIrrigation(
        tick: Tick,
        availableMachines: MutableList<Machine>,
        mainTile: MutableList<Tile>,
        secondaryTile: MutableList<Tile>
    ) {
        val mainTileClone = mainTile.toList()
        for (tile in mainTileClone) {
            if (!mainTile.contains(tile)) continue
            val machine = chooseMachine(ActionType.IRRIGATING, availableMachines, null, tile, tick)

            val unionTile = mainTile.union(secondaryTile).toMutableList()
            machine?.performAction(
                ActionType.IRRIGATING,
                null,
                Pair(tile, unionTile),
                this,
                Pair(tick, WEEKDAYS)
            )
            if (machine != null) {
                availableMachines.remove(machine)
                mainTile.removeIf { !unionTile.contains(it) }
            }
        }
    }

    /**
     * find the best machines from the list of available machines and move the machine for sowing
     */
    private fun moveMachineSowing(e: Environment, availableMachines: MutableList<Machine>) {
        // Sowing

        // plans is already sorted
        val plans = getSowingPlans(e.tick)
        for (plan in plans) {
            val sowableTiles = sowableTiles(plan, e.tick)
            val plantType = plan.plantType
            // pick a machine and try to fulfill the plan until the plan is fully done or there is no machine that can
            // satisfy the plan
            do {
                val machine = chooseMachineAndPerform(
                    e.tick,
                    availableMachines,
                    sowableTiles,
                    ActionType.SOWING,
                    plantType
                )
                // if a machine was actually picked so the action is performed
                if (machine != null) {
                    // plan is fulfilled (maybe partially)
                    plan.fulfilled = true
                    // logging that the action is done
                    Logger.getInstance().logFarmMachineSowed(
                        machine.id,
                        plan.plantType.toString(),
                        plan.id
                    )
                }
            } while (machine != null)
        }
    }

    private fun moveMachines(e: Environment) {
        val availableMachinesUnsorted = ownedMachines
        val availableMachines = availableMachinesUnsorted
            .sortedWith(compareBy<Machine> { it.usageDuration }.thenBy { it.id }).toMutableList()
        moveMachineSowing(e, availableMachines)
        // remove the plans that are fulfilled
        consideredSowingPlans.removeIf { !it.fulfilled }

        val harvestingPlantationTile = getActionPlantationTiles(ActionType.HARVESTING, e.tick)
        chooseMachineAndPerform(
            e.tick,
            availableMachines,
            harvestingPlantationTile,
            ActionType.HARVESTING,
            null
        )

        val harvestingFieldTile = getActionFieldTiles(ActionType.HARVESTING, e.tick)
        chooseMachineAndPerform(
            e.tick,
            availableMachines,
            harvestingFieldTile,
            ActionType.HARVESTING,
            null
        )

        val cuttingTiles = getActionPlantationTiles(ActionType.CUTTING, e.tick)
        chooseMachineAndPerform(
            e.tick,
            availableMachines,
            cuttingTiles,
            ActionType.CUTTING,
            null
        )
        // pick the machine and give it a job
        for (machine in availableMachines) {
            val machineSingleList = mutableListOf(machine)

            var irrigatingFieldTiles = getActionFieldTiles(ActionType.IRRIGATING, e.tick)
            var irrigationPlantationTile = getActionPlantationTiles(ActionType.IRRIGATING, e.tick)
            moveMachineIrrigation(
                e.tick,
                machineSingleList,
                irrigatingFieldTiles,
                irrigationPlantationTile
            )

            val weedingField = getActionFieldTiles(ActionType.WEEDING, e.tick)
            chooseMachineAndPerform(
                e.tick,
                machineSingleList,
                weedingField,
                ActionType.WEEDING,
                null
            )

            irrigatingFieldTiles = getActionFieldTiles(ActionType.IRRIGATING, e.tick)
            irrigationPlantationTile = getActionPlantationTiles(ActionType.IRRIGATING, e.tick)
            moveMachineIrrigation(
                e.tick,
                machineSingleList,
                irrigationPlantationTile,
                irrigatingFieldTiles
            )

            val mowingTile = getActionPlantationTiles(ActionType.MOWING, e.tick)
            chooseMachineAndPerform(
                e.tick,
                machineSingleList,
                mowingTile,
                ActionType.MOWING,
                null
            )
        }
    }

    /**
     * tick machine
     */
    fun tick(e: Environment) {
        return moveMachines(e)
    }

    /**
     * return the available list of sowing plans sorted by first simulation tick and then by id
     * @param tick
     * @return sorted available sowing plans
     */
    private fun getSowingPlans(tick: Tick): MutableList<SowingPlan> {
        // get the plans that can be done in this tick
        val availableSowingPlans = consideredSowingPlans.filter { it.simulationTick <= tick.simulationTick }
        // sort the plans first by their tick and then by their id
        val sortedSowingPlans = availableSowingPlans.sortedWith(
            compareBy<SowingPlan> { it.simulationTick }.thenBy {
                it.id
            }
        )
        return sortedSowingPlans.toMutableList()
    }

    /**
     * returns all the tiles in the sowing plan that have been fallow long enough and have no plant on the currently
     * @param: plan, tick
     * @return: sowable tiles in the plan
     */
    private fun sowableTiles(plan: SowingPlan, tick: Tick): MutableList<Tile> {
        val sowingTiles = plan.fieldTiles
        val sowableTiles: MutableList<Tile> = mutableListOf()
        for (tile in sowingTiles) {
            val fieldTile = tile // tiles in the plan must be fields
            if (fieldTile.canSow(tick)) {
                sowableTiles.add(fieldTile as Tile)
            }
        }
        sowableTiles.sortBy { it.id }
        return sowableTiles
    }


    // TODO Must change
    private fun chooseMachine(
        action: ActionType,
        availableMachines: MutableList<Machine>,
        plant: PlantType?,
        tile: Tile,
        tick: Tick
    ): Machine? {
        var machineRes: Machine? = null
        for (machine in availableMachines) {
            if (machine.availableActions.contains(action) &&
                BFS.isReachable(machine.location, tile) && machineRes == null
            ) {
                when (action) {
                    ActionType.IRRIGATING -> {
                        machineRes = machine
                    }

                    ActionType.SOWING -> {
                        if (machine.availablePlantTypes.contains(plant) &&
                            FieldPlant.isSowingTime(plant!!, tick)
                        ) {
                            machineRes = machine
                        }
                    }

                    else -> {
                        if (machine.availablePlantTypes.contains(plant) &&
                            tile.plant?.isActionRequired(action, tile, tick) == true
                        ) {
                            machineRes = machine
                        }
                    }
                }
            }
        }
        return machineRes
    }

    /**
     * given and action and tick return the list of plantation tiles that the action can be done (sorted by id)
     * (doesn't work with IRRIGATION)
     */
    private fun getActionPlantationTiles(action: ActionType, tick: Tick): MutableList<Tile> {
        val ownedTiles = ownedTiles
        // get all the plantation Tiles
        val plantationTiles: List<PlantationTile> = ownedTiles
            .filter { it is PlantationTile }
            .map { it as PlantationTile }
        val result: MutableList<Tile> = mutableListOf()
        for (tile in plantationTiles) {
            val plant = tile.plant
            // if we can harvest the plant add the tile to the result
            if (plant?.isActionRequired(action, null, tick) == true) {
                result.add(tile)
            }
        }
        result.sortedBy { it.id }
        return result
    }

    /**
     * given and action and tick return the list of field tiles that the action can be done (sorted by id)
     * ( doesn't work with IRRIGATION and SOWING)
     */
    private fun getActionFieldTiles(action: ActionType, tick: Tick): MutableList<Tile> {
        val ownedTiles = ownedTiles
        // get all the field Tiles
        val fieldTiles: List<FieldTile> = ownedTiles
            .filter { it is FieldTile }
            .map { it as FieldTile }
        val result: MutableList<Tile> = mutableListOf()
        for (tile in fieldTiles) {
            val plant = tile.plant
            // if we can harvest the plant add the tile to the result
            if (plant?.isActionRequired(action, null, tick) == true) {
                result.add(tile)
            }
        }
        result.sortedBy { it.id }
        return result
    }
}
