package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * sess
 */
class BeeHappyPotato1 : ExampleSystemTestExtension() {
    override val name = "Bee happy Potato 1"
    override val description =
        "if this passes against their impl, we change ours"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "BeeHappyPotato1/farm.json"
    override val scenario = "BeeHappyPotato1/scenario.json"
    override val map = "BeeHappyPotato1/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 7
    override val startYearTick = 7

    override suspend fun run() {
        skipUntilString("[INFO] Simulation Info: Tick 4 started at tick 11 within the year.")
        skipLines(4)
        assertNextLine("[IMPORTANT] Incident: Incident 1 of type BEE_HAPPY happened and affected tiles 10.")
    }
}
