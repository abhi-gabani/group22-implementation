package general

import de.unisaarland.cs.se.selab.parser.MapParser
import de.unisaarland.cs.se.selab.simulation.Environment
import org.junit.jupiter.api.Assertions.assertFalse
import kotlin.test.Test
import kotlin.test.assertTrue

class TestMapParser {
    @Test
    fun `Farmstead tile as Octagonal`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map.json")
        val environment = Environment()
        val result = parser.parse(environment)

        assertFalse(result, "Expected map.json to be invalid")
    }

    @Test
    fun `Farmstead tile as Square`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map2.json")
        val environment = Environment()
        val result = parser.parse(environment)

        assertTrue(result, "Expected map2.json to be invalid")
    }

    @Test
    fun `Farmstead tile adjoining a MeadowTile`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map3.json")
        val environment = Environment()
        val result = parser.parse(environment)

        assertFalse(result, "Expected map3.json to be invalid")
    }

    @Test
    fun `Field Tile as Square`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map4.json")
        val environment = Environment()
        val result = parser.parse(environment)

        assertFalse(result, "Expected map4.json to be invalid")
    }

    @Test
    fun `Invalid plant type for a Plantation`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map5.json")
        val environment = Environment()
        val result = parser.parse(environment)

        assertFalse(result, "Expected map5.json to be invalid")
    }

    @Test
    fun `Village with airflow + wrong Farmstead placement`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map6.json")
        val environment = Environment()
        val result = parser.parse(environment)

        assertFalse(result, "Expected map6.json to be invalid")
    }

    @Test
    fun `Wrong plant types + missing required fields`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map7.json")
        val environment = Environment()
        val result = parser.parse(environment)

        assertFalse(result, "Expected map7.json to be invalid")
    }

    @Test
    fun `square direction zero`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map_square_direction_zero.json")
        val environment = Environment()
        val result = parser.parse(environment)

        assertFalse(result, "Expected map_square_direction_zero.json to be invalid")
    }
}
