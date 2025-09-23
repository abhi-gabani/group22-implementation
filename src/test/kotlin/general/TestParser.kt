package general

import de.unisaarland.cs.se.selab.parser.MapParser
import de.unisaarland.cs.se.selab.simulation.Environment
import kotlin.test.Test
import javax.swing.text.html.parser.Parser

class TestParser {
    @Test
    fun test() {
        val parser = MapParser("src/systemtest/resources/Scenario2/map.json")
        val environment = Environment()
        parser.parse(environment)

    }
}