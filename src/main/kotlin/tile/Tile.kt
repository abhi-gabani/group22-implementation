package net.iczelia.tile

import net.iczelia.simulation.Farm
import kotlin.math.max
import kotlin.math.min

abstract class Tile(val id: Int,
                    val coordinate: Coordinate,
                    var airflow: Direction?,
                    val capacity: Int?,
                    var plant: Plant?,
                    val shape: TileShape,
                    val hasShed: Boolean,
                    val owner: Farm
    ) {
    var neighbours: Map<Direction, Tile> = HashMap()
    var moisture: Int? = capacity
    var sunlight: Int? = null;

    fun getNeighbour(direction: Direction): Tile? {
        return neighbours.getOrDefault(direction, null)
    }

    fun getNeighbours(): List<Tile> {
        return neighbours.values.toList()
    }

    fun reduceMoisture(diff: Int){
        if(moisture != null)
            moisture = max(moisture!! - diff, 0)
    }

    fun increaseMoisture(diff: Int){
        if(moisture != null){
            moisture = min(moisture!! + diff, this.capacity!!)
        }
    }

    fun reduceSunlight(diff: Int){
        if(sunlight != null){
            sunlight = max(sunlight!! - diff, 0)
        }
    }

    fun resetSunlight(month: Month) {
        if (this.sunlight != null)
            this.sunlight = month.sunlightHours
    }

    // Equals: just check by id
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Tile) return false
        return id == other.id
    }
}