package net.iczelia.tile

import kotlin.math.max
import kotlin.math.min

abstract class Tile(id: Int,
                    val coordinate: Coordinate,
                    var airflow: Direction?,
                    val capacity: Int?,
                    var plant: Plant?,
                    val shape: TileShape,
                    val possiblePlants: List<Plant>,
                    val hasShed: Boolean
    ) {
    var neighbours: Map<Direction, Tile> = HashMap()
    var moisture: Int? = capacity
    var sunlight: Int? = null;

    fun getNeighbour(direction: Direction): Tile? {
        return neighbours.getOrDefault(direction, null)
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

    fun reduceSunligh(diff: Int){
        if(sunlight != null){
            sunlight = max(sunlight!! - diff, 0)
        }
    }

    fun resetSunlight(month: Month) {
        val (_, _, sunlight) = month
        this.sunlight = sunlight
    }

    


}