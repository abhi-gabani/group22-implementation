package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * system test for scenario3
 */
class HarvestEstimateA4 : ExampleSystemTestExtension() {
    override val name = "HarvestA4"
    override val description =
        "second part only from run1()"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Temp/farm2.json"
    override val scenario = "Temp/scenario2.json"
    override val map = "Temp/map2.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 24
    override val startYearTick = 10

    override suspend fun run() {
//        skipUntilString(
//            "[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 925921 g of GRAPE."
//        )
//        assertNextLine("[INFO] Simulation Info: Tick 10 started at tick 20 within the year.")
//        skipUntilLogType(LogLevel.DEBUG, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine(
//            "[DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: WEEDING,HARVESTING."
//        )
//
//        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 0 g of PUMPKIN.")
//
//        skipUntilLogType(LogLevel.DEBUG, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine(
//            "[DEBUG] Harvest Estimate: Required actions on tile 2 were not performed: WEEDING,HARVESTING."
//        )
//
//        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 0 g of PUMPKIN.")
//
//        skipUntilLogType(LogLevel.DEBUG, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine(
//            "[DEBUG] Harvest Estimate: Required actions on tile 150 were not performed: IRRIGATING,HARVESTING."
//        )
//
//        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 0 g of GRAPE.")
//
//        skipUntilString("[INFO] Simulation Info: Tick 21 started at tick 7 within the year.")
//
//        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
//        assertCurrentLine("[IMPORTANT] Farm Action: Machine 0 performs SOWING on tile 1 for 6 days.")
//        assertNextLine("[IMPORTANT] Farm Sowing: Machine 0 has sowed POTATO according to sowing plan 1.")
//
//        skipUntilLogType(LogLevel.DEBUG, LogType.HARVEST_ESTIMATE)
//        assertCurrentLine(
//            "[DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: IRRIGATING."
//        )
//        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 999900 g of POTATO.")
//        assertNextLine("[DEBUG] Harvest Estimate: Required actions on tile 2 were not performed: IRRIGATING.")
//        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 999900 g of POTATO.")
//       assertNextLine("[DEBUG] Harvest Estimate: Required actions on tile 150 were not performed: MOWING,IRRIGATING.")
//        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 1079955 g of GRAPE.")
//        skipUntilString("[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 899910 g of POTATO.")
//        skipUntilString(
//            "[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 2879675 g."
//        )
        skipUntilLogType(LogLevel.IMPORTANT, LogType.SIMULATION_STATISTICS)
        assertCurrentLine("[IMPORTANT] Simulation Statistics: Farm 1 collected 0 g of harvest.")
        listOf("POTATO", "WHEAT", "OAT", "PUMPKIN", "APPLE", "GRAPE", "ALMOND", "CHERRY").forEach { plant ->
            assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of $plant harvested: 0 g.")
        }
        assertNextLine(
            "[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 2879675 g."
        )
    }
}
