package general

import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.Apple
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileProperties
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.Direction
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.TileShape
import kotlin.test.Test
import kotlin.test.assertEquals

class TestRain {
    @Test
    fun test_cloud_rain_road() {
        // Creating the setup for test
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.ROAD,
            false,
            Direction.DEG_135
        )
        val cloud = Cloud(tile1, -1, 5000, 1, 0)

        // adding the cloud and tile to the Environment
        env.addTile(tile1)
        env.addCloud(cloud)

        // running the Tick method of on the cloud how it handles the Scenario
        cloud.tick(env)

        assertEquals(0, cloud.amount, "CLOUD TEST: Cloud should rain the whole amount")
        assertEquals(mutableListOf<Cloud>(), env.clouds, "CLOUD TEST: Cloud should not exist in the Environment")
    }

    @Test
    fun test_cloud_no_rain_road() {
        // Creating the setup for test
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.ROAD,
            false,
            Direction.DEG_135
        )
        val cloud = Cloud(tile1, -1, 4500, 1, 0)

        // adding the tile and cloud to the Environment
        env.addTile(tile1)
        env.addCloud(cloud)
        // calling the tick method on cloud
        cloud.tick(env)
        assertEquals(4500, cloud.amount, "ClOUD TEST: Cloud should not rain below threshold")
    }

    @Test
    fun test_cloud_rain_Meadow() {
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.MEADOW,
            false,
            Direction.DEG_135
        )
        env.addTile(tile1)

        val cloud = Cloud(tile1, -1, 6000, 1, 0)
        env.addCloud(cloud)

        cloud.tick(env)
        assertEquals(0, cloud.amount, "Cloud should dissipate after raining out completely")
    }

    @Test
    fun test_cloud_rain_field_tiles() {
        val env = Environment()
        val possiblePlant = setOf(PlantType.WHEAT)
        val tile1 = FieldTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.OCTAGON),
            possiblePlant,
            Direction.DEG_135,
            3000
        )
        env.addTile(tile1)
        val cloud = Cloud(tile1, -1, 5000, 1, 0)
        env.addCloud(cloud)
        cloud.tick(env)
        assertEquals(5000, cloud.amount, "Cloud does not rain since moisture is max")
    }

    @Test
    fun test_cloud_rain_field_tiles2() {
        val env = Environment()
        val possiblePlant = setOf(PlantType.WHEAT)
        val tile1 = FieldTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.OCTAGON),
            possiblePlant,
            Direction.DEG_135,
            3000
        )
        tile1.moisture = 1300
        env.addTile(tile1)
        val cloud = Cloud(tile1, -1, 5000, 1, 0)
        env.addCloud(cloud)

        cloud.tick(env)
        assertEquals(3300, cloud.amount, "water amount after rain")
    }

    @Test
    fun test_cloud_rain_Farmstead() {
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.FARMSTEAD,
            false,
            Direction.DEG_135
        )
        env.addTile(tile1)

        val cloud = Cloud(tile1, -1, 6000, 1, 0)
        env.addCloud(cloud)

        cloud.tick(env)
        assertEquals(0, cloud.amount, "Cloud should dissipate after raining out completely")
        assertEquals(mutableListOf<Cloud>(), env.clouds, "Cloud should be removed from Environment")
    }

    @Test
    fun test_cloud_rain_Village() {
        // create the setup
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.ROAD,
            false,
            Direction.DEG_135
        )
        val tile2 = BasicTile(
            BasicTileProperties(2, Coordinate(0, 0), TileShape.OCTAGON),
            BasicTileType.VILLAGE,
            false,
            null
        )
        val cloud = Cloud(tile1, -1, 3000, 1, 0)

        // adding the Tile and cloud to the Environment
        env.addTile(tile1)
        env.addTile(tile2)
        env.addCloud(cloud)

        tile1.setNeighbour(Direction.DEG_135, tile2)
        // calling the Tick method
        cloud.tick(env)

        assertEquals(mutableListOf<Cloud>(), env.clouds, "ClOUD TEST: Cloud should not exist in the Environment")
    }

    @Test
    fun test_cloud_rain_plantation() {
        // creating the Setup
        val env = Environment()
        val tile1 = PlantationTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            Apple(),
            null,
            1000
        )
        val cloud = Cloud(tile1, -1, 6000, 1, 0)

        // adding tile and cloud to the environment
        tile1.moisture = 200
        env.addTile(tile1)
        env.addCloud(cloud)
        // calling the tick method on the cloud
        cloud.tick(env)

        assertEquals(5200, cloud.amount, "CLOUD TEST: Cloud water after filling up the moisture")
    }

    @Test
    fun test_cloud_rain_plantation_dissipate() {
        // creating the setup for test
        val env = Environment()
        val tile1 = PlantationTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            Apple(),
            null,
            10000
        )
        val cloud = Cloud(tile1, -1, 5500, 1, 0)
        // setting the moisture
        tile1.moisture = 2000
        env.addTile(tile1)
        env.addCloud(cloud)

        // calling the Tick method
        cloud.tick(env)

        assertEquals(0, cloud.amount, "CLOUD TEST: Cloud should rain the whole amount")
        assertEquals(mutableListOf<Cloud>(), env.clouds, "ClOUD TEST: Cloud should not exist in the Environment")
    }

    @Test
    fun test_cloud_rain_field_tiles_dissipate() {
        val env = Environment()
        val possiblePlant = setOf(PlantType.WHEAT)
        val tile1 = FieldTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.OCTAGON),
            possiblePlant,
            Direction.DEG_135,
            9000
        )
        tile1.moisture = 2000
        env.addTile(tile1)
        val cloud = Cloud(tile1, -1, 5000, 1, 0)
        env.addCloud(cloud)

        cloud.tick(env)
        assertEquals(0, cloud.amount, "CLOUD TEST: Cloud should rain the whole amount")
        assertEquals(7000, tile1.moisture, "CLOUD TEST: Tile moisture after rain")
        assertEquals(mutableListOf<Cloud>(), env.clouds, "ClOUD TEST: Cloud should not exist in the Environment")
    }
}
