package general

import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.parser.FarmParser
import de.unisaarland.cs.se.selab.parser.MapParser
import de.unisaarland.cs.se.selab.parser.ScenarioParser
import de.unisaarland.cs.se.selab.simulation.Environment
import java.io.PrintWriter
import java.io.StringWriter
import kotlin.test.Test
import kotlin.test.assertFalse

class TestScenarioParser {
    @Test
    fun `Cloud on Village Tile`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/villagetile.json")
        val environment = Environment()
        parser.parse(environment)

        val scenarioParser = ScenarioParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/Cloud_on_village_Tile_Scenario.json"
        )

        val result = scenarioParser.parse(environment)

        assertFalse(result, "Expected Cloud_on_village_Tile_Scenario.json to be invalid")
    }

    @Test
    fun `multiple clouds on same tile`() {
        val sw = StringWriter()
        val pw = PrintWriter(sw, true)
        Logger.getInstance().output = pw

        val environment = Environment()

        val scenarioPath =
            "src/systemtest/resources/Small_Scenario_Parser_testing/multiple_clouds_on_same_tile/scenario.json"

        val mapParser =
            MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/multiple_clouds_on_same_tile/map.json")
        mapParser.parse(environment)

        val farmParser =
            FarmParser("src/systemtest/resources/Small_Scenario_Parser_testing/multiple_clouds_on_same_tile/farms.json")
        farmParser.parse(environment, mapParser)

        val scenarioParser = ScenarioParser(scenarioPath)
        scenarioParser.parse(environment)

        val logs = sw.toString()
        assert(logs.contains("[IMPORTANT] Initialization Info: $scenarioPath is invalid."))
    }

    @Test
    fun `incidents with same id`() {
        val parser = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestScenarioParserJsonFiles/streets_map.json"
        )
        val environment = Environment()
        parser.parse(environment)

        val scenarioParser = ScenarioParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestScenarioParserJsonFiles/scenario_street.json"
        )

        val result = scenarioParser.parse(environment)

        assertFalse(result, "Expected scenario_street.json to be invalid")
    }

    @Test
    fun `multiple city expansion`() {
        val parser = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestScenarioParserJsonFiles/streets_map.json"
        )
        val environment = Environment()
        parser.parse(environment)

        val scenarioParser = ScenarioParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestScenarioParserJsonFiles/scenario.json"
        )

        val result = scenarioParser.parse(environment)

        assertFalse(result, "Expected scenario.json to be invalid")
    }

    @Test
    fun `scenario validation test`() {
        val sw = StringWriter()
        val pw = PrintWriter(sw, true)
        Logger.getInstance().output = pw

        val environment = Environment()

        val scenarioPath =
            "src/systemtest/resources/Small_Scenario_Parser_testing/multiple_clouds_on_same_tile/scenario.json"

        val mapParser =
            MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/multiple_clouds_on_same_tile/map.json")
        mapParser.parse(environment)

        val farmParser =
            FarmParser("src/systemtest/resources/Small_Scenario_Parser_testing/multiple_clouds_on_same_tile/farms.json")
        farmParser.parse(environment, mapParser)

        val scenarioParser = ScenarioParser(scenarioPath)
        scenarioParser.parse(environment)

        val logs = sw.toString()
        assert(logs.contains("[IMPORTANT] Initialization Info: $scenarioPath is invalid."))
    }
}
