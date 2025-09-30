package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * checks Machine functionality
 */
class EmptyMap : ExampleSystemTestExtension() {
    override val name = "Empty Map"
    override val description =
        "Map contains a tile linked to a farm that doesn't exist in the farms JSON."

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Small_Scenario_Parser_testing/emptyfarms.json"
    override val scenario = "Small_Scenario_Parser_testing/scenario.json"
    override val map = "Small_Scenario_Parser_testing/empty.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 13

    override suspend fun run() {
        assertNextLine("[IMPORTANT] Initialization Info: emptyfarms.json is invalid.")
    }
}
