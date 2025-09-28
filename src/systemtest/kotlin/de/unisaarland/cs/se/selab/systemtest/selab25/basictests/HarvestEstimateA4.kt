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
        skipUntilString("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 239148 g of PUMPKIN.")

        skipUntilLogType(LogLevel.INFO, LogType.SOIL_MOISTURE)
        assertCurrentLine(
            "[INFO] Soil Moisture: The soil moisture is below threshold in 2 FIELD and 1 PLANTATION tiles."
        )

        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 1 for 6 days.")

        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 2 for 6 days.")

        skipUntilString("[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 174338 g of PUMPKIN.")

        skipUntilLogType(LogLevel.DEBUG, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[DEBUG] Harvest Estimate: Required actions on tile 150 were not performed: HARVESTING.")

        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 1025952 g of GRAPE.")

        skipUntilString(
            "[DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: WEEDING,HARVESTING."
        )

        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 0 g of PUMPKIN.")

        skipUntilLogType(LogLevel.DEBUG, LogType.HARVEST_ESTIMATE)
        assertCurrentLine(
            "[DEBUG] Harvest Estimate: Required actions on tile 2 were not performed: WEEDING,HARVESTING."
        )

        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 0 g of PUMPKIN.")

        skipUntilLogType(LogLevel.DEBUG, LogType.HARVEST_ESTIMATE)
        assertCurrentLine(
            "[DEBUG] Harvest Estimate: Required actions on tile 150 were not performed: IRRIGATING,HARVESTING."
        )

        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 0 g of GRAPE.")

        skipUntilString("[INFO] Simulation Info: Tick 21 started at tick 7 within the year.")

        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 0 performs SOWING on tile 1 for 6 days.")
        assertNextLine("[IMPORTANT] Farm Sowing: Machine 0 has sowed POTATO according to sowing plan 1.")
    }
}
