package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * system test for scenario3
 */
class FarmToMap : ExampleSystemTestExtension() {
    override val name = "Farm To Map"
    override val description = "Tests ordering of IMPORTANT log levels for scenario 3 of the script"
    //In map.json first tile has farm id =3, farm with id = 3 doesn't exist

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "FarmToMap/farms.json"
    override val scenario = "FarmToMap/scenario3.json"
    override val map = "FarmToMap/map.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 8

    override suspend fun run() {
        assertNextLine("[IMPORTANT] Initialization Info: farms.json is invalid.")
    }
}
