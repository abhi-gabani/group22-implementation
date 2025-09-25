package general

import de.unisaarland.cs.se.selab.parser.MapParser
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BFS
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileProperties
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.Direction
import de.unisaarland.cs.se.selab.tile.TileShape
import kotlin.test.Test
import kotlin.test.assertEquals

class TestBFS {
    @Test
    fun testShortestPathStraightLine() {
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

    // create a map with one tile outside of the radius and test BFS.tilesInRadius
    @Test
    fun testTilesInRadiusCircular() {
        val tiles: MutableList<BasicTile> = mutableListOf()
        for (i in 0..7) {
            tiles.add(
                BasicTile(
                    BasicTileProperties(i + 1, Coordinate(i, 0), TileShape.SQUARE),
                    BasicTileType.MEADOW,
                    false,
                    null
                )
            )
        }
        for (i in 0..6) {
            tiles[i].neighbours[Direction.DEG_90] = tiles[i + 1]
            tiles[i + 1].neighbours[Direction.DEG_270] = tiles[i]
        }
        // Connect the last tile to the first to form a circle, just for fun.
        tiles[7].neighbours[Direction.DEG_90] = tiles[0]
        tiles[0].neighbours[Direction.DEG_270] = tiles[7]
        val inRadius = de.unisaarland.cs.se.selab.tile.BFS.tilesInRadius(tiles[0], 3)
        assert(inRadius.size == 7)
        assert(!inRadius.contains(tiles[4]))
    }

    @Test
    fun `Tile in radius for cloud creation`() {
        val env = Environment()
        val mapParser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/bfsMap.json")
        mapParser.parse(env)

        val centerTile = env.getTileById(9)
        val tileInRadius = BFS.tilesInRadius(centerTile!!, 1)
        val resultList = mutableListOf<Int>()
        for (tile in tileInRadius) {
            resultList.add(tile.basicProperties.id)
        }
        resultList.sort()
        assertEquals(mutableListOf(4, 6, 7, 9, 10, 11, 12), resultList, "Tile in Radius")
    }
}
