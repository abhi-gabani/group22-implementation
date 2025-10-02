package de.unisaarland.cs.se.selab.simulation

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.Logger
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
     * choose a machine and perform action (works for all actions except sowing and irrigating)
     */
    private fun chooseMachineAndPerform(
        tick: Tick,
        availableMachines: MutableList<Machine>,
        tiles: MutableList<Tile>,
        action: ActionType,
        plantType: PlantType?,
        allTiles: MutableList<Tile>,
        planId: Int? = null,
    ): Machine? {
        // this returnMachine is needed for sowing so we know if we performed anything or no
        var returnMachine: Machine? = null
        // clone the list to avoid concurrent modification
        val tileClone = tiles.toList()
        for (tile in tileClone) {
            if (!tiles.contains(tile)) continue
            // if a machine is chosen then machine can perform that action for sure
            val machine = chooseMachine(
                action,
                availableMachines,
                plantType ?: tile.plant?.plantType,
                tile,
                tick,
                this
            )
            // get the plant that we work on
            val pt = if (action == ActionType.SOWING) {
                plantType
            } else {
                tile.plant?.plantType
            }
            machine?.performAction(
                Pair(action, planId),
                // plantType is needed instead
                pt,
                Pair(tile, tiles),
                this,
                Pair(tick, WEEKDAYS)
            )
            // if machine != null meaning we really performed some action ...
            if (machine != null) {
                // the machine is no longer available
                availableMachines.remove(machine)
                // the tile is also no longer available in this tick
                allTiles.removeIf { it in tileClone && it !in tiles }
                returnMachine = machine
            }
        }
        return returnMachine
    }

    /**
     * this function picks the first tile only from the mainTile but gives both secondary tiles and main tiles to the
     * machine so if the machine cant work on the main tile it works on the secondary tile
     * this is useful for irrigation where our priority is field tile irrigation but if there is no option available we
     * perform the action on plantation tiles
     */
    private fun moveMachineIrrigation(
        tick: Tick,
        availableMachines: MutableList<Machine>,
        mainTile: MutableList<Tile>,
        secondaryTile: MutableList<Tile>,
        allTiles: MutableList<Tile>
    ) {
        // to avoid concurrent modification exception
        val mainTileClone = mainTile.toList()
        for (tile in mainTileClone) {
            if (!mainTile.contains(tile)) continue
            // the first tile that we perform can only be from the main tile
            val machine = chooseMachine(
                ActionType.IRRIGATING,
                availableMachines,
                tile.plant?.plantType,
                tile,
                tick,
                this
            )

            // main tile and secondary tile so the machine can work on both
            val unionTile = mainTile.union(secondaryTile).toMutableList()
            val unionClone = unionTile.toList()
            machine?.performAction(
                Pair(ActionType.IRRIGATING, null),
                tile.plant?.plantType,
                Pair(tile, unionTile),
                this,
                Pair(tick, WEEKDAYS)
            )
            if (machine != null) {
                // remove the machine
                availableMachines.remove(machine)
                // remove the tile that we performed some action on
                mainTile.removeIf { !unionTile.contains(it) }
                // remove the tile that we performed some action on from the available tiles in this tick
                allTiles.removeIf { it in unionClone && it !in unionTile }
            }
        }
    }

    /**
     * find the best machines from the list of available machines and move the machine for sowing
     */
    private fun moveMachineSowing(
        e: Environment,
        availableMachines: MutableList<Machine>,
        allTiles: MutableList<Tile>
    ) {
        // plans is already sorted
        val plans = getSowingPlans(e.tick)
        for (plan in plans) {
            // get the sowable tiles
            val sowableTiles = sowableTiles(plan, e.tick)
            val sowableClone = sowableTiles.toList()
            val plantType = plan.plantType
            // pick a machine and try to fulfill the plan until the plan is fully done or there is no machine that can
            // satisfy the plan
            do {
                val machine = chooseMachineAndPerform(
                    e.tick,
                    availableMachines,
                    sowableTiles,
                    ActionType.SOWING,
                    plantType,
                    allTiles,
                    plan.id,
                )
                // if a machine was actually picked so the action is performed
                if (machine != null) {
                    // plan is fulfilled (maybe partially)
                    plan.fulfilled = true
                    allTiles.removeIf { it in sowableClone && it !in sowableTiles }
                }
                // if machine != null meaning we had some machine to perform fulfill that plan
                // so choose another machine and try to fulfill it more
            } while (machine != null)
        }
    }

    /**
     * move the machines and perform the actions based on the order given
     */
    private fun moveMachines(e: Environment) {
        // list of tiles that are available for this tick
        val allTiles = ownedTiles.toMutableList()
        val availableMachinesUnsorted = ownedMachines
        // sort the machines first based on duration and then id
        val availableMachines = availableMachinesUnsorted
            .sortedWith(compareBy<Machine> { it.usageDuration }.thenBy { it.id }).toMutableList()
        // try sowing
        moveMachineSowing(e, availableMachines, allTiles)
        // remove the plans that are fulfilled
        consideredSowingPlans.removeIf { it.fulfilled }

        // try harvesting plantations
        val harvestingPlantationTile = getActionPlantationTiles(ActionType.HARVESTING, e.tick, allTiles)
        chooseMachineAndPerform(
            e.tick,
            availableMachines,
            harvestingPlantationTile,
            ActionType.HARVESTING,
            null,
            allTiles
        )
        // try harvesting field tiles
        val harvestingFieldTile = getActionFieldTiles(ActionType.HARVESTING, e.tick, allTiles)

        chooseMachineAndPerform(
            e.tick,
            availableMachines,
            harvestingFieldTile,
            ActionType.HARVESTING,
            null,
            allTiles
        )

        // try cutting
        val cuttingTiles = getActionPlantationTiles(ActionType.CUTTING, e.tick, allTiles)
        chooseMachineAndPerform(
            e.tick,
            availableMachines,
            cuttingTiles,
            ActionType.CUTTING,
            null,
            allTiles
        )
        // the rest of the actions are machine dependent so pick a machine first and then assign it a job
        for (machine in availableMachines) {
            // we only have one machine available here since the action must be chosen by the machine and not the tile
            val machineSingleList = mutableListOf(machine)
            machineDependentLogic(e, machineSingleList, allTiles)
        }
    }

    /**
     * machine dependent logic
     */
    private fun machineDependentLogic(
        e: Environment,
        machineSingleList: MutableList<Machine>,
        allTiles: MutableList<Tile>
    ) {
        // try irrigation on field tiles
        val irrigatingFieldTiles = getActionFieldTiles(ActionType.IRRIGATING, e.tick, allTiles)
        val irrigationPlantationTile = getActionPlantationTiles(ActionType.IRRIGATING, e.tick, allTiles)
        moveMachineIrrigation(
            e.tick,
            machineSingleList,
            irrigatingFieldTiles,
            irrigationPlantationTile,
            allTiles
        )

        // try weeding on field tiles
        val weedingField = getActionFieldTiles(ActionType.WEEDING, e.tick, allTiles)
        chooseMachineAndPerform(
            e.tick,
            machineSingleList,
            weedingField,
            ActionType.WEEDING,
            null,
            allTiles
        )

        // try irrigating on plantations
        val irrigatingFieldTiles2 = getActionFieldTiles(ActionType.IRRIGATING, e.tick, allTiles)
        val irrigationPlantationTile2 = getActionPlantationTiles(ActionType.IRRIGATING, e.tick, allTiles)
        moveMachineIrrigation(
            e.tick,
            machineSingleList,
            irrigationPlantationTile2,
            irrigatingFieldTiles2,
            allTiles
        )

        // try mowing on plantations
        val mowingTile = getActionPlantationTiles(ActionType.MOWING, e.tick, allTiles)
        chooseMachineAndPerform(
            e.tick,
            machineSingleList,
            mowingTile,
            ActionType.MOWING,
            null,
            allTiles
        )
    }

    /** tick machine */
    fun tick(e: Environment) {
        Logger.getInstance().logFarmActionStarted(this.id)
        val activePlans = consideredSowingPlans.filter { it.simulationTick <= e.tick.simulationTick }
        Logger.getInstance().logFarmSowingPlans(this.id, activePlans.map { it.id })
        moveMachines(e)
        Logger.getInstance().logFarmActionEnded(this.id)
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
        val plantToSow = plan.plantType
        val sowingTiles = plan.fieldTiles.filter { it.possiblePlants.contains(plantToSow) }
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

    /**
     * given and action and tick return the list of plantation tiles that the action can be done (sorted by id)
     * (doesn't work with IRRIGATION)
     */
    private fun getActionPlantationTiles(
        action: ActionType,
        tick: Tick,
        allTiles: MutableList<Tile>
    ): MutableList<Tile> {
        // get all the plantation Tiles
        val plantationTiles: List<PlantationTile> = allTiles
            .filterIsInstance<PlantationTile>()
        val result: MutableList<Tile> = mutableListOf()
        for (tile in plantationTiles) {
            val plant = tile.plant
            // if we can harvest the plant add the tile to the result
            if (plant?.isActionRequired(action, tile, tick) == true) {
                result.add(tile)
            }
        }
        result.sortBy { it.id }
        return result
    }

    /**
     * given and action and tick return the list of field tiles that the action can be done (sorted by id)
     * ( doesn't work with IRRIGATION and SOWING)
     */
    fun getActionFieldTiles(action: ActionType, tick: Tick, allTiles: MutableList<Tile>): MutableList<Tile> {
        // get all the field Tiles
        val fieldTiles: List<FieldTile> = allTiles
            .filterIsInstance<FieldTile>()
        val result: MutableList<Tile> = mutableListOf()
        for (tile in fieldTiles) {
            val plant = tile.plant
            // if we can harvest the plant add the tile to the result
            if (plant?.isActionRequired(action, tile, tick) == true) {
                result.add(tile)
            }
        }
        result.sortBy { it.id }
        return result
    }
}
