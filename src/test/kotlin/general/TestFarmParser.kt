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

        val result = parser.parse(environment, parserMap)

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
        val result = parser.parse(environment, parserMap)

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
        val result = parser.parse(environment, parserMap)

        assertFalse(result, "Expected farm3.json to be invalid")
    }

    @Test
    fun `two Machine with same name`() {
        val parserMap = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map2.json"
        )
        val environment = Environment()
        parserMap.parse(environment)

        val parser = FarmParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm4.json"
        )
        val result = parser.parse(environment, parserMap)

        assertFalse(result, "Expected farm4.json to be invalid")
    }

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
        val result = parser.parse(environment, parserMap)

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
        val result = parser.parse(environment, parserMap)

        assertFalse(result, "Expected farm6.json to be invalid")
    }

    @Test
    fun `farm with no Farmstead Tile`() {
        val parserMap = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map3.json"
        )
        val environment = Environment()
        parserMap.parse(environment)

        val parser = FarmParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm7.json"
        )
        parser.parse(environment, parserMap)
    }

    @Test
    fun `farm with no machine`() {
        val parserMap = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map3.json"
        )
        val environment = Environment()
        parserMap.parse(environment)

        val parser = FarmParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm8.json"
        )
        parser.parse(environment, parserMap)
    }

    @Test
    fun `two farms with same ID`() {
        val parserMap = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map9.json"
        )
        val environment = Environment()
        parserMap.parse(environment)

        val parser = FarmParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm9.json"
        )
        val result = parser.parse(environment, parserMap)

        assertFalse(result, "Expected farm9.json to be invalid")
    }

    @Test
    fun `two farms with same tile`() {
        val parserMap = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map11.json"
        )
        val environment = Environment()
        parserMap.parse(environment)

        val parser = FarmParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm11.json"
        )
        val result = parser.parse(environment, parserMap)

        assertFalse(result, "Expected farm9.json to be invalid")
    }

    @Test
    fun `Machine on a Farmstead of different farm`() {
        val parserMap = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map12.json"
        )
        val environment = Environment()
        parserMap.parse(environment)

        val parser = FarmParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm12.json"
        )
        val result = parser.parse(environment, parserMap)

        assertFalse(result, "Expected farm9.json to be invalid")
    }

    @Test
    fun `Field tile own by two farms`() {
        val parserMap = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map13.json"
        )
        val environment = Environment()
        parserMap.parse(environment)

        val parser = FarmParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm13.json"
        )
        val result = parser.parse(environment, parserMap)

        assertFalse(result, "Expected farm9.json to be invalid")
    }

    @Test
    fun `Field tile own by non existing farms`() {
        val parserMap = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map14.json"
        )
        val environment = Environment()
        val map = parserMap.parse(environment)

        val parser = FarmParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm14.json"
        )
        val result = parser.parse(environment, parserMap)

        assertFalse(map, "Expected map14.json to be invalid")
    }

    @Test
    fun `farm Farmstead id is actually Field Tile`() {
        val parserMap = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map15.json"
        )
        val environment = Environment()
        val map = parserMap.parse(environment)

        val parser = FarmParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm15.json"
        )
        val result = parser.parse(environment, parserMap)

        assertFalse(result, "Expected map14.json to be invalid")
    }

    @Test
    fun `farm adjoining field of other farm`() {
        val parserMap = MapParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/map17.json"
        )
        val environment = Environment()
        val map = parserMap.parse(environment)

        val parser = FarmParser(
            "src/systemtest/resources/Small_Scenario_Parser_testing/TestFarmParserJsonFiles/farm17.json"
        )
        val result = parser.parse(environment, parserMap)

        assertFalse(map, "Expected map14.json to be invalid")
    }
}
