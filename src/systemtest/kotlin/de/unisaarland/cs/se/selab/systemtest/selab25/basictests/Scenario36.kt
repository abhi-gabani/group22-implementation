package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * system test for scenario3
 */
class Scenario36 : ExampleSystemTestExtension() {
    override val name = "Scenario 36 test"
    override val description = "what's the problem with farm"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Scenario3/farms.json"
    override val scenario = "Scenario3/scenario.json"
    override val map = "Scenario3/map.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 8

    override suspend fun run() {
        assertNextLine("[IMPORTANT] Initialization Info: farms.json is invalid.")
    }
}
