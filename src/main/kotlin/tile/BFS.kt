package net.iczelia.tile

import net.iczelia.simulation.Farm

class BFS {
    companion object {
        fun shortestPath(start: Tile, goal: Tile): List<Tile>? {
            return null
        }

        fun tilesInRadius(center: Tile, radius: Int): List<Tile> {
            return emptyList()
        }

        fun hasOverlap(tiles1: List<Tile>, tiles2: List<Tile>): Boolean {
            return false
        }

        fun distance(tile1: Tile, tile2: Tile): Int {
            return 0
        }

        fun closestTileSatisfying(start: Tile, condition: (Tile) -> Boolean): Tile? {
            return null
        }

        fun isReachable(start: Tile, goal: Tile, owningFarm: Farm? = null): Boolean {
            return false
        }

        fun isReachableWithoutVillageTile(start: Tile, goal: Tile, owningFarm: Farm? = null): Boolean {
            return false
        }
    }
}