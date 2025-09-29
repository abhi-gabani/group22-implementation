package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * document
 */
class IrrigationNeed50Below : ExampleSystemTestExtension() {
    override val name = "irrigate 50 below"
    override val description =
        "do we need to irrigate for 50 below the required moisture"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "HarvestEstimateScenarios/reallyReallySmallFarm.json"
    override val scenario = "HarvestEstimateScenarios/scenario.json"
    override val map = "HarvestEstimateScenarios/reallyReallySmallMapLowMoisture.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 6

    override suspend fun run() {
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 1 performs IRRIGATING on tile 54 for 4 days.")
    }
}
