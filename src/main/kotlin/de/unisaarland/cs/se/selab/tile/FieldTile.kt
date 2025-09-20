package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.simulation.Farm

class FieldTile(
    b: BasicTileProperties,
    val possiblePlants: Set<PlantType>,
    flow: Direction?,
    capacity: Int
) : Tile(
    b.id, b.coordinate, airflow = flow, capacity = capacity,
    null, shape = TileShape.OCTAGON, hasShed = false
) {

    var fallowUntilTick: Tick = Tick(0, 0, 0)

    // TODO add isSowTime
    fun canSow(tick: Tick): Boolean {
        return fallowUntilTick.simulationTick <= tick.simulationTick && plant == null

    }

    fun setFallowUntilTick(tick: Tick, value: Int): Unit {
        fallowUntilTick = Tick(
            tick.currentTick + 4,
            tick.simulationTick + 4,
            if (tick.currentYearTick == 24)
                4
            else
                tick.currentYearTick + 4
        )
    }
}