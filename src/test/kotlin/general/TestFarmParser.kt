package general

import de.unisaarland.cs.se.selab.parser.FarmParser
import de.unisaarland.cs.se.selab.parser.MapParser
import de.unisaarland.cs.se.selab.simulation.Environment
import org.junit.jupiter.api.Assertions.assertFalse
import kotlin.test.Test

class TestFarmParser {
    @Test
    fun `Machine with empty actions`() {
        val parserMap = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map1.json"
        )
        val environment = Environment()
        parserMap.parse(environment)

        val parser = FarmParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm1.json"
        )

        val result = parser.parse(environment)

        assertFalse(result, "Expected farm1.json to be invalid")

        // Log should be invalid
    }

    @Test
    fun `Machine with zero duration`() {
        val parserMap = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map2.json"
        )
        val environment = Environment()
        parserMap.parse(environment)

        val parser = FarmParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm2.json"
        )
        val result = parser.parse(environment)

        assertFalse(result, "Expected farm2.json to be invalid")
    }

    @Test
    fun `two Machine with same id`() {
        val parserMap = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map2.json"
        )
        val environment = Environment()
        parserMap.parse(environment)

        val parser = FarmParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm3.json"
        )
        val result = parser.parse(environment)

        assertFalse(result, "Expected farm3.json to be invalid")
    }

//    @Test
//    fun `two Machine with same name`() {
//        val parserMap = MapParser(
//            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map2.json"
//        )
//        val environment = Environment()
//        parserMap.parse(environment)
//
//        val parser = FarmParser(
//            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm4.json"
//        )
//        val result = parser.parse(environment)
//
//        assertFalse(result, "Expected farm4.json to be invalid")
//    }

    @Test
    fun `Machine not  on Farmstead tile`() {
        val parserMap = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map2.json"
        )
        val environment = Environment()
        parserMap.parse(environment)

        val parser = FarmParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm5.json"
        )
        val result = parser.parse(environment)

        assertFalse(result, "Expected farm5.json to be invalid")
    }

    @Test
    fun `Machine on not existing tile`() {
        val parserMap = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map2.json"
        )
        val environment = Environment()
        parserMap.parse(environment)

        val parser = FarmParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm6.json"
        )
        val result = parser.parse(environment)

        assertFalse(result, "Expected farm6.json to be invalid")
    }

//    @Test
//    fun `two farms with same id`() {
//        val parserMap = MapParser(
//            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map3.json"
//        )
//        val environment = Environment()
//        parserMap.parse(environment)
//
//        val parser = FarmParser(
//            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm7.json"
//        )
//        parser.parse(environment)
//
//
//    }
}
