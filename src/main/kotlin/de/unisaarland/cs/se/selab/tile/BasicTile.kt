package de.unisaarland.cs.se.selab.tile

class BasicTile(p: BasicTileProperties, val type: BasicTileType, hasShed: Boolean, airFlow: Direction?) : Tile(
    p,
    airFlow,
    null,
    null,
    hasShed
)
