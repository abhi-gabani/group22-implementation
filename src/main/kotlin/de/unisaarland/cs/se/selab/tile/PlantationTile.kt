package de.unisaarland.cs.se.selab.tile

/**
 * plantation tile
 */
class PlantationTile(
    b: BasicTileProperties,
    plant: Plant,
    airflow: Direction?,
    capacity: Int
) : Tile(
    b,
    airflow = airflow,
    capacity = capacity,
    plant,
    hasShed = false
) {
    var permanentlyDead: Boolean = false

    /**
     * set permanently dead to true
     */
    fun markDead() {
        permanentlyDead = true
    }
}
