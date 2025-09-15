package net.iczelia.tile

class FieldTile (val b : BasicTileProperties,
                 plant: Plant?,
) : Tile (b.id, b.coordinate, airflow = null, capacity = null,
    plant, shape = TileShape.OCTAGON, hasShed = false) {
    var fallowUntilTick : Tick = Tick(0, 0, 0)

    val possiblePlants = mutableSetOf<Plant>(PlantType.OAT, PlantType.POTATO, PlantType.WHEAT, PlantType.APPLE)


    fun canSow(tick : Tick) : Boolean {
        return
    }

    fun setFallowUntilTick(value : Int) : Unit{
        fallowUntilTick = value
    }
}