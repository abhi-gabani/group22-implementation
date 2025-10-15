package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * checks Machine functionality
 */
class EmptyMap2 : ExampleSystemTestExtension() {
    override val name = "Empty Map 2"
    override val description =
        "Baby Shark doo doo doo doo doo doo"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Small_Scenario_Parser_testing/weird_farm.json"
    override val scenario = "Small_Scenario_Parser_testing/scenario.json"
    override val map = "Small_Scenario_Parser_testing/empty2.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 13

    override suspend fun run() {
        assertNextLine("[IMPORTANT] Initialization Info: empty2.json is invalid.")
    }
}
