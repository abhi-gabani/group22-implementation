package de.unisaarland.cs.se.selab.tile

import kotlin.math.max
import kotlin.math.min

abstract class Tile(
    val basicProperties: BasicTileProperties,
    var airflow: Direction?,
    val capacity: Int?,
    var plant: Plant?,
    val hasShed: Boolean,
) {
    val id = basicProperties.id
    val coordinate = basicProperties.coordinate
    var neighbours: HashMap<Direction, Tile> = HashMap()
    var moisture: Int? = capacity
    var sunlight: Int? = null

    fun getNeighbour(direction: Direction): Tile? {
        return neighbours.getOrDefault(direction, null)
    }

    fun getNeighbours(): List<Tile> {
        return neighbours.values.toList()
    }

    fun reduceMoisture(diff: Int) {
        if (moisture != null) {
            moisture = max(moisture!! - diff, 0)
        }
    }

    fun increaseMoisture(diff: Int) {
        if (moisture != null) {
            moisture = min(moisture!! + diff, this.capacity!!)
        }
    }

    fun reduceSunlight(diff: Int) {
        if (sunlight != null) {
            sunlight = max(sunlight!! - diff, 0)
        }
    }

    fun resetSunlight(month: Month) {
        if (this is PlantationTile || this is FieldTile) {
            this.sunlight = month.sunlightHours
        }
    }

    // Equals: just check by id
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Tile) return false
        return id == other.id
    }

    // HashCode: ID
    override fun hashCode(): Int {
        return id
    }
}
