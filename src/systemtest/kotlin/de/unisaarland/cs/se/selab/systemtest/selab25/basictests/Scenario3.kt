package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

const val EIGHT = 8
/**
 * system test for scenario3
 */
class Scenario3 : ExampleSystemTestExtension() {
    override val name = "Scenario 3 test"
    override val description = "Tests statistics after 0 ticks."

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Scenario3/farm3.json"
    override val scenario = "Scenario3/scenario3.json"
    override val map = "Scenario3/map3.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 0
    override val startYearTick = EIGHT

    override suspend fun run() {
    }
}
