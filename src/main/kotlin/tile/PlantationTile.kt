package net.iczelia.tile

class PlantationTile(val b : BasicTileProperties,
                     plant: Plant?,
                     ) : Tile (b.id, b.coordinate, airflow = null, capacity = null,
    plant, shape = TileShape.OCTAGON, hasShed = false) {
    var permanantlyDead: Boolean = false

    fun isHarvestable(tick : Tick) : Boolean {
        return
    }

    fun markdead(){
        permanantlyDead = true
    }
}