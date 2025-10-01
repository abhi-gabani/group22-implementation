package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * system test for scenario3
 */
class FarmToScenario : ExampleSystemTestExtension() {
    override val name = "Map To Scenario"
    override val description = "cloud over a village tile"
    // farm with doesn't have all the tiles

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "FarmToMap/farms.json"
    override val scenario = "FarmToMap/scenario4.json"
    override val map = "FarmToMap/map3.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 8

    override suspend fun run() {
        assertNextLine("[IMPORTANT] Initialization Info: scenario4.json is invalid.")
    }
}
