package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * checks Machine functionality
 */
class MyCityV2 : ExampleSystemTestExtension() {
    override val name = "My City V2"
    override val description =
        "validation test if we can have a city expansion on tile adjooining forest"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "MyCity/farms2.json"
    override val scenario = "MyCity/scenario2.json"
    override val map = "MyCity/map2.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 1

    override suspend fun run() {
assertNextLine("[IMPORTANT] Initialization Info: scenario2.json is invalid.")
    }
}
