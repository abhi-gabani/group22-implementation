package de.unisaarland.cs.se.selab.simulation

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.Tile

abstract class FarmHandler {
    abstract val ownedTiles: MutableList<Tile>
    abstract val ownedMachines: MutableList<Machine>
    abstract val consideredSowingPlans: MutableList<SowingPlan>
    abstract val recordedHarvest: MutableMap<PlantType, Int>



}