package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * system test for scenario4
 */
class SowingCloudSystemTest : ExampleSystemTestExtension() {
    override val name = "Sowing Action With Cloud Raining System Test"
    override val description = "tile with capacity 30"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "SowingActionSystemTest/farms.json"
    override val scenario = "SowingActionSystemTest/scenario.json"
    override val map = "SowingActionSystemTest/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 15
    override val startYearTick = 5

    override suspend fun run() {
        skipUntilLogType(LogLevel.INFO, LogType.SIMULATION_INFO)
        result()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
        run1()
    }
    private fun result(): String = """
[INFO] Simulation Info: Tick 0 started at tick 5 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1,2.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Simulation Info: Tick 1 started at tick 6 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1,2.
[IMPORTANT] Farm Action: Machine 4 performs SOWING on tile 1 for 4 days.
[IMPORTANT] Farm Sowing: Machine 4 has sowed OAT according to sowing plan 1.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 12.
[IMPORTANT] Farm: Farm 2 finished its actions.
[DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: IRRIGATING.
[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 0 g of OAT.
[INFO] Simulation Info: Tick 2 started at tick 7 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 2.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Simulation Info: Tick 3 started at tick 8 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 2.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Simulation Info: Tick 4 started at tick 9 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 2.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Simulation Info: Tick 5 started at tick 10 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 2.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Incident: Incident 4 of type CLOUD_CREATION happened and affected tiles 1.
[INFO] Simulation Info: Tick 6 started at tick 11 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Cloud Rain: Cloud 0 on tile 1 rained down 30 L water.
[DEBUG] Cloud Position: Cloud 0 is on tile 1, where the amount of sunlight is 118.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 2.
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
        [IMPORTANT] Farm Action: Machine 4 performs SOWING on tile 1 for 4 days.
        [IMPORTANT] Farm Sowing: Machine 4 has sowed POTATO according to sowing plan 2.
        [IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 12.
        [IMPORTANT] Farm: Farm 2 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: IRRIGATING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 799800 g of POTATO.
        [INFO] Simulation Info: Tick 7 started at tick 12 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Cloud Rain: Cloud 0 on tile 1 rained down 30 L water.
        [DEBUG] Cloud Position: Cloud 0 is on tile 1, where the amount of sunlight is 118.
        [IMPORTANT] Farm: Farm 2 starts its actions.
        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 2 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: IRRIGATING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 799600 g of POTATO.
        [INFO] Simulation Info: Tick 8 started at tick 13 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Cloud Rain: Cloud 0 on tile 1 rained down 30 L water.
        [DEBUG] Cloud Position: Cloud 0 is on tile 1, where the amount of sunlight is 118.
        [IMPORTANT] Farm: Farm 2 starts its actions.
        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 2 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: WEEDING,IRRIGATING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 719460 g of POTATO.
        [INFO] Simulation Info: Tick 9 started at tick 14 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Cloud Rain: Cloud 0 on tile 1 rained down 30 L water.
        [DEBUG] Cloud Position: Cloud 0 is on tile 1, where the amount of sunlight is 118.
        [IMPORTANT] Farm: Farm 2 starts its actions.
        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 2 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: IRRIGATING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 719260 g of POTATO.
        [INFO] Simulation Info: Tick 10 started at tick 15 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Cloud Rain: Cloud 0 on tile 1 rained down 30 L water.
        [DEBUG] Cloud Position: Cloud 0 is on tile 1, where the amount of sunlight is 104.
        [IMPORTANT] Farm: Farm 2 starts its actions.
        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 2 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: WEEDING,IRRIGATING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 647154 g of POTATO.
        [INFO] Simulation Info: Tick 11 started at tick 16 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Cloud Rain: Cloud 0 on tile 1 rained down 30 L water.
        [DEBUG] Cloud Position: Cloud 0 is on tile 1, where the amount of sunlight is 104.
        [IMPORTANT] Farm: Farm 2 starts its actions.
        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 2 finished its actions.
        """.trimIndent()
    }

    suspend fun run2() {
        result2()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
    }
    private fun result2(): String {
        return """
            [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: IRRIGATING.
            [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 646954 g of POTATO.
            [INFO] Simulation Info: Tick 12 started at tick 17 within the year.
            [INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 0 PLANTATION tiles.
            [IMPORTANT] Cloud Rain: Cloud 0 on tile 1 rained down 30 L water.
            [DEBUG] Cloud Position: Cloud 0 is on tile 1, where the amount of sunlight is 76.
            [IMPORTANT] Farm: Farm 2 starts its actions.
            [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
            [IMPORTANT] Farm Action: Machine 4 performs HARVESTING on tile 1 for 4 days.
            [IMPORTANT] Farm Harvest: Machine 4 has collected 646954 g of POTATO harvest.
            [IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 12.
            [IMPORTANT] Farm Machine: Machine 4 unloads 646954 g of POTATO harvest in the shed.
            [IMPORTANT] Farm: Farm 2 finished its actions.
            [INFO] Simulation Info: Tick 13 started at tick 18 within the year.
            [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
            [IMPORTANT] Cloud Rain: Cloud 0 on tile 1 rained down 30 L water.
            [DEBUG] Cloud Position: Cloud 0 is on tile 1, where the amount of sunlight is 76.
            [IMPORTANT] Farm: Farm 2 starts its actions.
            [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
            [IMPORTANT] Farm: Farm 2 finished its actions.
            [INFO] Simulation Info: Tick 14 started at tick 19 within the year.
            [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
            [IMPORTANT] Cloud Rain: Cloud 0 on tile 1 rained down 30 L water.
            [DEBUG] Cloud Position: Cloud 0 is on tile 1, where the amount of sunlight is 62.
            [IMPORTANT] Farm: Farm 2 starts its actions.
            [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
            [IMPORTANT] Farm: Farm 2 finished its actions.
            [IMPORTANT] Simulation Info: Simulation ended at tick 15.
            [IMPORTANT] Simulation Info: Simulation statistics are calculated.
            [IMPORTANT] Simulation Statistics: Farm 2 collected 646954 g of harvest.
            [IMPORTANT] Simulation Statistics: Total amount of POTATO harvested: 646954 g.
            [IMPORTANT] Simulation Statistics: Total amount of WHEAT harvested: 0 g.
            [IMPORTANT] Simulation Statistics: Total amount of OAT harvested: 0 g.
            [IMPORTANT] Simulation Statistics: Total amount of PUMPKIN harvested: 0 g.
            [IMPORTANT] Simulation Statistics: Total amount of APPLE harvested: 0 g.
            [IMPORTANT] Simulation Statistics: Total amount of GRAPE harvested: 0 g.
            [IMPORTANT] Simulation Statistics: Total amount of ALMOND harvested: 0 g.
            [IMPORTANT] Simulation Statistics: Total amount of CHERRY harvested: 0 g.
            [IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 0 g.
        """.trimIndent()
    }
}
