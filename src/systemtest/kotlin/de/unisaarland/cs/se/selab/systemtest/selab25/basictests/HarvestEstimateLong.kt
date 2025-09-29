package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * documentation
 */
class HarvestEstimateLong : ExampleSystemTestExtension() {
    override val name = "long doing nothing"
    override val description =
        "long doing nothing"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "HarvestEstimateScenarios/reallySmallDisconnectedFarm.json"
    override val scenario = "HarvestEstimateScenarios/scenario.json"
    override val map = "HarvestEstimateScenarios/reallySmallDisconnectedMap.json"

    override val logLevel = "INFO"
    override val maxTicks = 30
    override val startYearTick = 1

    override suspend fun run() {
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 400000 g of ALMOND.")
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 360000 g of ALMOND.")
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 324000 g of ALMOND.")
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 291600 g of ALMOND.")
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 262440 g of ALMOND.")
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 212576 g of ALMOND.")
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 191318 g of ALMOND.")
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 172186 g of ALMOND.")
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 154967 g of ALMOND.")
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 0 g of ALMOND.")
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 400000 g of ALMOND.")
    }
}
