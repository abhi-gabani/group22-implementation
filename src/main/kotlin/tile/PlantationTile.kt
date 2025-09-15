package net.iczelia.tile

class PlantationTile( id: Int,
                      coordinate: Coordinate,
                      airflow: Direction?,
                      capacity: Int?,
                      plant: Plant?,
                      ) : Tile (id, coordinate, airflow, capacity,
    plant, shape = TileShape.OCTAGON, hasShed = false) {
}