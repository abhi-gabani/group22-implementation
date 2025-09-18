package de.unisaarland.cs.se.selab.tile

class PlantationTile(
    val b: BasicTileProperties,
    capacity: Int?,
    plant: Plant?,
) : Tile(
    b.id, b.coordinate, airflow = null, capacity,
    plant, shape = TileShape.OCTAGON, hasShed = false
) {
    var permanentlyDead: Boolean = false

    fun isHarvestable(tick: Tick): Boolean {
        if (tick.currentYearTick in plant!!.harvestWeeks)
            return true else return false
    }

    fun markDead() {
        permanentlyDead = true
    }
}