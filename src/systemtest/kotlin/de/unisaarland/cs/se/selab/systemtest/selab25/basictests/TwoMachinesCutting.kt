package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * comment
 */
class TwoMachinesCutting : ExampleSystemTestExtension() {
    override val name = "2 machine do cutting action"
    override val description =
        "two machine do cutting action"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "HarvestEstimateScenarios/smallFarm2Machine.json"
    override val scenario = "HarvestEstimateScenarios/scenario.json"
    override val map = "HarvestEstimateScenarios/smallMap.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 22

    override suspend fun run() {
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 2 performs CUTTING on tile 44 for 9 days.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 2 is finished and returns to the shed at 12.")
        assertNextLine("[IMPORTANT] Farm Action: Machine 1 performs CUTTING on tile 54 for 10 days.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 1 is finished and returns to the shed at 12.")
        assertNextLine("[IMPORTANT] Farm: Farm 34 finished its actions.")
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 1530000 g of APPLE.")
    }
}
