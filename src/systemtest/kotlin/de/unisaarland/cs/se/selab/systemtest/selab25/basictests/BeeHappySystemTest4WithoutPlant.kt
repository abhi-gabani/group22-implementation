package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * sess
 */
class BeeHappySystemTest4WithoutPlant : ExampleSystemTestExtension() {
    override val name = "Multiple Bee happy incidents old Version"
    override val description =
        "bee happy for test know your limits"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "BeeHappySytemTest4/farm.json"
    override val scenario = "BeeHappySytemTest4/scenario.json"
    override val map = "BeeHappySytemTest4/map.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 8

    override suspend fun run() {
        skipUntilString("[IMPORTANT] Farm: Farm 2 finished its actions.")
        assertNextLine("[IMPORTANT] Incident: Incident 2 of type ANIMAL_ATTACK happened and affected tiles 11,18.")
    }
}
