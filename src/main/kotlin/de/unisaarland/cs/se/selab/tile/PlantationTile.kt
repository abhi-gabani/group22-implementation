package de.unisaarland.cs.se.selab.tile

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

    fun isHarvestable(tick: Tick): Boolean {
        return tick.currentYearTick in plant!!.harvestWeeks
    }

    fun markDead() {
        permanentlyDead = true
    }
}
