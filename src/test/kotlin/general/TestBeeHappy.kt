package general

import de.unisaarland.cs.se.selab.parser.FarmParser
import de.unisaarland.cs.se.selab.parser.MapParser
import de.unisaarland.cs.se.selab.parser.ScenarioParser
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Simulator
import de.unisaarland.cs.se.selab.tile.Tick
import kotlin.test.Test

class TestBeeHappy {
    @Test
    fun `test bee happy`() {
        val env = Environment()
        val mapParser = MapParser("src/systemtest/resources/BeeHappyIncident/map.json")
        val farmParser = FarmParser("src/systemtest/resources/BeeHappyIncident/farms.json")
        val scenarioParser = ScenarioParser("src/systemtest/resources/BeeHappyIncident/scenario.json")
        mapParser.parse(env)
        farmParser.parse(env, mapParser)
        scenarioParser.parse(env)

        val cherry = env.getTileById(150)

        cherry?.plant?.harvestPerTile = 4000

        val tick = Tick(0, 0, 10)

        // env.tick = tick

        // env.getFarmById(0)

        val simulator = Simulator(env, tick)
        simulator.run(1)
    }
}
