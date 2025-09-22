package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.simulation.Farm

class BFS {
    companion object {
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

        fun tilesInRadius(center: Tile, radius: Int): List<Tile> {
            val neighbours = center.neighbours.values.toList()
            val result = mutableSetOf<Tile>()
            result.add(center)
            var currentLayer = neighbours.toMutableList()
            for (r in 1..radius) {
                val nextLayer = mutableListOf<Tile>()
                for (tile in currentLayer) {
                    if (tile !in result) {
                        result.add(tile)
                        nextLayer.addAll(tile.neighbours.values.filter { it !in result })
                    }
                }
                currentLayer = nextLayer
            }
            return result.toList()
        }

        fun hasOverlap(tiles1: List<Tile>, tiles2: List<Tile>): Boolean {
            val set1 = tiles1.toSet()
            for (tile in tiles2) {
                if (tile in set1) return true
            }
            return false
        }

        fun distance(tile1: Tile, tile2: Tile): Int {
            val path = shortestPath(tile1, tile2)
            return path?.size?.minus(1) ?: -1
        }

        fun closestTileSatisfying(start: Tile, condition: (Tile) -> Boolean): Tile? {
            if (condition(start)) return start

            val visited = mutableSetOf(start)
            val q: ArrayDeque<Tile> = ArrayDeque()
            q.addLast(start)

            while (q.isNotEmpty()) {
                val u = q.removeFirst()
                for (v in u.getNeighbours()) {
                    if (v !in visited) {
                        if (condition(v)) return v
                        visited.add(v)
                        q.addLast(v)
                    }
                }
            }
            return null
        }

        fun isReachable(start: Tile, goal: Tile, owningFarm: Farm? = null): Boolean {
            if (start == goal) return true

            val visited = mutableSetOf(start)
            val q: ArrayDeque<Tile> = ArrayDeque()
            q.addLast(start)

            while (q.isNotEmpty()) {
                val u = q.removeFirst()
                for (v in u.getNeighbours()) {
                    if (owningFarm != null && !owningFarm.getOwnedTiles().contains(v)) continue
                    if (v is BasicTile && v.type == BasicTileType.FOREST) continue
                    if (v == goal) return true
                    if (v !in visited) {
                        visited.add(v)
                        q.addLast(v)
                    }
                }
            }
            return false
        }

        fun isReachableWithoutVillageTile(start: Tile, goal: Tile, owningFarm: Farm? = null): Boolean {
            if (start == goal) return true

            val visited = mutableSetOf(start)
            val q: ArrayDeque<Tile> = ArrayDeque()
            q.addLast(start)

            while (q.isNotEmpty()) {
                val u = q.removeFirst()
                for (v in u.getNeighbours()) {
                    if (owningFarm != null && !owningFarm.getOwnedTiles().contains(v)) continue
                    if (v is BasicTile && (v.type == BasicTileType.VILLAGE || v.type == BasicTileType.FOREST)) continue
                    if (v == goal) return true
                    if (v !in visited) {
                        visited.add(v)
                        q.addLast(v)
                    }
                }
            }
            return false
        }
    }
}
