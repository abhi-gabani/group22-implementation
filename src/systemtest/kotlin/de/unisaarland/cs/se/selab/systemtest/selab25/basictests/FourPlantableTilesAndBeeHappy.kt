package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import kotlin.sequences.forEach

/**
 * system test for scenario3
 */
class FourPlantableTilesAndBeeHappy : ExampleSystemTestExtension() {
    override val name = "Huge simulation for huge guys"
    override val description =
        "4 tiles, 1 bee happy"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "BeeHappySystemTest/farms.json"
    override val scenario = "BeeHappySystemTest/scenario.json"
    override val map = "BeeHappySystemTest/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 50
    override val startYearTick = 1

    override suspend fun run() {
        result()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
        run1()
    }
    private fun result(): String = """
[INFO] Initialization Info: map.json successfully parsed and validated.
[INFO] Initialization Info: farms.json successfully parsed and validated.
[INFO] Initialization Info: scenario.json successfully parsed and validated.
[INFO] Simulation Info: Simulation started at tick 1 within the year.
[INFO] Simulation Info: Tick 0 started at tick 1 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1,2.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Simulation Info: Tick 1 started at tick 2 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1,2.
[IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Simulation Info: Tick 2 started at tick 3 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1,2.
[IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 4 for 4 days.
[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Simulation Info: Tick 3 started at tick 4 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1,2.
[IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
[IMPORTANT] Farm: Farm 2 finished its actions.
[DEBUG] Harvest Estimate: Required actions on tile 3 were not performed: CUTTING.
[INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 400000 g of ALMOND.
[INFO] Simulation Info: Tick 4 started at tick 5 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1,2.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Incident: Incident 3 of type BEE_HAPPY happened and affected tiles 3.
[INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 408000 g of ALMOND.
[INFO] Simulation Info: Tick 5 started at tick 6 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 2 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1,2.
[IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
[IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 4 for 4 days.
[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Simulation Info: Tick 6 started at tick 7 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1,2.
[IMPORTANT] Farm: Farm 2 finished its actions.
[DEBUG] Harvest Estimate: Required actions on tile 4 were not performed: MOWING.
[INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 1080000 g of GRAPE.
[INFO] Simulation Info: Tick 7 started at tick 8 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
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
        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1,2.
        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
        [IMPORTANT] Farm: Farm 2 finished its actions.
        [INFO] Simulation Info: Tick 8 started at tick 9 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 2 starts its actions.
        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1,2.
        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 4 for 4 days.
        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
        [IMPORTANT] Farm: Farm 2 finished its actions.
        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 367200 g of ALMOND.
        [INFO] Simulation Info: Tick 9 started at tick 10 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 2 starts its actions.
        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1,2.
        [IMPORTANT] Farm Action: Machine 4 performs SOWING on tile 1 for 4 days.
        [IMPORTANT] Farm Sowing: Machine 4 has sowed PUMPKIN according to sowing plan 2.
        [IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 12.
        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
        [IMPORTANT] Farm: Farm 2 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: IRRIGATING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 449850 g of PUMPKIN.
        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 330480 g of ALMOND.
        [INFO] Simulation Info: Tick 10 started at tick 11 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 2 starts its actions.
        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1.
        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 1 for 4 days.
        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
        [IMPORTANT] Farm: Farm 2 finished its actions.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 404865 g of PUMPKIN.
        [DEBUG] Harvest Estimate: Required actions on tile 3 were not performed: MOWING.
        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 267688 g of ALMOND.
        [INFO] Simulation Info: Tick 11 started at tick 12 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 2 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 2 starts its actions.
        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1.
        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 4 for 4 days.
        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
        [IMPORTANT] Farm: Farm 2 finished its actions.
        [IMPORTANT] Incident: Incident 2 of type BEE_HAPPY happened and affected tiles 1.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: WEEDING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 334498 g of PUMPKIN.
        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 240919 g of ALMOND.
        [INFO] Simulation Info: Tick 12 started at tick 13 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 2 starts its actions.
        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1.
        [IMPORTANT] Farm: Farm 2 finished its actions.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 301048 g of PUMPKIN.
        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 216827 g of ALMOND.
        """.trimIndent()
    }

    suspend fun run2() {
        result2()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
        // run3()
    }
    private fun result2(): String {
        return """
        [DEBUG] Harvest Estimate: Required actions on tile 4 were not performed: MOWING.
        [INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 972000 g of GRAPE.
        [INFO] Simulation Info: Tick 13 started at tick 14 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 2 starts its actions.
        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1.
        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
        [IMPORTANT] Farm: Farm 2 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: WEEDING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 243848 g of PUMPKIN.
        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 195144 g of ALMOND.
        [INFO] Simulation Info: Tick 14 started at tick 15 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 2 starts its actions.
        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1.
        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 4 for 4 days.
        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
        [IMPORTANT] Farm: Farm 2 finished its actions.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 219463 g of PUMPKIN.
        [INFO] Simulation Info: Tick 15 started at tick 16 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 1 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 2 starts its actions.
        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1.
        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 1 for 4 days.
        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
        [IMPORTANT] Farm: Farm 2 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: WEEDING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 177764 g of PUMPKIN.
        [DEBUG] Harvest Estimate: Required actions on tile 4 were not performed: CUTTING.
        [INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 486000 g of GRAPE.
        [INFO] Simulation Info: Tick 16 started at tick 17 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 2 starts its actions.
        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1.
        [IMPORTANT] Farm Action: Machine 4 performs HARVESTING on tile 1 for 4 days.
        [IMPORTANT] Farm Harvest: Machine 4 has collected 177764 g of PUMPKIN harvest.
        [IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 12.
        [IMPORTANT] Farm Machine: Machine 4 unloads 177764 g of PUMPKIN harvest in the shed.
        [IMPORTANT] Farm: Farm 2 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 3 were not performed: MOWING.
        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 175629 g of ALMOND.
        [DEBUG] Harvest Estimate: Required actions on tile 4 were not performed: HARVESTING.
        [INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 461700 g of GRAPE.
        [INFO] Simulation Info: Tick 17 started at tick 18 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 2 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 2 starts its actions.
        """.trimIndent()
    }

