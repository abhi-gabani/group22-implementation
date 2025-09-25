package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * checks Machine functionality
 */
class FarmParserTest : ExampleSystemTestExtension() {
    override val name = "Farm Parser"
    override val description =
        "Tests if a farmtead of farm can adjoin field or plantation tiles of other farm"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "FarmParser/farms_stead.json"
    override val scenario = "example/scenario.json"
    override val map = "FarmParser/farmstead.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 13

    override suspend fun run() {
        assertNextLine("[IMPORTANT] Initialization Info: farms_stead.json is invalid.")
    }
}
