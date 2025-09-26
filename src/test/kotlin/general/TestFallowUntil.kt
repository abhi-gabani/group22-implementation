package general

import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BasicTileProperties
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.Direction
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.TileShape
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class TestFallowUntil {

    @Test
    fun `Fallow until`() {
        val env = Environment()
        val tick = Tick(0, 0, 0)

        val possiblePlant = setOf(PlantType.WHEAT)
        val tile1 = FieldTile(
            BasicTileProperties(1, Coordinate(-1, -1), TileShape.SQUARE),
            possiblePlant,
            Direction.DEG_135,
            3000
        )

        env.tick = tick

        tile1.settingFallowUntilTick(tick)

        env.nextTick()
        assertFalse { tile1.canSow(env.tick) }
        env.nextTick()
        assertFalse { tile1.canSow(env.tick) }
        env.nextTick()
        assertFalse { tile1.canSow(env.tick) }
        env.nextTick()
        assertFalse { tile1.canSow(env.tick) }

        env.nextTick()
        assertTrue { tile1.canSow(env.tick) }
    }
}