//    suspend fun run3() {
//        result3()
//            .lineSequence()
//            .forEach { line ->
//                assertNextLine(line)
//            }
//        run4()
//    }
//    private fun result3(): String {
//        return """
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1.
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 4 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [DEBUG] Harvest Estimate: Required actions on tile 4 were not performed: HARVESTING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 438615 g of GRAPE.
//        [INFO] Simulation Info: Tick 18 started at tick 19 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [DEBUG] Harvest Estimate: Required actions on tile 3 were not performed: HARVESTING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 158066 g of ALMOND.
//        [DEBUG] Harvest Estimate: Required actions on tile 4 were not performed: HARVESTING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 416684 g of GRAPE.
//        [INFO] Simulation Info: Tick 19 started at tick 20 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1.
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [DEBUG] Harvest Estimate: Required actions on tile 3 were not performed: HARVESTING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 0 g of ALMOND.
//        [DEBUG] Harvest Estimate: Required actions on tile 4 were not performed: HARVESTING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 0 g of GRAPE.
//        [INFO] Simulation Info: Tick 20 started at tick 21 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1.
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 4 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 800000 g of ALMOND.
//        [INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 1200000 g of GRAPE.
//        [INFO] Simulation Info: Tick 21 started at tick 22 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1.
//        """.trimIndent()
//    }
//
//    suspend fun run4() {
//        result4()
//            .lineSequence()
//            .forEach { line ->
//                assertNextLine(line)
//            }
//        // run5()
//    }
//    private fun result4(): String {
//        return """
//        [IMPORTANT] Farm Action: Machine 4 performs SOWING on tile 1 for 4 days.
//        [IMPORTANT] Farm Sowing: Machine 4 has sowed WHEAT according to sowing plan 1.
//        [IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Simulation Info: Tick 22 started at tick 23 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Simulation Info: Tick 23 started at tick 24 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 2 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 1 for 4 days.
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 4 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Simulation Info: Tick 24 started at tick 1 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: WEEDING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 864000 g of WHEAT.
//        [INFO] Simulation Info: Tick 25 started at tick 2 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Simulation Info: Tick 26 started at tick 3 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 4 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Simulation Info: Tick 27 started at tick 4 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [DEBUG] Harvest Estimate: Required actions on tile 3 were not performed: CUTTING.
//        """.trimIndent()
//    }
//
//    suspend fun run5() {
//        result5()
//            .lineSequence()
//            .forEach { line ->
//                assertNextLine(line)
//            }
//        run6()
//    }
//    private fun result5(): String {
//        return """
//        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 400000 g of ALMOND.
//        [INFO] Simulation Info: Tick 28 started at tick 5 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 777600 g of WHEAT.
//        [INFO] Simulation Info: Tick 29 started at tick 6 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 2 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 1 for 4 days.
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 4 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 699840 g of WHEAT.
//        [INFO] Simulation Info: Tick 30 started at tick 7 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: WEEDING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 510183 g of WHEAT.
//        [DEBUG] Harvest Estimate: Required actions on tile 4 were not performed: MOWING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 1080000 g of GRAPE.
//        [INFO] Simulation Info: Tick 31 started at tick 8 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 413247 g of WHEAT.
//        [INFO] Simulation Info: Tick 32 started at tick 9 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 4 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 301256 g of WHEAT.
//        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 360000 g of ALMOND.
//        [INFO] Simulation Info: Tick 33 started at tick 10 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        """.trimIndent()
//    }
//
//    suspend fun run6() {
//        result6()
//            .lineSequence()
//            .forEach { line ->
//                assertNextLine(line)
//            }
//        run7()
//    }
//    private fun result6(): String {
//        return """
//        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 219615 g of WHEAT.
//        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 324000 g of ALMOND.
//        [INFO] Simulation Info: Tick 34 started at tick 11 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 4 performs HARVESTING on tile 1 for 4 days.
//        [IMPORTANT] Farm Harvest: Machine 4 has collected 219615 g of WHEAT harvest.
//        [IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm Machine: Machine 4 unloads 219615 g of WHEAT harvest in the shed.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [DEBUG] Harvest Estimate: Required actions on tile 3 were not performed: MOWING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 262440 g of ALMOND.
//        [INFO] Simulation Info: Tick 35 started at tick 12 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 2 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 4 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 236196 g of ALMOND.
//        [INFO] Simulation Info: Tick 36 started at tick 13 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 212576 g of ALMOND.
//        [DEBUG] Harvest Estimate: Required actions on tile 4 were not performed: MOWING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 972000 g of GRAPE.
//        [INFO] Simulation Info: Tick 37 started at tick 14 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 191318 g of ALMOND.
//        [INFO] Simulation Info: Tick 38 started at tick 15 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 4 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Simulation Info: Tick 39 started at tick 16 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        """.trimIndent()
//    }
//
//    suspend fun run7() {
//        result7()
//            .lineSequence()
//            .forEach { line ->
//                assertNextLine(line)
//            }
//        run8()
//    }
//    private fun result7(): String {
//        return """
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [DEBUG] Harvest Estimate: Required actions on tile 4 were not performed: CUTTING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 486000 g of GRAPE.
//        [INFO] Simulation Info: Tick 40 started at tick 17 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [DEBUG] Harvest Estimate: Required actions on tile 3 were not performed: MOWING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 172186 g of ALMOND.
//        [DEBUG] Harvest Estimate: Required actions on tile 4 were not performed: HARVESTING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 461700 g of GRAPE.
//        [INFO] Simulation Info: Tick 41 started at tick 18 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 2 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 4 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [DEBUG] Harvest Estimate: Required actions on tile 4 were not performed: HARVESTING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 438615 g of GRAPE.
//        [INFO] Simulation Info: Tick 42 started at tick 19 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [DEBUG] Harvest Estimate: Required actions on tile 3 were not performed: HARVESTING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 154967 g of ALMOND.
//        [DEBUG] Harvest Estimate: Required actions on tile 4 were not performed: HARVESTING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 416684 g of GRAPE.
//        [INFO] Simulation Info: Tick 43 started at tick 20 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [DEBUG] Harvest Estimate: Required actions on tile 3 were not performed: HARVESTING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 0 g of ALMOND.
//        [DEBUG] Harvest Estimate: Required actions on tile 4 were not performed: HARVESTING.
//        [INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 0 g of GRAPE.
//        [INFO] Simulation Info: Tick 44 started at tick 21 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 4 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 800000 g of ALMOND.
//        """.trimIndent()
//    }
//
//    suspend fun run8() {
//        result8()
//            .lineSequence()
//            .forEach { line ->
//                assertNextLine(line)
//            }
//    }
//    private fun result8(): String {
//        return """
//        [INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 1200000 g of GRAPE.
//        [INFO] Simulation Info: Tick 45 started at tick 22 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Simulation Info: Tick 46 started at tick 23 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Simulation Info: Tick 47 started at tick 24 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 2 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 4 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Simulation Info: Tick 48 started at tick 1 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [INFO] Simulation Info: Tick 49 started at tick 2 within the year.
//        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
//        [IMPORTANT] Farm: Farm 2 starts its actions.
//        [DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
//        [IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 3 for 4 days.
//        [IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.
//        [IMPORTANT] Farm: Farm 2 finished its actions.
//        [IMPORTANT] Simulation Info: Simulation ended at tick 50.
//        [IMPORTANT] Simulation Info: Simulation statistics are calculated.
//        [IMPORTANT] Simulation Statistics: Farm 2 collected 397379 g of harvest.
//        [IMPORTANT] Simulation Statistics: Total amount of POTATO harvested: 0 g.
//        [IMPORTANT] Simulation Statistics: Total amount of WHEAT harvested: 219615 g.
//        [IMPORTANT] Simulation Statistics: Total amount of OAT harvested: 0 g.
//        [IMPORTANT] Simulation Statistics: Total amount of PUMPKIN harvested: 177764 g.
//        [IMPORTANT] Simulation Statistics: Total amount of APPLE harvested: 0 g.
//        [IMPORTANT] Simulation Statistics: Total amount of GRAPE harvested: 0 g.
//        [IMPORTANT] Simulation Statistics: Total amount of ALMOND harvested: 0 g.
//        [IMPORTANT] Simulation Statistics: Total amount of CHERRY harvested: 0 g.
//        [IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 2000000 g.
//        """.trimIndent()
//    }
}
