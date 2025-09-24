package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * checks Machine functionality
 */
class FarmsteadJoin : ExampleSystemTestExtension() {
    override val name = "Adjoin test: Farmstead"
    override val description =
        "Tests if a farmtead of farm can adjoin field or plantation tiles of other farm"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Small_Scenario_Parser_testing/farms_stead.json"
    override val scenario = "Small_Scenario_Parser_testing/scenario.json"
    override val map = "Small_Scenario_Parser_testing/farmstead.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 13

    override suspend fun run() {
        assertNextLine("[IMPORTANT] Initialization Info: farmstead.json is invalid.")
    }
}
