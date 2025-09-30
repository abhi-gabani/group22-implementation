package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * sess
 */
class BeeHappyPotato : ExampleSystemTestExtension() {
    override val name = "Bee happy Potato"
    override val description =
        "To see if we log the potato tile in affected tiles"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "BeeHappyPotato/farm.json"
    override val scenario = "BeeHappyPotato/scenario.json"
    override val map = "BeeHappyPotato/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 7
    override val startYearTick = 7

    override suspend fun run() {
        skipUntilString("[INFO] Simulation Info: Tick 3 started at tick 10 within the year.")
        skipLines(4)
        assertNextLine("[IMPORTANT] Incident: Incident 1 of type BEE_HAPPY happened and affected tiles 10.")
    }
}
