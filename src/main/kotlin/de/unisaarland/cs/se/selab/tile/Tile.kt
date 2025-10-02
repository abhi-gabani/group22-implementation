package de.unisaarland.cs.se.selab.tile

import kotlin.math.max
import kotlin.math.min

/**
 * Abstract class for Tile, has basic functions for simulation
 */
open class Tile(
    val basicProperties: BasicTileProperties,
    var airflow: Direction?,
    val capacity: Int?,
    var plant: Plant?,
    val hasShed: Boolean,
) {
    val id = basicProperties.id
    val coordinate = basicProperties.coordinate
    val neighbours: HashMap<Direction, Tile> = HashMap()
    var moisture: Int? = capacity
    var sunlight: Int? = null

    /**
     * This is needed for the parser only. Please don't touch.
     */
    var becomesVillageInTick: Int? = null

    /**
     * @param direction
     * @return gets neighbour tile in that direction if available
     * helper function for getNeighbours
     */
    fun getNeighbour(direction: Direction): Tile? {
        return neighbours.getOrDefault(direction, null)
    }

    /**
     * @param
     * @return gets list of all neighbours
     */
    fun getNeighboursAsList(): List<Tile> {
        return neighbours.values.toList()
    }

    /**
     * @param
     * @return get Hashmap of the neighbours
     */
    fun getNeighboursHashMap(): HashMap<Direction, Tile> {
        return neighbours
    }

    /**
     * @param newNeighbours: newNeighbours
     * assign the Neighbours to new Tile created in City expansion
     */
    fun setNeighbours(newNeighbours: Map<Direction, Tile>) {
        neighbours.putAll(newNeighbours)
    }

    /**
     * @param direction: Direction
     * assign a single Neighbour to the Tile
     */
    fun setNeighbour(direction: Direction, tile: Tile) {
        neighbours[direction] = tile
    }

    /**
     * @param diff : difference, that should be deducted
     * reduces the moisture of tile, given the difference
     */
    fun reduceMoisture(diff: Int) {
        if (moisture != null) {
            moisture = max(requireNotNull(moisture) - diff, 0)
        }
    }

    /**
     * @param diff : difference, that should be added
     * increases the moisture of tile, given the difference
     */
    fun increaseMoisture(diff: Int) {
        if (moisture != null) {
            moisture = min(requireNotNull(moisture) + diff, requireNotNull(this.capacity))
        }
    }

    /**
     * @param diff : difference, that should be deducted
     * reduces the Sunlight of tile, given the difference
     */
    fun reduceSunlight(diff: Int) {
        if (sunlight != null) {
            sunlight = max(requireNotNull(sunlight) - diff, 0)
        }
    }

    /**
     * @param month : current month
     * resets the Sunlight of tile, to the sunlight of the given month
     */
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
