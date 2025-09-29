package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * system test for scenario3
 */
class HarvestEstimateA2 : ExampleSystemTestExtension() {
    override val name = "Harvest EstimateA2"
    override val description =
        "Whole test[not the last line& 899910 potato line]  "

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Temp/farm2.json"
    override val scenario = "Temp/scenario2.json"
    override val map = "Temp/map2.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 24
    override val startYearTick = 10

    override suspend fun run() {
        val expectedLine0 =
            "[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 0,1."
        skipUntilLogType(LogLevel.DEBUG, LogType.FARM)
        assertCurrentLine(expectedLine0)

        val expectedLine1 =
            "[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 450000 g of PUMPKIN."
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine(expectedLine1)

        val expectedLine2 =
            "[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles."
        skipUntilLogType(LogLevel.INFO, LogType.SOIL_MOISTURE)
        assertCurrentLine(expectedLine2)

        val expectedLine3 =
            "[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1."
        skipUntilLogType(LogLevel.DEBUG, LogType.FARM)
        assertCurrentLine(expectedLine3)

        val expectedLine4 =
            "[IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 150 for 6 days."
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
        assertCurrentLine(expectedLine4)

        val expectedLine5 =
            "[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 405000 g of PUMPKIN."
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertNextLine(expectedLine5)

        val expectedLine6 =
            "[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles."
        skipUntilLogType(LogLevel.INFO, LogType.SOIL_MOISTURE)
        assertCurrentLine(expectedLine6)

        val expectedLine7 =
            "[DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: WEEDING."
        skipUntilLogType(LogLevel.DEBUG, LogType.HARVEST_ESTIMATE)
        assertCurrentLine(expectedLine7)

        val expectedLine8 =
            "[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 328050 g of PUMPKIN."
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine(expectedLine8)

        val expectedLine01 =
            "[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 328050 g of PUMPKIN."
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine(expectedLine01)

        val expectedLine9 =
            "[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 295245 g of PUMPKIN."
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine(expectedLine9)

        val expectedLine10 =
            "[DEBUG] Harvest Estimate: Required actions on tile 150 were not performed: MOWING."
        skipUntilLogType(LogLevel.DEBUG, LogType.HARVEST_ESTIMATE)
        assertCurrentLine(expectedLine10)

        val expectedLine11 =
            "[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 1080000 g of GRAPE."
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine(expectedLine11)

        val expectedLine12 =
            "[INFO] Soil Moisture: The soil moisture is below threshold in 2 FIELD and 0 PLANTATION tiles."
        skipUntilLogType(LogLevel.INFO, LogType.SOIL_MOISTURE)
        assertCurrentLine(expectedLine12)

        run1()
    }

    suspend fun run1() {
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 0 performs CUTTING on tile 150 for 6 days.")

        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 239148 g of PUMPKIN.")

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

        skipUntilLogType(LogLevel.DEBUG, LogType.HARVEST_ESTIMATE)
        assertCurrentLine(
            "[DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: IRRIGATING."
        )
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 999900 g of POTATO.")
        assertNextLine("[DEBUG] Harvest Estimate: Required actions on tile 2 were not performed: IRRIGATING.")
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 999900 g of POTATO.")
        assertNextLine("[DEBUG] Harvest Estimate: Required actions on tile 150 were not performed: MOWING,IRRIGATING.")
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 1079955 g of GRAPE.")
//        skipUntilString("[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 899910 g of POTATO.")

        skipUntilLogType(LogLevel.IMPORTANT, LogType.SIMULATION_STATISTICS)
        assertCurrentLine("[IMPORTANT] Simulation Statistics: Farm 1 collected 0 g of harvest.")
        listOf("POTATO", "WHEAT", "OAT", "PUMPKIN", "APPLE", "GRAPE", "ALMOND", "CHERRY").forEach { plant ->
            assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of $plant harvested: 0 g.")
        }
//        skipUntilString(
//            "[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 2879675 g."
//        )
    }
}
