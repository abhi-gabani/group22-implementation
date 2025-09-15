package net.iczelia.tile

import net.iczelia.simulation.Farm

class BasicTile (private val p: BasicTileProperties, val type: BasicTileType, hasShed: Boolean, owner: Farm): Tile(
    p.id,
    p.coordinate,
    null,
    null,
    null,
    p.shape,
    hasShed,
    owner
) {

}