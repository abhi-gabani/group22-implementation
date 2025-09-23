package general

import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileProperties
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.Direction
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.TileShape
import kotlin.test.Test
import kotlin.test.assertEquals

class TestCloudMove {

    @Test
    fun test_cloud_move_no_airflow() {
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.ROAD,
            false,
            null
        )
        env.addTile(tile1)

        val cloud = Cloud(tile1, -1, 4000, 1, 0)
        env.addCloud(cloud)

        cloud.tick(env)

        assertEquals(tile1, cloud.location, "Cloud should stay on the tile if no airflow")
    }

    @Test
    fun test_cloud_move_no_airflow_but_rain() {
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.ROAD,
            false,
            null
        )
        env.addTile(tile1)

        val cloud = Cloud(tile1, -1, 5000, 1, 0)
        env.addCloud(cloud)

        cloud.tick(env) // calling tick since the tick method handle this scenario

        assertEquals(0, cloud.amount, "Cloud should rain the whole amount")
        assertEquals(mutableListOf<Cloud>(), env.clouds, "Cloud should be removed from Environment")
    }

    @Test
    fun test_cloud_move_no_airflow_but_rain_field_tile() {
        val env = Environment()
        val possiblePlant = setOf(PlantType.WHEAT)
        val tile1 = FieldTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.OCTAGON),
            possiblePlant,
            null,
            3000
        )
        tile1.moisture = 1200
        env.addTile(tile1)

        val cloud = Cloud(tile1, -1, 5000, 1, 0)
        env.addCloud(cloud)

        cloud.tick(env) // calling tick since the tick method handle this scenario
        assertEquals(3200, cloud.amount, "Cloud should rain to fill up the Moisture")
        assertEquals(tile1, cloud.location, "Cloud remain on the same Tile")
    }

    @Test
    fun test_cloud_on_tile_with_airflow() {
        val env = Environment()
        val possiblePlant = setOf(PlantType.WHEAT)
        val tile1 = FieldTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            possiblePlant,
            Direction.DEG_135,
            3000
        )
        val tile2 = FieldTile(
            BasicTileProperties(2, Coordinate(0, 0), TileShape.OCTAGON),
            possiblePlant,
            null,
            3000
        )

        tile1.setNeighbour(Direction.DEG_135, tile2)
        tile1.sunlight = 140
        env.addTile(tile1)
        env.addTile(tile2)

        val cloud = Cloud(tile1, -1, 5000, 1, 0)
        env.addCloud(cloud)

        cloud.tick(env) // calling tick since the tick method handle this scenario

        assertEquals(137, tile1.sunlight, "Cloud reduce the Sunlight from the Tile it traversed from")
        assertEquals(tile2, cloud.location, "Cloud moved on to another Tile")
    }
}
