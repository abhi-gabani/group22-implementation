package general

import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BasicTileProperties
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.TileShape
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Tests the clouds behaviour
 */
class CloudDissipate {

    /**
     * this test should not pass, it's passing now, after 4 ticks, not 3
     */
    @Test
    fun test_cloud_dissipate_() {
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

        val cloud = Cloud(tile1, 3, 5000, 1, 0)
        env.addCloud(cloud)

        cloud.tick(env)
        cloud.tick(env)

        assertEquals(false, cloud.isDissipated, "Cloud should be there")
        cloud.tick(env)
        assertEquals(false, cloud.isDissipated, "Cloud should not be there")
        cloud.tick(env)
        assertEquals(true, cloud.isDissipated, "Cloud be not there")
    }
}
