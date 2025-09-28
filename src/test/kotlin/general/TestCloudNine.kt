package general

import de.unisaarland.cs.se.selab.parser.FarmParser
import de.unisaarland.cs.se.selab.parser.MapParser
import de.unisaarland.cs.se.selab.parser.ScenarioParser
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Simulator
import de.unisaarland.cs.se.selab.tile.Tick
import kotlin.test.Test
import kotlin.test.assertTrue

class TestCloudNine {

    @Test
    fun `cloud formation when no cloud new cloud id must be 0`() {
        val env = Environment()

        val mapParser = MapParser("src/systemtest/resources/cloudNineTestJsonFiles/map.json")
        val farmParser = FarmParser("src/systemtest/resources/cloudNineTestJsonFiles/farm.json")
        val scenarioParser = ScenarioParser("src/systemtest/resources/cloudNineTestJsonFiles/scenario.json")

        mapParser.parse(env)
        farmParser.parse(env, mapParser)
        scenarioParser.parse(env)

        val simulator = Simulator(env, Tick(0, 0, 8))
        simulator.run(2)

        assertTrue { env.clouds.first().id == 0 }
    }
}
