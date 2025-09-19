package de.unisaarland.cs.se.selab.tile

class BasicTile(private val p: BasicTileProperties, val type: BasicTileType, hasShed: Boolean, airFlow: Direction?) : Tile(
    p.id,
    p.coordinate,
    airFlow,
    null,
    null,
    p.shape,
    hasShed
) {

}