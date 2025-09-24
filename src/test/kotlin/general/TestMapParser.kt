package general

import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.parser.MapParser
import de.unisaarland.cs.se.selab.simulation.Environment
import org.junit.jupiter.api.Assertions.assertTrue
import kotlin.test.Test

private inline fun <T> withCapturedLogs(block: () -> T): Pair<String, T> {
    val logger = Logger.getInstance()
    val oldOut = logger.output
    val sw = java.io.StringWriter()
    val pw = java.io.PrintWriter(sw, true)
    logger.output = pw
    return try {
        val result = block()
        pw.flush()
        sw.toString() to result
    } finally {
        // restore original writer so other tests aren’t affected
        logger.output = oldOut
    }
}

private fun assertMapInvalid(path: String, vararg expects: String) {
    val (logs, _) = withCapturedLogs {
        val env = Environment()
        try { MapParser(path).parse(env) } catch (_: Throwable) { /* parser may also throw; we still assert logs */ }
    }
    assertTrue(
        logs.contains("invalid", ignoreCase = true) || logs.contains("[IMPORTANT]"),
        "Expected INVALID but got logs:\n$logs"
    )
    expects.forEach { snippet ->
        assertTrue(
            logs.contains(snippet, ignoreCase = true),
            "Expected logs to contain '$snippet' for $path.\nLogs:\n$logs"
        )
    }
}

class TestMapParser {
    @Test
    fun `Farmstead tile as Octagonal`() {
        assertMapInvalid("src/systemtest/resources/Small_Scenario_Parser_testing/map.json")
    }

    @Test
    fun `Farmstead tile bad coordinates`() {
        assertMapInvalid("src/systemtest/resources/Small_Scenario_Parser_testing/map2.json")
    }

    @Test
    fun `Farmstead tile adjoining a MeadowTile`() {
        assertMapInvalid("src/systemtest/resources/Small_Scenario_Parser_testing/map3.json")
    }

    @Test
    fun `Field Tile as Square`() {
        assertMapInvalid("src/systemtest/resources/Small_Scenario_Parser_testing/map4.json")
    }

    @Test
    fun `duplicate Coordinates`() {
        assertMapInvalid("src/systemtest/resources/Small_Scenario_Parser_testing/map5.json")
    }

    @Test
    fun `square on even even`() {
        assertMapInvalid("src/systemtest/resources/Small_Scenario_Parser_testing/map6.json")
    }

    @Test
    fun `missing properties`() {
        assertMapInvalid("src/systemtest/resources/Small_Scenario_Parser_testing/map7.json")
    }

    @Test
    fun `invalid plant in possiblePlant`() {
        assertMapInvalid("src/systemtest/resources/Small_Scenario_Parser_testing/map8.json")
    }

    @Test
    fun `capacity 0 fildTile`() {
        assertMapInvalid("src/systemtest/resources/Small_Scenario_Parser_testing/map9.json")
    }

    @Test
    fun `capacity 0 plantation Tile`() {
        assertMapInvalid("src/systemtest/resources/Small_Scenario_Parser_testing/map10.json")
    }

    @Test
    fun `Missing Shed Property in Farmstead`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map11.json")
        val environment = Environment()
        parser.parse(environment)

        // Log should be invalid
    }

    @Test
    fun `empty map`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map12.json")
        val environment = Environment()
        parser.parse(environment)

        // Log should be invalid
    }

    @Test
    fun `Invalid plant type for a Plantation`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map5.json")
        val environment = Environment()
        parser.parse(environment)

        // Log should be invalid
    }

    @Test
    fun `Village with airflow + wrong Farmstead placement`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map6.json")
        val environment = Environment()
        parser.parse(environment)

        // Log should be invalid since the Farmstead cannot adjoin Meadow tiles
    }

    @Test
    fun `Wrong plant types + missing required fields`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map7.json")
        val environment = Environment()
        parser.parse(environment)

        // Log should be invalid
    }
}
