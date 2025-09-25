package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/** system test */
class MutantTestSowingPlan : ExampleSystemTestExtension() {
    override val name = "MutantTestSowingPlan"
    override val description = "Tests for sowing plans containing a plant that the farm cannot plant"

    override val farms = "MutantTestSowingPlan/farms.json"
    override val scenario = "MutantTestSowingPlan/scenario.json"
    override val map = "MutantTestSowingPlan/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 2
    override val startYearTick = 20

    override suspend fun run() {
        skipUntilLogType(LogLevel.INFO, LogType.INITIALIZATION_INFO)
        assertNextLine("[INFO] Initialization Info: farms.json successfully parsed and validated.")
    }
}
