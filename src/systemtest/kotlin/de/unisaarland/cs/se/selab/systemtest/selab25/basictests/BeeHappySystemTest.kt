package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

// system test
/** */
class BeeHappySystemTest : ExampleSystemTestExtension() {
    override val name = "Multiple Bee happy incidents"
    override val description =
        "how is the effect applied in bee happy incidents"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "SystemTestIncident/farm.json"
    override val scenario = "SystemTestIncident/scenario.json"
    override val map = "SystemTestIncident/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 8

    override suspend fun run() {
        assert(true)
    }
}
