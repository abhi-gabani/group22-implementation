package general

import de.unisaarland.cs.se.selab.parser.MapParser
import de.unisaarland.cs.se.selab.parser.ScenarioParser
import de.unisaarland.cs.se.selab.simulation.Environment
import kotlin.test.Test

class TestScenarioParser {
    @Test
    fun `Cloud on Village Tile`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/villagetile.json")
        val environment = Environment()
        parser.parse(environment)

        val scenarioParser = ScenarioParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/Cloud_on_village_Tile_Scenario.json"
        )

        scenarioParser.parse(environment)
        // Log should be invalid
    }
}
