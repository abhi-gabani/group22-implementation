package net.iczelia.simulation

import net.iczelia.incident.Incident
import net.iczelia.tile.Coordinate
import net.iczelia.tile.Tick
import net.iczelia.tile.Tile

class Environment {
    val tiles: MutableMap<Coordinate, Tile> = HashMap()
    val farms: MutableList<Farm> = ArrayList()
    val clouds: MutableList<Farm> = ArrayList()
    val incident: MutableList<Incident> = ArrayList()
    var tick = Tick(0, 0, 0)


    fun getTileByCoordinate(c: Coordinate){

    }

    fun nextTick(){
        val yearTick = if (tick.currentYearTick == 24) 1 else tick.currentYearTick + 1
        tick = Tick(tick.simulationTick+1, tick.currentTick + 1, yearTick)
    }
}