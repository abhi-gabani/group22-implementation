package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Farm

class FieldTile (val b : BasicTileProperties,
                 plant: Plant?,  owner: Farm) : Tile (b.id, b.coordinate, airflow = null, capacity = null,
    plant, shape = TileShape.OCTAGON, hasShed = false) {

    var fallowUntilTick : Tick = Tick(0, 0, 0)

    val possiblePlants = mutableSetOf<PlantType>(PlantType.OAT, PlantType.POTATO, PlantType.WHEAT, PlantType.APPLE)

    fun canSow(tick : Tick) : Boolean {
        if (fallowUntilTick.simulationTick <= tick.simulationTick && plant == null)
            return true
        else
            return false

    }

    fun setFallowUntilTick(value : Int) : Unit{
        fallowUntilTick = Tick(Environment.tick.currentTick + 4,
            Environment.tick.simulationTick + 4,
        if (Environment.tick.currentYearTick == 24)
                            4
                        else
                            Environment.tick.currentYearTick + 4 )
    }
}