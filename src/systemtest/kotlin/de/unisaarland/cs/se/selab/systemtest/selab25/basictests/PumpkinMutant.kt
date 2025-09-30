package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * sess
 */
class PumpkinMutant : ExampleSystemTestExtension() {
    override val name = "PumpKinMutant"
    override val description =
        "To see if we log the potato tile in affected tiles"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "PumpkinMutant/farms.json"
    override val scenario = "PumpkinMutant/scenario.json"
    override val map = "PumpkinMutant/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 7
    override val startYearTick = 11

    override suspend fun run() {
        skipUntilString("[INFO] Simulation Info: Tick 3 started at tick 14 within the year.")
        skipLines(4)
        assertNextLine("[IMPORTANT] Incident: Incident 3 of type BEE_HAPPY happened and affected tiles 10.")

        skipUntilString("[INFO] Simulation Info: Tick 4 started at tick 15 within the year.")
        skipLines(4)
        assertNextLine("[IMPORTANT] Incident: Incident 4 of type BEE_HAPPY happened and affected tiles 10.")
    }
}
