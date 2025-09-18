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

    fun setFallowUntilTick(tick: Tick, value : Int) : Unit{
        fallowUntilTick = Tick(tick.currentTick + 4,
            tick.simulationTick + 4,
        if (tick.currentYearTick == 24)
                            4
                        else
                            tick.currentYearTick + 4 )
    }
}