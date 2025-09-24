package general

import de.unisaarland.cs.se.selab.parser.MapParser
import de.unisaarland.cs.se.selab.simulation.Environment
import kotlin.test.Test

class TestMapParser {
    @Test
    fun `Farmstead tile as Octagonal`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map.json")
        val environment = Environment()
        parser.parse(environment)

        // Log should be invalid since the Farmstead tile is Octagonal
    }

    @Test
    fun `Farmstead tile as Square`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map2.json")
        val environment = Environment()
        parser.parse(environment)

        // Log should be valid since the Farmstead tile is square
    }

    @Test
    fun `Farmstead tile adjoining a MeadowTile`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map3.json")
        val environment = Environment()
        parser.parse(environment)

        // Log should be invalid since the Farmstead cannot adjoin Meadow tiles
    }

    @Test
    fun `Field Tile as Square`() {
        val parser = MapParser("src/systemtest/resources/Small_Scenario_Parser_testing/map3.json")
        val environment = Environment()
        parser.parse(environment)

        // Log should be invalid since the Farmstead cannot adjoin Meadow tiles
    }
}
