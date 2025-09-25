package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * checks Machine functionality
 */
class ParserTest : ExampleSystemTestExtension() {
    override val name = "Parser test"
    override val description =
        "Tests parser, if it validates correctly"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Small_Scenario_Parser_testing/farms.json"
    override val scenario = "Small_Scenario_Parser_testing/scenario.json"
    override val map = "Small_Scenario_Parser_testing/mymap.json"

    override val logLevel = "INFO"
    override val maxTicks = 1
    override val startYearTick = 13

    override suspend fun run() {
        assertNextLine("[INFO] Initialization Info: mymap.json successfully parsed and validated.")

        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 1115370 g of APPLE.")
    }
}
