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
    fun `test cloud rain meadow`() {
        // creating the setup
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.MEADOW,
            false,
            Direction.DEG_135
        )
        val cloud = Cloud(tile1, -1, 5000, 1, 0)

        // adding the cloud and tile to Environment
        env.addCloud(cloud)
        env.addTile(tile1)

        // calling the tick method on Cloud to see how the code handle the scenario
        cloud.tick(env)

        assertEquals(0, cloud.amount, "CLOUD TEST: Cloud should rain the whole amount")
        assertEquals(
            mutableListOf<Cloud>(),
            env.clouds,
            "CLOUD TEST: Cloud should not exist in the environment anymore"
        )
    }

    @Test
    fun `test cloud no rain road below threshold`() {
        // creating the setup
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.ROAD,
            false,
            Direction.DEG_135
        )
        val cloud = Cloud(tile1, -1, 4500, 1, 0)

        // adding the cloud and Tile to the Environment
        env.addCloud(cloud)
        env.addTile(tile1)

        // calling the tick method on Cloud to see how it handles the scenario
        cloud.tick(env)

        assertEquals(4500, cloud.amount, "Cloud cannot rain(4500L)")
    }

    @Test
    fun `test cloud rain Village`() {
        // creating the setup
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(1, 1), TileShape.SQUARE),
            BasicTileType.VILLAGE,
            false,
            null
        )
        val tile2 = BasicTile(
            BasicTileProperties(2, Coordinate(0, 0), TileShape.SQUARE),
            BasicTileType.ROAD,
            false,
            Direction.DEG_135
        )
        val cloud = Cloud(tile2, -1, 3000, 2, 0)

        // setting the village as neighbour of
        tile2.setNeighbour(Direction.DEG_135, tile1)

        // adding the cloud and tile to the Environment
        env.addCloud(cloud)
        env.addTile(tile1)
        env.addTile(tile2)

        // calling the Tick method of cloud to see how it is being handled
        cloud.tick(env)

        assertEquals(3000, cloud.amount, "ClOUD TEST: Cloud should not rain on a village")
        assertEquals(mutableListOf<Cloud>(), env.clouds, "ClOUD TEST: Cloud should not exist in the Environment")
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
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.VILLAGE,
            false,
            Direction.DEG_135
        )
        env.addTile(tile1)

        val cloud = Cloud(tile1, -1, 6000, 1, 0)
        env.addCloud(cloud)

        cloud.tick(env)
    }

    @Test
    fun test_cloud_rain_plantation() {
        val env = Environment()
        val tile1 = PlantationTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            Apple(),
            null,
            1000
        )
        tile1.moisture = 200
        env.addTile(tile1)

        val cloud = Cloud(tile1, -1, 6000, 1, 0)
        env.addCloud(cloud)

        cloud.tick(env)
        assertEquals(5200, cloud.amount, "difference should be rained")
    }

    @Test
    fun test_cloud_rain_plantation_dissipate() {
        val env = Environment()
        val tile1 = PlantationTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            Apple(),
            null,
            10000
        )
        tile1.moisture = 2000
        env.addTile(tile1)

        val cloud = Cloud(tile1, -1, 5500, 1, 0)
        env.addCloud(cloud)
        cloud.tick(env)
        assertEquals(0, cloud.amount, "Cloud should dissipate")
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
        assertEquals(0, cloud.amount, "Cloud should dissipate")
        assertEquals(7000, tile1.moisture, "Increased Moisture")
    }
}
