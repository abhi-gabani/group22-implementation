package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import kotlin.sequences.forEach

/**
 * system test for scenario3
 */
class HarvestEstimateA7 : ExampleSystemTestExtension() {
    override val name = "Harvest Estimate A7"
    override val description =
        "Complete test on harvest estimate on debug level[first block]"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Temp/farm2.json"
    override val scenario = "Temp/scenario2.json"
    override val map = "Temp/map2.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 24
    override val startYearTick = 10

    override suspend fun run() {
        result()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
        skipUntilString("[INFO] Simulation Info: Tick 19 started at tick 5 within the year.")
        run3()
        run1()
    }
    private fun result(): String = """
[INFO] Initialization Info: map2.json successfully parsed and validated.
[INFO] Initialization Info: farm2.json successfully parsed and validated.
[INFO] Initialization Info: scenario2.json successfully parsed and validated.
[INFO] Simulation Info: Simulation started at tick 10 within the year.
[INFO] Simulation Info: Tick 0 started at tick 10 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 0,1.
[IMPORTANT] Farm Action: Machine 0 performs SOWING on tile 1 for 6 days.
[IMPORTANT] Farm Sowing: Machine 0 has sowed PUMPKIN according to sowing plan 0.
[IMPORTANT] Farm Action: Machine 0 performs SOWING on tile 2 for 6 days.
[IMPORTANT] Farm Sowing: Machine 0 has sowed PUMPKIN according to sowing plan 0.
[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 450000 g of PUMPKIN.
[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 450000 g of PUMPKIN.
[INFO] Simulation Info: Tick 1 started at tick 11 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
[IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 150 for 6 days.
[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 405000 g of PUMPKIN.
[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 405000 g of PUMPKIN.
[INFO] Simulation Info: Tick 2 started at tick 12 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
[IMPORTANT] Farm: Farm 1 finished its actions.
[DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: WEEDING.
[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 328050 g of PUMPKIN.
[DEBUG] Harvest Estimate: Required actions on tile 2 were not performed: WEEDING.
[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 328050 g of PUMPKIN.
[INFO] Simulation Info: Tick 3 started at tick 13 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
[IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 150 for 6 days.
[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 295245 g of PUMPKIN.
[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 295245 g of PUMPKIN.
[DEBUG] Harvest Estimate: Required actions on tile 150 were not performed: MOWING.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 1080000 g of GRAPE.
[INFO] Simulation Info: Tick 4 started at tick 14 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 2 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
[IMPORTANT] Farm Action: Machine 0 performs CUTTING on tile 150 for 6 days.
[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
[IMPORTANT] Farm: Farm 1 finished its actions.
[DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: WEEDING.
[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 239148 g of PUMPKIN.
[DEBUG] Harvest Estimate: Required actions on tile 2 were not performed: WEEDING.
[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 239148 g of PUMPKIN.
[INFO] Simulation Info: Tick 5 started at tick 15 within the year.
    """.trimIndent()

    suspend fun run1() {
        result1()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
        run2()
    }
    private fun result1(): String {
        return """
    [INFO] Soil Moisture: The soil moisture is below threshold in 2 FIELD and 1 PLANTATION tiles.
    [IMPORTANT] Farm: Farm 1 starts its actions.
    [DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
    [IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 1 for 6 days.
    [IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 2 for 6 days.
    [IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
    [IMPORTANT] Farm: Farm 1 finished its actions.
    [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 215233 g of PUMPKIN.
    [INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 215233 g of PUMPKIN.
    [DEBUG] Harvest Estimate: Required actions on tile 150 were not performed: IRRIGATING.
    [INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 1079950 g of GRAPE.
    [INFO] Simulation Info: Tick 6 started at tick 16 within the year.
    [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
    [IMPORTANT] Farm: Farm 1 starts its actions.
    [DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
    [IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 150 for 6 days.
    [IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
    [IMPORTANT] Farm: Farm 1 finished its actions.
    [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: WEEDING.
    [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 174338 g of PUMPKIN.
    [DEBUG] Harvest Estimate: Required actions on tile 2 were not performed: WEEDING.
    [INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 174338 g of PUMPKIN.
    [INFO] Simulation Info: Tick 7 started at tick 17 within the year.
    [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
    [IMPORTANT] Farm: Farm 1 starts its actions.
    [DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
    [IMPORTANT] Farm: Farm 1 finished its actions.
    [DEBUG] Harvest Estimate: Required actions on tile 150 were not performed: HARVESTING.
    [INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 1025952 g of GRAPE.
    [INFO] Simulation Info: Tick 8 started at tick 18 within the year.
    [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
    [IMPORTANT] Farm: Farm 1 starts its actions.
    [DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
    [IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 150 for 6 days.
    [IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
    [IMPORTANT] Farm: Farm 1 finished its actions.
    [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: WEEDING.
    [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 156904 g of PUMPKIN.
    [DEBUG] Harvest Estimate: Required actions on tile 2 were not performed: WEEDING.
    [INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 156904 g of PUMPKIN.
    [DEBUG] Harvest Estimate: Required actions on tile 150 were not performed: HARVESTING.
    [INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 974654 g of GRAPE.
    [INFO] Simulation Info: Tick 9 started at tick 19 within the year.
    [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
    [IMPORTANT] Farm: Farm 1 starts its actions.
    [DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
    [IMPORTANT] Farm: Farm 1 finished its actions.
    [DEBUG] Harvest Estimate: Required actions on tile 150 were not performed: HARVESTING.
    [INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 925921 g of GRAPE.
    [INFO] Simulation Info: Tick 10 started at tick 20 within the year.
    [INFO] Soil Moisture: The soil moisture is below threshold in 2 FIELD and 1 PLANTATION tiles.
    [IMPORTANT] Farm: Farm 1 starts its actions.
    [DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
    [IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 1 for 6 days.
    [IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 2 for 6 days.
        """.trimIndent()
    }

