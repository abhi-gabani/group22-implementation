package net.iczelia.tile

import net.iczelia.simulation.Farm

class FieldTile (val b : BasicTileProperties,
                 plant: Plant?,  owner: Farm
) : Tile (b.id, b.coordinate, airflow = null, capacity = null,
    plant, shape = TileShape.OCTAGON, hasShed = false, owner = owner) {
    var fallowUntilTick : Tick = Tick(0, 0, 0)

    val possiblePlants = mutableSetOf<PlantType>(PlantType.OAT, PlantType.POTATO, PlantType.WHEAT, PlantType.APPLE)

    fun canSow(tick : Tick) : Boolean {
        TODO()
    }

    fun setFallowUntilTick(value : Int) : Unit{
        TODO()
    }
}