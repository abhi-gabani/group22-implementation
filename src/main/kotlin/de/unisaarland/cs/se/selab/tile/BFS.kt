package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.MagicGobbler
import de.unisaarland.cs.se.selab.parser.DELTAS_OCTAGON
import de.unisaarland.cs.se.selab.parser.DELTAS_SQUARE
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Farm

/**
 * BFS algo
 */
object BFS {

    /**
     * computing the shortest path using bfs
     */
    fun shortestPath(start: Tile, goal: Tile): List<Tile>? {
        if (start == goal) return listOf(start)

        val visited = mutableSetOf(start)
        val parent = mutableMapOf<Tile, Tile?>()
        parent[start] = null
        val q: ArrayDeque<Tile> = ArrayDeque()
        q.addLast(start)

        while (q.isNotEmpty()) {
            val u = q.removeFirst()
            if (u == goal) break
            for (v in u.getNeighbours()) {
                if (v !in visited) {
                    visited.add(v)
                    parent[v] = u
                    q.addLast(v)
                }
            }
        }

        if (goal !in parent) return null
        val path = ArrayList<Tile>()
        var cur: Tile? = goal
        while (cur != null) {
            path.add(cur)
            cur = parent[cur]
        }
        path.reverse()
        return path
    }

    private fun incidentTilesInRadiusHelper(current: Set<Coordinate>): Set<Coordinate> {
        val new: MutableSet<Coordinate> = mutableSetOf()
        for (coordinate in current) {
            val map = if (coordinate.x % 2 == 0 && coordinate.y % 2 == 0) {
                DELTAS_OCTAGON
            } else {
                DELTAS_SQUARE
            }
            new.addAll(
                map.map {
                    Coordinate(it.first.first + coordinate.x, it.first.second + coordinate.y)
                }
            )

            new.add(coordinate)
        }
        return new
    }

    /** Disconnected maps */
    fun incidentTilesInRadius(e: Environment, center: Tile, radius: Int): List<Tile> {
        var tiles: Set<Coordinate> = setOf(center.coordinate)
        for (i in 1..radius) {
            MagicGobbler.gobble(i)
            tiles = incidentTilesInRadiusHelper(tiles)
        }
        return tiles.mapNotNull { e.getTileByCoordinate(it) }
    }

    /**
     * available tiles in a given radius
     */
    fun tilesInRadius(center: Tile, radius: Int): List<Tile> {
        val neighbours = center.neighbours.values.toList()
        val result = mutableSetOf<Tile>()
        result.add(center)
        val currentLayer = neighbours.toMutableList()
        for (r in 1..radius) {
            MagicGobbler.gobble(r)
            val nextLayer = mutableListOf<Tile>()
            for (tile in currentLayer) {
                if (tile !in result) {
                    result.add(tile)
                    nextLayer.addAll(tile.neighbours.values.filter { it !in result })
                }
            }
            currentLayer.clear()
            currentLayer.addAll(nextLayer)
        }
        return result.toList()
    }

    /**
     * if the intersection of two tiles isn't empty return true
     */
    fun hasOverlap(tiles1: List<Tile>, tiles2: List<Tile>): Boolean {
        val set1 = tiles1.toSet()
        for (tile in tiles2) {
            if (tile in set1) return true
        }
        return false
    }

    /**
     * compute the distance between two tiles
     */
    fun distance(tile1: Tile, tile2: Tile): Int {
        val path = shortestPath(tile1, tile2)
        return path?.size?.minus(1) ?: -1
    }

    /**
     * given a condition closest tile that satisfy that condition
     */
    fun closestTileSatisfying(start: Tile, condition: (Tile) -> Boolean): Tile? {
        if (condition(start)) return start

        val visited = mutableSetOf(start)
        val q: ArrayDeque<Tile> = ArrayDeque()
        q.addLast(start)

        while (q.isNotEmpty()) {
            val u = q.removeFirst()
            for (v in u.getNeighbours()) {
                if (v in visited) continue
                if (condition(v)) return v
                visited.add(v)
                q.addLast(v)
            }
        }
        return null
    }

    /**
     * General BFS reachability check.
     * @param start start tile
     * @param goal target tile
     * @param owningFarm optional farm whose tiles must be used
     * @param isBlocked function that defines if a tile should be considered blocked
     */
    private fun isReachableWithCondition(
        start: Tile,
        goal: Tile,
        owningFarm: Farm? = null,
        isBlocked: (Tile) -> Boolean
    ): Boolean {
        if (start == goal) return true

        val visited = hashSetOf(start)
        val q = ArrayDeque<Tile>().apply { add(start) }

        while (q.isNotEmpty()) {
            val u = q.removeFirst()
            for (v in u.getNeighbours()) {
                // single guard combining ownership and blocked checks

                // ownership only relevant for FIELD, PLANTATION and FARMSTEAD (spec 22:9)
                val ownershipRelevant = owningFarm != null && (v is FieldTile || v is PlantationTile || v.hasShed)
                if ((ownershipRelevant && !owningFarm.ownedTiles.contains(v)) || isBlocked(v)) {
                    continue
                } else if (v == goal) {
                    return true
                } else if (visited.add(v)) {
                    q.addLast(v)
                }
            }
        }
        return false
    }

    /**
     * return true if the tile can reach the goal (possibly using only the owning farm tile)
     */
    fun isReachable(start: Tile, goal: Tile, owningFarm: Farm? = null): Boolean =
        isReachableWithCondition(start, goal, owningFarm) { tile ->
            tile is BasicTile && tile.type == BasicTileType.FOREST
        }

    /**
     * return true if the tile can reach the goal by not passing any village (and possibly only using owning farm tiles)
     */
    fun isReachableWithoutVillageTile(start: Tile, goal: Tile, owningFarm: Farm? = null): Boolean =
        isReachableWithCondition(start, goal, owningFarm) { tile ->
            tile is BasicTile && (tile.type == BasicTileType.VILLAGE || tile.type == BasicTileType.FOREST)
        }
}
