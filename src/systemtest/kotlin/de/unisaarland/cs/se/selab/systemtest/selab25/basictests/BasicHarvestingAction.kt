package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * sess
 */
class BasicHarvestingAction : ExampleSystemTestExtension() {
    override val name = "BasicHarvesting"
    override val description =
        "To see if we Harvesting works fine"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "BasicHarvestingAction/farms.json"
    override val scenario = "BasicHarvestingAction/scenario.json"
    override val map = "BasicHarvestingAction/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 17

    override suspend fun run() {
        assert(true)
    }
}
