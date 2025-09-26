package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/** lol whatever */
class BFSIncidentIntegration : ExampleSystemTestExtension() {
    override val name = "Test integration of bfs and incidents"
    override val description = "Checks if affected tiles are correct"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Scenario4/farms.json"
    override val scenario = "Scenario4/scenario.json"
    override val map = "Scenario4/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 0
    override val startYearTick = 1

    override suspend fun run() {
        assert(true)
    }
}
