package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * documentation
 */
class DisconnectedMapIrrigation : ExampleSystemTestExtension() {
    override val name = "irrigation on a disconnected map"
    override val description =
        "irrigation on a disconnected map"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "HarvestEstimateScenarios/disconnectedFarm.json"
    override val scenario = "HarvestEstimateScenarios/scenario.json"
    override val map = "HarvestEstimateScenarios/disconnectedMap.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 2
    override val startYearTick = 10

    override suspend fun run() {
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 1 performs SOWING on tile 48 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Sowing: Machine 1 has sowed PUMPKIN according to sowing plan 3.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 1 is finished and returns to the shed at 12.")
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 1 performs IRRIGATING on tile 48 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Action: Machine 1 performs IRRIGATING on tile 10 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 1 is finished and returns to the shed at 12.")
    }
}
