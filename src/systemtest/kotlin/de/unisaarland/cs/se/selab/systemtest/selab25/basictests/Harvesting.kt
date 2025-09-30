package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * system test for scenario3
 */
class Harvesting : ExampleSystemTestExtension() {
    override val name = "Harvesting"
    override val description =
        "checking for every order for"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Harvesting/farm_sowingplan.json"
    override val scenario = "Harvesting/scenario.json"
    override val map = "Harvesting/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 25
    override val startYearTick = 1

    override suspend fun run() {
        assert(true)
    }
}
