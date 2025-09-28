package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * system test for scenario3
 */
class HarvestEstimateA : ExampleSystemTestExtension() {
    override val name = "Harvest Estimate Abhi version"
    override val description =
        "checking for every order for"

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
    }
}
