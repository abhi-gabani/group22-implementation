package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/** Tests how Bee happy incidents interact with Drought */
class BeeHappyPlusDrought2 : ExampleSystemTestExtension() {
    override val name = "Tests how Bee happy incidents interact with Drought v2"
    override val description =
        "Tests how Bee happy incidents interact with Drought v2"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "BeeHappyPlusDrought/farm.json"
    override val scenario = "BeeHappyPlusDrought/scenario.json"
    override val map = "BeeHappyPlusDrought/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 8

    override suspend fun run() {
        skipUntilString("[IMPORTANT] Farm: Farm 0 finished its actions.")
        assertNextLine("[IMPORTANT] Incident: Incident 0 of type DROUGHT happened and affected tiles 2.")
        assertNextLine("[IMPORTANT] Incident: Incident 1 of type BEE_HAPPY happened and affected tiles 2.")
    }
}
