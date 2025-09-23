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
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE), BasicTileType.ROAD, false, Direction.DEG_135
        )
        env.addTile(tile1)

        val cloud = Cloud(tile1, -1, 5000, 1, 0)
        env.addCloud(cloud)

        cloud.tick(env)
        
        assertEquals(0, cloud.amount, "Cloud should dissipate after raining out completely")
        assertEquals(mutableListOf<Cloud>(), env.clouds, "Cloud should be removed from Environment")

    }

    @Test
    fun test_cloud_no_rain_road() {
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE), BasicTileType.ROAD, false, Direction.DEG_135
        )
        env.addTile(tile1)

        val cloud = Cloud(tile1, -1, 4500, 1, 0)
        env.addCloud(cloud)

        cloud.tick(env)
        assertEquals(4500, cloud.amount, "Cloud cannot rain(4500L)")

    }

    @Test
    fun test_cloud_rain_Meadow() {
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE), BasicTileType.MEADOW, false, Direction.DEG_135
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
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.OCTAGON), possiblePlant, Direction.DEG_135, 3000
        )
        env.addTile(tile1)
        val moisture = tile1.moisture
        println("Moisture on the tile: $moisture")
        val cloud = Cloud(tile1, -1, 5000, 1, 0)
        env.addCloud(cloud)
        /** CHECK THIS TEST AGAIN SINCE THE CLOUD SHOULD NOT LOG THE RAIN IN THIS CASE */
        cloud.tick(env)
        assertEquals(5000, cloud.amount, "Cloud does not rain since moisture is max")

    }

    @Test
    fun test_cloud_rain_field_tiles2() {
        val env = Environment()
        val possiblePlant = setOf(PlantType.WHEAT)
        val tile1 = FieldTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.OCTAGON), possiblePlant, Direction.DEG_135, 3000
        )
        tile1.moisture = 1300
        env.addTile(tile1)
        val moisture = tile1.moisture
        println("Moisture on the tile: $moisture")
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
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE), Apple(), null, 1000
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
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE), Apple(), null, 10000
        )
        tile1.moisture = 2000
        env.addTile(tile1)

        val cloud = Cloud(tile1, -1, 5500, 1, 0)
        env.addCloud(cloud)
        val moisture = tile1.moisture
        println("Moisture on the tile: $moisture")
        cloud.tick(env)
        assertEquals(0, cloud.amount, "Cloud should dissipate")

    }

    @Test
    fun test_cloud_rain_field_tiles_dissipate() {
        val env = Environment()
        val possiblePlant = setOf(PlantType.WHEAT)
        val tile1 = FieldTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.OCTAGON), possiblePlant, Direction.DEG_135, 9000
        )
        tile1.moisture = 2000
        env.addTile(tile1)
        val moisture = tile1.moisture
        println("Moisture on the tile: $moisture")
        val cloud = Cloud(tile1, -1, 5000, 1, 0)
        env.addCloud(cloud)

        cloud.tick(env)
        assertEquals(0, cloud.amount, "Cloud should dissipate")
        assertEquals(7000, tile1.moisture, "Increased Moisture")
    }
}