    suspend fun run2() {
        result2()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
        run3()
    }
    private fun result2(): String {
        return """
[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
[IMPORTANT] Farm: Farm 1 finished its actions.
[DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: WEEDING,HARVESTING.
[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 0 g of PUMPKIN.
[DEBUG] Harvest Estimate: Required actions on tile 2 were not performed: WEEDING,HARVESTING.
[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 0 g of PUMPKIN.
[DEBUG] Harvest Estimate: Required actions on tile 150 were not performed: IRRIGATING,HARVESTING.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 0 g of GRAPE.
[INFO] Simulation Info: Tick 11 started at tick 21 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
[IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 150 for 6 days.
[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 1200000 g of GRAPE.
[INFO] Simulation Info: Tick 12 started at tick 22 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 13 started at tick 23 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
[IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 150 for 6 days.
[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 14 started at tick 24 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 15 started at tick 1 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
[IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 150 for 6 days.
[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 16 started at tick 2 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 17 started at tick 3 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
[IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 150 for 6 days.
[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 18 started at tick 4 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
        """.trimIndent()
    }

    suspend fun run3() {
        result3()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
        run4()
    }
    private fun result3(): String {
        return """
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 19 started at tick 5 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
[IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 150 for 6 days.
[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 20 started at tick 6 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 21 started at tick 7 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
[IMPORTANT] Farm Action: Machine 0 performs SOWING on tile 1 for 6 days.
[IMPORTANT] Farm Sowing: Machine 0 has sowed POTATO according to sowing plan 1.
[IMPORTANT] Farm Action: Machine 0 performs SOWING on tile 2 for 6 days.
[IMPORTANT] Farm Sowing: Machine 0 has sowed POTATO according to sowing plan 1.
[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
[IMPORTANT] Farm: Farm 1 finished its actions.
[DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: IRRIGATING.
[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 999900 g of POTATO.
[DEBUG] Harvest Estimate: Required actions on tile 2 were not performed: IRRIGATING.
[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 999900 g of POTATO.
[DEBUG] Harvest Estimate: Required actions on tile 150 were not performed: MOWING,IRRIGATING.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 1079955 g of GRAPE.
[INFO] Simulation Info: Tick 22 started at tick 8 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 2 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 1 for 6 days.
[IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 2 for 6 days.
[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
[IMPORTANT] Farm: Farm 1 finished its actions.
[DEBUG] Harvest Estimate: Required actions on tile 150 were not performed: IRRIGATING.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 1079855 g of GRAPE.
[INFO] Simulation Info: Tick 23 started at tick 9 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 150 for 6 days.
[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 899910 g of POTATO.
[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 899910 g of POTATO.
[IMPORTANT] Simulation Info: Simulation ended at tick 24.
        """.trimIndent()
    }

    suspend fun run4() {
        result4()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
    }
    private fun result4(): String {
        return """
[IMPORTANT] Simulation Info: Simulation statistics are calculated.
[IMPORTANT] Simulation Statistics: Farm 1 collected 0 g of harvest.
[IMPORTANT] Simulation Statistics: Total amount of POTATO harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of WHEAT harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of OAT harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of PUMPKIN harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of APPLE harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of GRAPE harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of ALMOND harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of CHERRY harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 28796755 g.
        """.trimIndent()
    }
}
