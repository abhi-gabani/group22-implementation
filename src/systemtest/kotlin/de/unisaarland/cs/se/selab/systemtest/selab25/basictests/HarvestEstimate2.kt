package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * harvest test
 */
class HarvestEstimate2 : ExampleSystemTestExtension() {
    override val name = "Harvest estimate 2 sowing plans and 3 cherry plantation"
    override val description =
        "simulate the scenario for 40 ticks and check if the outputs for harvest estimate are correct"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "HarvestEstimateScenarios/morePlantationFarms.json"
    override val scenario = "HarvestEstimateScenarios/scenario.json"
    override val map = "HarvestEstimateScenarios/morePlantationMap.json"

    override val logLevel = "INFO"
    override val maxTicks = 40
    override val startYearTick = 1

    override suspend fun run() {
        for (line in result()) {
            skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
            assertCurrentLine(line)
        }
    }

    fun result(): List<String> {
        val res = "[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 600000 g of CHERRY.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 46 changed to 1080000 g of CHERRY.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 50 changed to 1080000 g of CHERRY.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 540000 g of CHERRY.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 40 changed to 449850 g of PUMPKIN.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 44 changed to 449850 g of PUMPKIN.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 46 changed to 972000 g of CHERRY.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 48 changed to 449850 g of PUMPKIN.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 50 changed to 972000 g of CHERRY.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 486000 g of CHERRY.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 40 changed to 404865 g of PUMPKIN.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 44 changed to 404865 g of PUMPKIN.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 46 changed to 787320 g of CHERRY.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 48 changed to 404865 g of PUMPKIN.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 50 changed to 787320 g of CHERRY.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 0 g of CHERRY.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 40 changed to 327940 g of PUMPKIN.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 44 changed to 327940 g of PUMPKIN.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 46 changed to 708588 g of CHERRY.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 48 changed to 327940 g of PUMPKIN.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 50 changed to 708588 g of CHERRY.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 40 changed to 295146 g of PUMPKIN.," +
            "[INFO] Harvest Estimate: Harvest estimate on tile 44 changed to 295146 g of PUMPKIN."
//            "[INFO] Harvest Estimate: Harvest estimate on tile 48 changed to 295146 g of PUMPKIN.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 50 changed to 637729 g of CHERRY.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 40 changed to 239067 g of PUMPKIN.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 44 changed to 239067 g of PUMPKIN.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 48 changed to 239067 g of PUMPKIN.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 40 changed to 215160 g of PUMPKIN.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 44 changed to 215160 g of PUMPKIN.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 48 changed to 215160 g of PUMPKIN.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 40 changed to 174279 g of PUMPKIN.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 44 changed to 174279 g of PUMPKIN.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 48 changed to 174279 g of PUMPKIN.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 600000 g of CHERRY.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 46 changed to 1080000 g of CHERRY.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 50 changed to 1080000 g of CHERRY.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 540000 g of CHERRY.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 40 changed to 0 g of PUMPKIN.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 44 changed to 0 g of PUMPKIN.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 46 changed to 972000 g of CHERRY.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 48 changed to 0 g of PUMPKIN.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 50 changed to 972000 g of CHERRY.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 486000 g of CHERRY.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 46 changed to 787320 g of CHERRY.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 50 changed to 787320 g of CHERRY.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 393660 g of CHERRY.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 46 changed to 708588 g of CHERRY.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 50 changed to 708588 g of CHERRY.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 354294 g of CHERRY.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 50 changed to 637729 g of CHERRY.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 318864 g of CHERRY.," +
//            "[INFO] Harvest Estimate: Harvest estimate on tile 54 changed to 86093 g of CHERRY."
        return res.split(",")
    }
}
