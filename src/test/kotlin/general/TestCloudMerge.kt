package general

import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileProperties
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.Direction
import de.unisaarland.cs.se.selab.tile.TileShape
import kotlin.test.Test
import kotlin.test.assertEquals

class TestCloudMerge {
    @Test
    fun test_cloud_merge_basic() {
        Cloud.maxId = 0
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.ROAD,
            false,
            Direction.DEG_135
        )
        env.addTile(tile1)

        val cloud1 = Cloud(tile1, -1, 5000, 1, 0)
        val cloud2 = Cloud(tile1, -1, 2000, 2, 0)
        env.addCloud(cloud1)
        env.addCloud(cloud2)

        cloud1.tryMerge(env)

        val newCloud = env.clouds.first()
        assertEquals(tile1, newCloud.location, "New cloud on the same tile")
        assertEquals(-1, newCloud.duration, "minimum duration of both clouds")
        assertEquals(7000, newCloud.amount, "sum of water in both clouds")
        assertEquals(3, newCloud.id, "new id = maxId + 1")
    }

    @Test
    fun test_cloud_merge_modified_properties() {
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.ROAD,
            false,
            Direction.DEG_135
        )
        env.addTile(tile1)

        val cloud = Cloud(tile1, 2, 400, 0, 5)
        val cloud2 = Cloud(tile1, 4, 2000, 7, 3)
        env.addCloud(cloud)
        env.addCloud(cloud2)

        cloud.tryMerge(env)

        val newCloud = env.clouds.first()
        assertEquals(tile1, newCloud.location, "New cloud on the same tile")
        assertEquals(2, newCloud.duration, "minimum duration of both clouds")
        assertEquals(2400, newCloud.amount, "sum of water in both clouds")
        assertEquals(8, newCloud.id, "new id = maxId + 1")
    }

    @Test
    fun test_cloud_no_merge() {
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.ROAD,
            false,
            Direction.DEG_135
        )
        val tile2 = BasicTile(
            BasicTileProperties(2, Coordinate(0, 0), TileShape.OCTAGON),
            BasicTileType.ROAD,
            false,
            Direction.DEG_135
        )
        env.addTile(tile1)
        env.addTile(tile2)

        val cloud = Cloud(tile1, 2, 400, 0, 5)
        val cloud2 = Cloud(tile2, 4, 2000, 7, 3)
        env.addCloud(cloud)
        env.addCloud(cloud2)

        cloud.tryMerge(env)
        assertEquals(tile1, cloud.location, "cloud on different adjacent tile dont merge")
    }

    @Test
    fun test_cloud_merge_unlimited_duration() {
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.ROAD,
            false,
            Direction.DEG_135
        )
        env.addTile(tile1)

        val cloud = Cloud(tile1, -1, 400, 0, 5)
        val cloud2 = Cloud(tile1, 4, 2000, 7, 3)
        env.addCloud(cloud)
        env.addCloud(cloud2)

        cloud.tryMerge(env)

        val newCloud = env.clouds.first()
        assertEquals(4, newCloud.duration, "minimum duration of both clouds")
    }
}
