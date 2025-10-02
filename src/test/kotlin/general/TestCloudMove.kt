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
    fun `test cloud move no airflow`() {
        // creating the setup to check the cloud movement
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.ROAD,
            false,
            null
        )
        val cloud = Cloud(tile1, -1, 4000, 1, 0)

        // cloud and tile being added to the Environment
        env.addCloud(cloud)
        env.addTile(tile1)

        // running the Tick method on Cloud to see how it moves.
        cloud.tick(env)

        assertEquals(tile1, cloud.location, "CLOUD TEST: Cloud should stay on the tile without airflow")
    }

    @Test
    fun `Cloud on tile with no airflow but should rain`() {
        // setup creation
        val env = Environment()
        val tile1 = BasicTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.ROAD,
            false,
            null
        )
        val cloud = Cloud(tile1, -1, 5000, 1, 0)
        env.addTile(tile1)
        env.addCloud(cloud)

        // calling tick since the tick method handle this scenario
        cloud.tick(env)

        assertEquals(0, cloud.amount, "CLOUD TEST: Cloud should rain the whole amount on Road Tile")
        assertEquals(
            mutableListOf<Cloud>(),
            env.clouds,
            "ClOUD TEST: Cloud should not exist in the Environment anymore"
        )
    }

    @Test
    fun `test cloud move no airflow but rain field tile`() {
        // creating the setup
        val env = Environment()
        val possiblePlant = setOf(PlantType.WHEAT)
        val tile1 = FieldTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.OCTAGON),
            possiblePlant,
            null,
            3000
        )
        val cloud = Cloud(tile1, -1, 5000, 1, 0)
        // setting the moisture below capacity for the cloud to rain on Field Tile
        tile1.moisture = 1200

        // adding the cloud and tile to the Environment
        env.addCloud(cloud)
        env.addTile(tile1)

        // calling tick since the tick method handle this scenario
        cloud.tick(env)

        assertEquals(3200, cloud.amount, "CLOUD TEST: Cloud should rain to fill up the moisture")
        assertEquals(tile1, cloud.location, "CLOUD TEST: No Airflow on the tile so no cloud movement")
    }

    @Test
    fun `test cloud on tile with airflow`() {
        // Creating the setup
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
        val cloud = Cloud(tile1, -1, 5000, 1, 0)

        // setting the neighbours
        tile1.setNeighbour(Direction.DEG_135, tile2)
        tile1.sunlight = 140

        // adding the tiles and cloud to the Environment
        env.addTile(tile1)
        env.addTile(tile2)
        env.addCloud(cloud)

        // calling tick since the tick method handle this scenario
        cloud.tick(env)

        assertEquals(137, tile1.sunlight, "ClOUD TEST: Cloud should reduce the sunlight on the tile it traversed from")
        assertEquals(tile2, cloud.location, "ClOUD TEST: Cloud should move to the tile in the direction of airflow")
    }
}
