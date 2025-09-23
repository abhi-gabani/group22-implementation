package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType


const val START = 8

/**
 * Example system test
 */
class Scenario2 : ExampleSystemTestExtension() {
    override val name = "ExampleTest"
    override val description = "Tests statistics after 0 ticks."

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Scenario2/farms.json"
    override val scenario = "Scenario2/scenario.json"
    override val map = "Scenario2/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 0
    override val startYearTick = START

    override suspend fun run() {

    }
}
