package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * system test for scenario3
 */
class Jesus : ExampleSystemTestExtension() {
    override val name = "Farm To Map"
    override val description = "Tests nothing"
    // In map.json first tile has farm id =3, farm with id = 3 doesn't exist

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Validation/farms.json"
    override val scenario = "Validation/scenario.json"
    override val map = "Validation/map.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 8

    override suspend fun run() {
        assertNextLine("[IMPORTANT] Initialization Info: scenario.json is invalid.")
    }
}
