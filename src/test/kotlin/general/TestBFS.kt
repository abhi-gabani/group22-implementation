package general

import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileProperties
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.Direction
import de.unisaarland.cs.se.selab.tile.TileShape
import kotlin.test.Test

class TestBFS {
    @Test
    fun test() {
        // Create a simple straight-line map.
        val t1 =
            BasicTile(BasicTileProperties(1, Coordinate(0, 0), TileShape.SQUARE), BasicTileType.MEADOW, false, null)
        val t2 =
            BasicTile(BasicTileProperties(2, Coordinate(1, 0), TileShape.SQUARE), BasicTileType.MEADOW, false, null)
        val t3 =
            BasicTile(BasicTileProperties(3, Coordinate(2, 0), TileShape.SQUARE), BasicTileType.MEADOW, false, null)
        t1.neighbours[Direction.DEG_90] = t2
        t2.neighbours[Direction.DEG_270] = t1
        t2.neighbours[Direction.DEG_90] = t3
        t3.neighbours[Direction.DEG_270] = t2
        val reachable = de.unisaarland.cs.se.selab.tile.BFS.shortestPath(t1, t3)
        assert(reachable != null)
        assert(reachable!!.size == 3)
        assert(reachable[0] == t1)
        assert(reachable[1] == t2)
        assert(reachable[2] == t3)
    }
}
