package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * test for checking the harvest estimate
 */
class HarvestEstimate1 : ExampleSystemTestExtension() {
    override val name = "Harvest estimate 2 sowing plans and 1 apple plantation"
    override val description =
        "simulate the scenario for 40 ticks and check if the outputs for harvest estimate are correct"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "HarvestEstimateScenarios/farms.json"
    override val scenario = "HarvestEstimateScenarios/scenario.json"
    override val map = "HarvestEstimateScenarios/map.json"

    override val logLevel = "INFO"
    override val maxTicks = 40
    override val startYearTick = 1

    override suspend fun run() {
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 1530000 g of APPLE.")

        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 1377000 g of APPLE.")

        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 0 g of APPLE.")

        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 40 changed to 0 g of WHEAT.")
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 44 changed to 0 g of WHEAT.")
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 48 changed to 0 g of WHEAT.")

        // problem start
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 1530000 g of APPLE.")

        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 1377000 g of APPLE.")

        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 1239300 g of APPLE.")

        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 1115370 g of APPLE.")

        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 1003833 g of APPLE.")

//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 903449 g of APPLE.")
//
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 731793 g of APPLE.")
//
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 592752 g of APPLE.")
//
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 432116 g of APPLE.")
        // problem end

//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 315012 g of APPLE.")
//
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 229643 g of APPLE.")
//
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 167409 g of APPLE.")
//
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 109837 g of APPLE.")
//
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 72064 g of APPLE.")
//
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 42552 g of APPLE.")
//
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 27918 g of APPLE.")
//
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 18316 g of APPLE.")
//
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 12017 g of APPLE.")
//
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 7884 g of APPLE.")
//
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 5172 g of APPLE.")
    }
}
