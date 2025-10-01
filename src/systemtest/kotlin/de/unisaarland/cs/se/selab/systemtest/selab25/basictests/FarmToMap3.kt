package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * system test for scenario3
 */
class FarmToMap3 : ExampleSystemTestExtension() {
    override val name = "Farm To Map3"
    override val description = "Terrraaaa null"
    // farm with doesn't have all the tiles

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "FarmToMap/farms4.json"
    override val scenario = "FarmToMap/scenario3.json"
    override val map = "FarmToMap/map4.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 8

    override suspend fun run() {
        assertNextLine("[IMPORTANT] Initialization Info: farms4.json is invalid.")
    }
}
