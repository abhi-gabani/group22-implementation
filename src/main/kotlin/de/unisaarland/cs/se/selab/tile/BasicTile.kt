package de.unisaarland.cs.se.selab.tile

class BasicTile(private val p: BasicTileProperties, val type: BasicTileType, hasShed: Boolean) : Tile(
    p.id,
    p.coordinate,
    null,
    null,
    null,
    p.shape,
    hasShed
) {

}