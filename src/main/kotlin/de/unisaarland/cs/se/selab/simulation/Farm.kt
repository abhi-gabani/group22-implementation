package de.unisaarland.cs.se.selab.simulation

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile

class Farm (
    val id : Int,
    private val name : String,
    ) {
    private val ownedTiles: MutableList<Tile> = mutableListOf()
    private val ownedMachines: MutableList<Machine> = mutableListOf()
    private val consideredSowingPlans: MutableList<SowingPlan> = mutableListOf()
    private val recordedHarvest: MutableMap<PlantType, Int> = mutableMapOf()

    private fun moveMachines(e : Environment) : Unit {
        var availableMachines = ownedMachines
        availableMachines.sortBy{it.id}

        //Sowing
        val plans = consideredSowingPlans.sortedWith(
            compareBy<SowingPlan> { it.simulationTick }.thenBy { it.id }
        )
        for (plan in plans ) {
            var sowableTiles = sowableTiles(plan, e.tick)
            sowableTiles.sortBy{ it.id }
            var plant = plan.plantType
            var machine = chooseMachine(ActionType.SOWING, availableMachines, plan.plantType)
            if (machine != null) {
              machine.performAction(ActionType.SOWING,
                  null,
                  Pair(sowableTiles.first(),
                      sowableTiles),
                  this,
                  Pair(e.tick, 14))
            }
        }

        //Harvesting PlantationTiles
        val harvestablePlantationTiles = getHarvestablePlantationTiles(e.tick)
        for (tile in harvestablePlantationTiles) {
            var machine =
                chooseMachine(ActionType.HARVESTING, availableMachines, tile.plant?.plantType!!)
            if (machine != null) {
                machine.performAction(
                    ActionType.HARVESTING,
                    tile.plant!!,
                    Pair(tile, harvestablePlantationTiles),
                    this,
                    Pair(e.tick, 14)
                )
            }
        }

        //Harvesting FieldTiles
        val harvestableFieldTiles = getHarvestableFieldTiles(e.tick)
        for (tile in harvestableFieldTiles) {
            var machine =
                chooseMachine(ActionType.HARVESTING, availableMachines, tile.plant?.plantType!!)
            if (machine != null) {
                machine.performAction(
                    ActionType.HARVESTING,
                    tile.plant!!,
                    Pair(tile, harvestableFieldTiles),
                    this,
                    Pair(e.tick, 14)
                )
            }
        }

        //Cutting Plantation Tiles
        val cuttablePlantationTiles = getCuttablePlantationTiles(e.tick)
        for (tile in cuttablePlantationTiles) {
            var machine =
                chooseMachine(ActionType.CUTTING, availableMachines, tile.plant?.plantType!!)
            if (machine != null) {
                machine.performAction(
                    ActionType.CUTTING,
                    tile.plant!!,
                    Pair(tile, cuttablePlantationTiles),
                    this,
                    Pair(e.tick, 14)
                )
            }
        }


    }


    fun tick(e : Environment) : Unit {
        return moveMachines(e)
    }

    fun getOwnedTiles() : List<Tile> {
        return ownedTiles
    }

    fun registerOwnedTiles(tile: Tile) : Unit {
        ownedTiles.add(tile)
    }

    fun registerOwnedMachine(machine : Machine) {
        ownedMachines.add(machine)
    }

    fun getTotalRecordedHarvest(plant : PlantType) : Int {
        return recordedHarvest[plant] ?: 0
    }

    fun addSowingPlan(sowingPlan: SowingPlan) : Unit {
        consideredSowingPlans.add(sowingPlan)
    }

    fun updateRecordedHarvest(plant: PlantType, amount : Int) : Unit {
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
    private fun getSowingPlans(tick : Tick) : MutableList<SowingPlan>  {
        // get the plans that can be done in this tick
        val availableSowingPlans = consideredSowingPlans.filter { it.simulationTick <= tick.simulationTick}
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
    private fun sowableTiles(plan : SowingPlan, tick: Tick) : MutableList<Tile> {
        val sowingTiles = plan.fieldTiles
        val sowableTiles: MutableList<Tile> = mutableListOf()
        for (tile in sowingTiles){
            val fieldTile = tile as FieldTile  // tiles in the plan must be fields
            if (fieldTile.canSow(tick)) {
                sowableTiles.add(fieldTile as Tile)
            }
        }
        sowableTiles.sortBy { it.id }
        return sowableTiles
    }

    private fun chooseMachine(action : ActionType,
                              availableMachines : MutableList<Machine>,
                              plant: PlantType) : Machine? {
        for (machine in availableMachines) {
            if (machine.availableActions.contains(action) && machine.availablePlantTypes.contains(plant)) {
                return machine
            }
        }
        return null
    }

    /**
     * given and action and tick return the list of plantation tiles that the action can be done (sorted by id)
     * (doesn't work with IRRIGATION)
     */
    private fun getActionPlantationTiles(action: ActionType, tick: Tick): MutableList<Tile>{
        val ownedTiles = getOwnedTiles()
        // get all the plantation Tiles
        val plantationTiles: List<PlantationTile> = ownedTiles
            .filter{ it is PlantationTile }
            .map{ it as PlantationTile }
        val result: MutableList<Tile> = mutableListOf()
        for (tile in plantationTiles) {
            val plant = tile.plant
            // if we can harvest the plant add the tile to the result
            // TODO: make sure permanently dead plantations are removed from tile.plant
            if (plant?.isActionRequired(action, tick) == true){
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
    private fun getActionFieldTiles(action: ActionType, tick: Tick): MutableList<Tile>{
        val ownedTiles = getOwnedTiles()
        // get all the field Tiles
        val fieldTiles: List<FieldTile> = ownedTiles
            .filter{ it is FieldTile }
            .map{ it as FieldTile }
        val result: MutableList<Tile> = mutableListOf()
        for (tile in fieldTiles) {
            val plant = tile.plant
            // if we can harvest the plant add the tile to the result
            if (plant?.isActionRequired(action, tick) == true){
                result.add(tile)
            }
        }
        result.sortedBy { it.id }
        return result
    }

    /**
     * return the list of tiles that have a plant that can be harvested now (sorted by id)
     */
    private fun getHarvestablePlantationTiles(tick : Tick) : MutableList<Tile> {
        return getActionPlantationTiles(ActionType.HARVESTING, tick)
    }

    /**
     * return the list of field tiles that can be harvested now (sorted by id)
     */
    private fun getHarvestableFieldTiles(tick : Tick) : MutableList<Tile> {
        return getActionFieldTiles(ActionType.HARVESTING, tick)
    }

    private fun getCuttablePlantationTiles(tick : Tick) : MutableList<Tile> {
        return getActionPlantationTiles(ActionType.CUTTING, tick)
    }

    private fun getIrrigationPlantationTiles(tick : Tick) : List<PlantationTile> {
        val ownedTiles = getOwnedTiles()
        // get all the plantation Tiles
        val plantationTiles: List<PlantationTile> = ownedTiles
            .filter{ it is PlantationTile }
            .map{ it as PlantationTile }

        val result: MutableList<PlantationTile> = mutableListOf()
        for (tile in plantationTiles){
            val plant = tile.plant
            val moisture = tile.moisture!!  // moisture for plantationTiles mustn't be null
            // if the tile has a plant and the plant needs more water
            if (plant != null && plant.moistureRequired!! > moisture){
                result.add(tile)
            }
        }
        return result.sortedBy { it.id }
    }

    private fun getIrrigationFieldTiles(tick : Tick) : List<FieldTile> {
        val ownedTiles = getOwnedTiles()
        // get all field tiles
        val fieldTile: List<FieldTile> = ownedTiles
            .filter{ it is FieldTile }
            .map { it as FieldTile }

        val result: MutableList<FieldTile> = mutableListOf()
        for (tile in fieldTile){
            val plant = tile.plant
            val moisture = tile.moisture!!  // moisture for FieldTile mustn't be null
            // if the tile has a plant and the plant needs more water
            if (plant != null && plant.moistureRequired!! > moisture){
                result.add(tile)
            }
        }
        return result.sortedBy { it.id }

    }

    /**
     * return the list of fields that weeding action can be performed
     */
    private fun getWeedingFieldTiles(tick : Tick) : MutableList<Tile> {
        return getActionFieldTiles(ActionType.WEEDING, tick)
    }

    /**
     * return the list of plantation tiles that mowing can be performed
     */
    private fun getMowingPlantationTiles(tick : Tick) : MutableList<Tile> {
        return getActionPlantationTiles(ActionType.MOWING, tick)
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Farm) return false
        return id == other.id
    }
}