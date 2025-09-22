package de.unisaarland.cs.se.selab.simulation

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.tile.BFS
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile
import kotlin.comparisons.compareBy


const val WEEKDAYS = 14

class Farm(
    val id: Int,
) {
    private val ownedTiles: MutableList<Tile> = mutableListOf()
    val ownedMachines: MutableList<Machine> = mutableListOf()
    private val consideredSowingPlans: MutableList<SowingPlan> = mutableListOf()
    private val recordedHarvest: MutableMap<PlantType, Int> = mutableMapOf()

    private fun moveMachineSowing(e: Environment, availableMachines: MutableList<Machine>) {
        //Sowing
        val plans = getSowingPlans(e.tick)
        val plansClone = plans.toMutableList()
        for (plan in plans) {
            if (!plansClone.contains(plan)) continue
            val sowableTiles = sowableTiles(plan, e.tick)
            val plant = plan.plantType
            do {
                val machine = chooseMachine(ActionType.SOWING, availableMachines, plant, sowableTiles.first())
                machine?.performAction(
                    ActionType.SOWING,
                    null,
                    Pair(
                        sowableTiles.first(),
                        sowableTiles
                    ),
                    this,
                    Pair(e.tick, WEEKDAYS)
                )
                availableMachines.remove(machine)
                if (machine != null) {
                    plan.fulfilled = true
                    Logger.getInstance().logFarmMachineSowed(
                        machine.id,
                        plan.plantType.toString(), plan.id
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
        moveMachineHarvestingPlantationTiles(e, availableMachines)
        moveMachineHarvestingFieldTiles(e, availableMachines)
        moveMachinesCuttingPlantationTiles(e, availableMachines)
        //Harvesting FieldTiles
        // pick the machine and give it a job
        for (machine in availableMachines) {
            moveMachineIrrigationField(e, machine)
            // if the machine is not used
            if (machine.usageDuration != WEEKDAYS) {
                moveMachineWeeding(e, machine)
            }
            if (machine.usageDuration != WEEKDAYS) {
                moveMachineIrrigationPlantation(e, machine)
            }
            if (machine.usageDuration != WEEKDAYS) {
                moveMachineMowing(e, machine)
            }
        }

    }

    private fun moveMachineWeeding(e: Environment, machine: Machine) {
        val availableActions = machine.availableActions
        if (availableActions.contains(ActionType.WEEDING)) {
            val weedingTiles = getWeedingFieldTiles(e.tick)
            for (tile in weedingTiles) {
                machine.performAction(
                    ActionType.WEEDING,
                    tile.plant!!, Pair(tile, weedingTiles),
                    this, Pair(e.tick, WEEKDAYS)
                )
            }
        }
    }

    private fun moveMachineIrrigationPlantation(e: Environment, machine: Machine) {
        val availableActions = machine.availableActions
        if (availableActions.contains(ActionType.IRRIGATING)) {
            val irrigatingTiles = getIrrigationPlantationTiles()
            val irrigationPlantationClone = irrigatingTiles.toMutableList()
            val irrigationAll = irrigationPlantationClone.union(getIrrigationFieldTiles()).toMutableList()
            for (tile in irrigatingTiles) {
                if (!irrigationPlantationClone.contains(tile)) continue
                machine.performAction(
                    ActionType.IRRIGATING, tile.plant!!,
                    Pair(tile, irrigationAll), this,
                    Pair(e.tick, WEEKDAYS)
                )
            }
        }
    }

    private fun moveMachineIrrigationField(e: Environment, machine: Machine) {
        val availableActions = machine.availableActions
        if (availableActions.contains(ActionType.IRRIGATING)) {
            val irrigatingTiles = getIrrigationFieldTiles()
            val irrigationFieldClone = irrigatingTiles.toMutableList()
            val irrigationAll = irrigationFieldClone.union(getIrrigationPlantationTiles()).toMutableList()
            for (tile in irrigatingTiles) {
                if (!irrigationFieldClone.contains(tile)) continue
                machine.performAction(
                    ActionType.IRRIGATING, tile.plant!!,
                    Pair(tile, irrigationAll), this,
                    Pair(e.tick, WEEKDAYS)
                )
            }
        }
    }

    private fun moveMachineMowing(e: Environment, machine: Machine) {
        val availableActions = machine.availableActions
        if (availableActions.contains(ActionType.MOWING)) {
            val mowingTiles = getMowingPlantationTiles(e.tick)
            val mowingClone = mowingTiles.toMutableList()
            for (tile in mowingTiles) {
                if (!mowingClone.contains(tile)) continue
                machine.performAction(
                    ActionType.MOWING,
                    tile.plant!!,
                    Pair(tile, mowingClone),
                    this,
                    Pair(e.tick, WEEKDAYS)
                )
            }
        }
    }

    private fun moveMachineHarvestingPlantationTiles(e: Environment, availableMachines: MutableList<Machine>) {
        //Harvesting PlantationTiles
        val harvestablePlantationTiles = getHarvestablePlantationTiles(e.tick)
        val harvestableTileClone = harvestablePlantationTiles.toMutableList()
        for (tile in harvestablePlantationTiles) {
            if (harvestableTileClone.contains(tile)) continue
            val machine =
                chooseMachine(ActionType.HARVESTING, availableMachines, tile.plant?.plantType!!, tile)
            machine?.performAction(
                ActionType.HARVESTING,
                tile.plant!!,
                Pair(tile, harvestableTileClone),
                this,
                Pair(e.tick, WEEKDAYS)
            )
        }
    }

    private fun moveMachineHarvestingFieldTiles(e: Environment, availableMachines: MutableList<Machine>) {
        val harvestableFieldTiles = getHarvestableFieldTiles(e.tick)
        val harvestableClone = getHarvestableFieldTiles(e.tick).toMutableList()
        for (tile in harvestableFieldTiles) {
            if (!harvestableClone.contains(tile)) continue
            val machine =
                chooseMachine(ActionType.HARVESTING, availableMachines, tile.plant?.plantType!!, tile)

            machine?.performAction(
                ActionType.HARVESTING,
                tile.plant!!,
                Pair(tile, harvestableClone),
                this,
                Pair(e.tick, WEEKDAYS)
            )
        }
    }

    private fun moveMachinesCuttingPlantationTiles(e: Environment, availableMachines: MutableList<Machine>) {
        //Cutting Plantation Tiles
        val cuttablePlantationTiles = getCuttablePlantationTiles(e.tick)
        val cuttableClone = cuttablePlantationTiles.toMutableList()
        for (tile in cuttablePlantationTiles) {
            if (!cuttableClone.contains(tile)) continue
            val machine =
                chooseMachine(ActionType.CUTTING, availableMachines, tile.plant?.plantType!!, tile)
            machine?.performAction(
                ActionType.CUTTING,
                tile.plant!!,
                Pair(tile, cuttableClone),
                this,
                Pair(e.tick, WEEKDAYS)
            )
        }
    }

    fun tick(e: Environment) {
        return moveMachines(e)
    }

    fun getOwnedTiles(): List<Tile> {
        return ownedTiles
    }

    fun registerOwnedTile(tile: Tile) {
        ownedTiles.add(tile)
    }

    fun registerOwnedMachine(machine: Machine) {
        ownedMachines.add(machine)
    }

    fun getTotalRecordedHarvest(plant: PlantType): Int {
        return recordedHarvest[plant] ?: 0
    }

    fun addSowingPlan(sowingPlan: SowingPlan) {
        consideredSowingPlans.add(sowingPlan)
    }

    fun updateRecordedHarvest(plant: PlantType, amount: Int) {
        if (recordedHarvest.contains(plant))
            recordedHarvest[plant] = amount
        else
            recordedHarvest[plant]?.plus(amount)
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
            compareBy<SowingPlan> { it.simulationTick }.thenBy { it.id })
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
            val fieldTile = tile as FieldTile  // tiles in the plan must be fields
            if (fieldTile.canSow(tick)) {
                sowableTiles.add(fieldTile as Tile)
            }
        }
        sowableTiles.sortBy { it.id }
        return sowableTiles
    }

    private fun chooseMachine(
        action: ActionType,
        availableMachines: MutableList<Machine>,
        plant: PlantType,
        tile: Tile
    ): Machine? {
        for (machine in availableMachines) {
            if (machine.availableActions.contains(action) &&
                machine.availablePlantTypes.contains(plant) &&
                BFS.isReachable(machine.location, tile)
            ) {
                return machine
            }
        }
        return null
    }

    /**
     * given and action and tick return the list of plantation tiles that the action can be done (sorted by id)
     * (doesn't work with IRRIGATION)
     */
    private fun getActionPlantationTiles(action: ActionType, tick: Tick): MutableList<Tile> {
        val ownedTiles = getOwnedTiles()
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
        val ownedTiles = getOwnedTiles()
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

    /**
     * return the list of tiles that have a plant that can be harvested now (sorted by id)
     */
    private fun getHarvestablePlantationTiles(tick: Tick): MutableList<Tile> {
        return getActionPlantationTiles(ActionType.HARVESTING, tick)
    }

    /**
     * return the list of field tiles that can be harvested now (sorted by id)
     */
    private fun getHarvestableFieldTiles(tick: Tick): MutableList<Tile> {
        return getActionFieldTiles(ActionType.HARVESTING, tick)
    }

    private fun getCuttablePlantationTiles(tick: Tick): MutableList<Tile> {
        return getActionPlantationTiles(ActionType.CUTTING, tick)
    }

    private fun getIrrigationPlantationTiles(): MutableList<Tile> {
        val ownedTiles = getOwnedTiles()
        // get all the plantation Tiles
        val plantationTiles: List<PlantationTile> = ownedTiles
            .filter { it is PlantationTile }
            .map { it as PlantationTile }

        val result: MutableList<PlantationTile> = mutableListOf()
        for (tile in plantationTiles) {
            val plant = tile.plant
            val moisture = tile.moisture!!  // moisture for plantationTiles mustn't be null
            // if the tile has a plant and the plant needs more water
            if (plant != null && plant.moistureRequired > moisture) {
                result.add(tile)
            }
        }
        return result.sortedBy { it.id }.toMutableList()
    }

    private fun getIrrigationFieldTiles(): MutableList<Tile> {
        val ownedTiles = getOwnedTiles()
        // get all field tiles
        val fieldTile: List<FieldTile> = ownedTiles
            .filter { it is FieldTile }
            .map { it as FieldTile }

        val result: MutableList<FieldTile> = mutableListOf()
        for (tile in fieldTile) {
            val plant = tile.plant
            val moisture = tile.moisture!!  // moisture for FieldTile mustn't be null
            // if the tile has a plant and the plant needs more water
            if (plant != null && plant.moistureRequired > moisture) {
                result.add(tile)
            }
        }
        return result.sortedBy { it.id }.toMutableList()

    }

    /**
     * return the list of fields that weeding action can be performed
     */
    private fun getWeedingFieldTiles(tick: Tick): MutableList<Tile> {
        return getActionFieldTiles(ActionType.WEEDING, tick)
    }

    /**
     * return the list of plantation tiles that mowing can be performed
     */
    private fun getMowingPlantationTiles(tick: Tick): MutableList<Tile> {
        return getActionPlantationTiles(ActionType.MOWING, tick)
    }

}
