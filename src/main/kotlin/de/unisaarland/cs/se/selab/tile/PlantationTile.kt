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
     * return true if the tile is harvestable
     */
    fun isHarvestable(tick: Tick): Boolean {
        return tick.currentYearTick in requireNotNull(plant).harvestWeeks
    }

    /**
     * set permanently dead to true
     */
    fun markDead() {
        permanentlyDead = true
    }
}
