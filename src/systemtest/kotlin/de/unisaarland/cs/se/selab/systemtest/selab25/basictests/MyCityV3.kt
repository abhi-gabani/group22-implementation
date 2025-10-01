package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * checks Machine functionality
 */
class MyCityV3 : ExampleSystemTestExtension() {
    override val name = "My City V3"
    override val description =
        "validation test if we can have a city expansion on tile adjooining village"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "MyCity/farms2.json"
    override val scenario = "MyCity/scenario3.json"
    override val map = "MyCity/map1.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 1

    override suspend fun run() {
        assertNextLine("[IMPORTANT] Initialization Info: scenario3.json is invalid.")
    }
}
