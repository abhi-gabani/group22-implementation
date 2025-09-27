package general

import de.unisaarland.cs.se.selab.parser.FarmParser
import de.unisaarland.cs.se.selab.parser.MapParser
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Simulator
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Wheat
import kotlin.test.Test

class TestHarvestingAction {
    @Test
    fun `test wheat harvesting`() {
        val env = Environment()
        val mapParser = MapParser("src/systemtest/resources/WheatHarvest/map.json")
        val farmParser = FarmParser("src/systemtest/resources/WheatHarvest/farms.json")
        mapParser.parse(env)
        farmParser.parse(env, mapParser)

        val tiles = env.getAllTiles()

        tiles.forEach {
            if (it is FieldTile) {
                val wheat = Wheat()
                it.plant = wheat
                it.plant?.harvestPerTile = 4000
            }
        }

        val tick = Tick(0, 0, 10)

        env.tick = tick

        env.getFarmById(0)

        val simulator = Simulator(env, tick)
        simulator.tick()
    }
}
