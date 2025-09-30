package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * system test for scenario3
 */
class Everything : ExampleSystemTestExtension() {
    override val name = "Everything"
    override val description =
        "testing every machine, every plant, every incident"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Everything/farms.json"
    override val scenario = "Everything/scenario.json"
    override val map = "Everything/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 30
    override val startYearTick = 6

    override suspend fun run() {
        result()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
        result1()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
        result2()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
        result3()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
        result4()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
        result5()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
        result6()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
        result7()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
        result8()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
    }
    private fun result(): String = """
[INFO] Initialization Info: map.json successfully parsed and validated.
[INFO] Initialization Info: farms.json successfully parsed and validated.
[INFO] Initialization Info: scenario.json successfully parsed and validated.
[INFO] Simulation Info: Simulation started at tick 6 within the year.
[INFO] Simulation Info: Tick 0 started at tick 6 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[INFO] Cloud Movement: Cloud 3 with 4000 L water moved from tile 23 to tile 22.
[INFO] Cloud Movement: Cloud 3 with 4000 L water moved from tile 22 to tile 21.
[INFO] Cloud Movement: Cloud 3 with 4000 L water moved from tile 21 to tile 20.
[INFO] Cloud Movement: Cloud 3 with 4000 L water moved from tile 20 to tile 18.
[IMPORTANT] Cloud Union: Clouds 5 and 3 united to cloud 10 with 6000 L water and duration -1 on tile 18.
[INFO] Cloud Movement: Cloud 9 with 4500 L water moved from tile 12 to tile 10.
[DEBUG] Cloud Movement: On tile 12, the amount of sunlight is 123.
[INFO] Cloud Movement: Cloud 9 with 4500 L water moved from tile 10 to tile 9.
[DEBUG] Cloud Movement: On tile 10, the amount of sunlight is 123.
[INFO] Cloud Movement: Cloud 9 with 4500 L water moved from tile 9 to tile 8.
[INFO] Cloud Movement: Cloud 9 with 4500 L water moved from tile 8 to tile 6.
[IMPORTANT] Cloud Rain: Cloud 10 on tile 18 rained down 100 L water.
[INFO] Cloud Movement: Cloud 10 with 5900 L water moved from tile 18 to tile 17.
[DEBUG] Cloud Movement: On tile 18, the amount of sunlight is 123.
[IMPORTANT] Cloud Rain: Cloud 10 on tile 17 rained down 100 L water.
[INFO] Cloud Movement: Cloud 10 with 5800 L water moved from tile 17 to tile 150.
[DEBUG] Cloud Movement: On tile 17, the amount of sunlight is 123.
[IMPORTANT] Cloud Rain: Cloud 10 on tile 150 rained down 100 L water.
[INFO] Cloud Movement: Cloud 10 with 5700 L water moved from tile 150 to tile 16.
[DEBUG] Cloud Movement: On tile 150, the amount of sunlight is 123.
[INFO] Cloud Dissipation: Cloud 10 got stuck on tile 16.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3,4,5,6.
[IMPORTANT] Farm Action: Machine 4 performs SOWING on tile 13 for 2 days.
[IMPORTANT] Farm Sowing: Machine 4 has sowed OAT according to sowing plan 6.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 1 finished its actions.
[IMPORTANT] Incident: Incident 0 of type CITY_EXPANSION happened and affected tiles 69.
[IMPORTANT] Incident: Incident 2 of type ANIMAL_ATTACK happened and affected tiles 11,18.
[IMPORTANT] Incident: Incident 3 of type BEE_HAPPY happened and affected tiles .
[IMPORTANT] Incident: Incident 4 of type CLOUD_CREATION happened and affected tiles 8,9,10,11,12,51,58,59.
[IMPORTANT] Incident: Incident 5 of type DROUGHT happened and affected tiles 17.
[INFO] Harvest Estimate: Harvest estimate on tile 13 changed to 1080000 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 0 g of APPLE.
    """.trimIndent()

    private fun result1(): String {
        return """
[INFO] Harvest Estimate: Harvest estimate on tile 18 changed to 600000 g of GRAPE.
[INFO] Simulation Info: Tick 1 started at tick 7 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Cloud Rain: Cloud 11 on tile 8 rained down 5000 L water.
[INFO] Cloud Dissipation: Cloud 11 dissipates on tile 8.
[IMPORTANT] Cloud Rain: Cloud 12 on tile 9 rained down 5000 L water.
[INFO] Cloud Dissipation: Cloud 12 dissipates on tile 9.
[IMPORTANT] Cloud Rain: Cloud 13 on tile 10 rained down 140 L water.
[INFO] Cloud Movement: Cloud 13 with 4860 L water moved from tile 10 to tile 9.
[DEBUG] Cloud Movement: On tile 10, the amount of sunlight is 137.
[INFO] Cloud Movement: Cloud 13 with 4860 L water moved from tile 9 to tile 8.
[INFO] Cloud Movement: Cloud 13 with 4860 L water moved from tile 8 to tile 6.
[IMPORTANT] Cloud Union: Clouds 9 and 13 united to cloud 19 with 9360 L water and duration -1 on tile 6.
[IMPORTANT] Cloud Rain: Cloud 14 on tile 11 rained down 140 L water.
[IMPORTANT] Cloud Rain: Cloud 15 on tile 12 rained down 140 L water.
[INFO] Cloud Movement: Cloud 15 with 4860 L water moved from tile 12 to tile 10.
[DEBUG] Cloud Movement: On tile 12, the amount of sunlight is 137.
[INFO] Cloud Movement: Cloud 15 with 4860 L water moved from tile 10 to tile 9.
[DEBUG] Cloud Movement: On tile 10, the amount of sunlight is 134.
[INFO] Cloud Movement: Cloud 15 with 4860 L water moved from tile 9 to tile 8.
[INFO] Cloud Movement: Cloud 15 with 4860 L water moved from tile 8 to tile 6.
[IMPORTANT] Cloud Union: Clouds 19 and 15 united to cloud 20 with 14220 L water and duration -1 on tile 6.
[IMPORTANT] Cloud Rain: Cloud 16 on tile 51 rained down 5000 L water.
[INFO] Cloud Dissipation: Cloud 16 dissipates on tile 51.
[IMPORTANT] Cloud Rain: Cloud 17 on tile 58 rained down 5000 L water.
[INFO] Cloud Dissipation: Cloud 17 dissipates on tile 58.
[IMPORTANT] Cloud Rain: Cloud 18 on tile 59 rained down 5000 L water.
[INFO] Cloud Dissipation: Cloud 18 dissipates on tile 59.
[IMPORTANT] Cloud Rain: Cloud 20 on tile 6 rained down 14220 L water.
[INFO] Cloud Dissipation: Cloud 20 dissipates on tile 6.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 90.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3,4,5.
[IMPORTANT] Farm Action: Machine 4 performs SOWING on tile 11 for 2 days.
[IMPORTANT] Farm Sowing: Machine 4 has sowed POTATO according to sowing plan 4.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 5 performs WEEDING on tile 13 for 2 days.
[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 12 performs MOWING on tile 18 for 2 days.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 13 changed to 874800 g of OAT.
[INFO] Simulation Info: Tick 2 started at tick 8 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 90.
        """.trimIndent()
    }

    private fun result2(): String {
        return """
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3,5.
[IMPORTANT] Farm Action: Machine 4 performs WEEDING on tile 13 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 13 changed to 708588 g of OAT.
[INFO] Simulation Info: Tick 3 started at tick 9 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 118.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3,5.
[IMPORTANT] Farm Action: Machine 4 performs WEEDING on tile 11 for 2 days.
[IMPORTANT] Farm Action: Machine 4 performs WEEDING on tile 13 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 13 changed to 516560 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 120 changed to 720000 g of ALMOND.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 1080000 g of CHERRY.
[INFO] Simulation Info: Tick 4 started at tick 10 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 118.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3,5.
[IMPORTANT] Farm Action: Machine 4 performs SOWING on tile 12 for 2 days.
[IMPORTANT] Farm Sowing: Machine 4 has sowed PUMPKIN according to sowing plan 5.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 12 changed to 450000 g of PUMPKIN.
[INFO] Harvest Estimate: Harvest estimate on tile 13 changed to 376571 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 120 changed to 648000 g of ALMOND.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 972000 g of CHERRY.
[INFO] Simulation Info: Tick 5 started at tick 11 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 118.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
[IMPORTANT] Farm Action: Machine 4 performs WEEDING on tile 11 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 12 performs MOWING on tile 120 for 2 days.
        """.trimIndent()
    }

    private fun result3(): String {
        return """
[IMPORTANT] Farm Action: Machine 12 performs MOWING on tile 150 for 2 days.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 12 changed to 405000 g of PUMPKIN.
[INFO] Harvest Estimate: Harvest estimate on tile 13 changed to 274518 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 120 changed to 583200 g of ALMOND.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 874800 g of CHERRY.
[INFO] Simulation Info: Tick 6 started at tick 12 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 1 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 118.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
[IMPORTANT] Farm Action: Machine 4 performs IRRIGATING on tile 12 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 12 performs IRRIGATING on tile 120 for 2 days.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm: Farm 1 finished its actions.
[DEBUG] Harvest Estimate: Required actions on tile 12 were not performed: WEEDING.
[INFO] Harvest Estimate: Harvest estimate on tile 12 changed to 328050 g of PUMPKIN.
[INFO] Harvest Estimate: Harvest estimate on tile 13 changed to 200123 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 120 changed to 524880 g of ALMOND.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 787320 g of CHERRY.
[INFO] Simulation Info: Tick 7 started at tick 13 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 2 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 118.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
[IMPORTANT] Farm Action: Machine 4 performs HARVESTING on tile 13 for 2 days.
[IMPORTANT] Farm Harvest: Machine 4 has collected 200123 g of OAT harvest.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm Machine: Machine 4 unloads 200123 g of OAT harvest in the shed.
[IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 11 for 2 days.
[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 12 performs HARVESTING on tile 150 for 2 days.
[IMPORTANT] Farm Harvest: Machine 12 has collected 787320 g of CHERRY harvest.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm Machine: Machine 12 unloads 787320 g of CHERRY harvest in the shed.
[IMPORTANT] Farm Action: Machine 13 performs MOWING on tile 18 for 2 days.
[IMPORTANT] Farm Machine: Machine 13 is finished and returns to the shed at 37.
[IMPORTANT] Farm: Farm 1 finished its actions.
[DEBUG] Harvest Estimate: Required actions on tile 11 were not performed: WEEDING.
[INFO] Harvest Estimate: Harvest estimate on tile 11 changed to 900000 g of POTATO.
[INFO] Harvest Estimate: Harvest estimate on tile 12 changed to 295245 g of PUMPKIN.
[INFO] Harvest Estimate: Harvest estimate on tile 120 changed to 472392 g of ALMOND.
[INFO] Simulation Info: Tick 8 started at tick 14 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 118.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
        """.trimIndent()
    }

    private fun result4(): String {
        return """
[IMPORTANT] Farm Action: Machine 4 performs WEEDING on tile 12 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 12 performs CUTTING on tile 18 for 2 days.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 12 changed to 265720 g of PUMPKIN.
[INFO] Harvest Estimate: Harvest estimate on tile 120 changed to 425152 g of ALMOND.
[INFO] Simulation Info: Tick 9 started at tick 15 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 2 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 104.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
[IMPORTANT] Farm Action: Machine 4 performs WEEDING on tile 11 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 12 performs IRRIGATING on tile 18 for 2 days.
[IMPORTANT] Farm Action: Machine 12 performs IRRIGATING on tile 150 for 2 days.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 12 changed to 239148 g of PUMPKIN.
[INFO] Simulation Info: Tick 10 started at tick 16 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 104.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
[IMPORTANT] Farm Action: Machine 4 performs WEEDING on tile 12 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 12 performs HARVESTING on tile 120 for 2 days.
[IMPORTANT] Farm Harvest: Machine 12 has collected 425152 g of ALMOND harvest.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm Machine: Machine 12 unloads 425152 g of ALMOND harvest in the shed.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 12 changed to 215233 g of PUMPKIN.
[INFO] Simulation Info: Tick 11 started at tick 17 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 76.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
[IMPORTANT] Farm Action: Machine 4 performs HARVESTING on tile 11 for 2 days.
[IMPORTANT] Farm Harvest: Machine 4 has collected 900000 g of POTATO harvest.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm Machine: Machine 4 unloads 900000 g of POTATO harvest in the shed.
[IMPORTANT] Farm Action: Machine 5 performs HARVESTING on tile 12 for 2 days.
[IMPORTANT] Farm Harvest: Machine 5 has collected 215233 g of PUMPKIN harvest.
[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 30.
[IMPORTANT] Farm Machine: Machine 5 unloads 215233 g of PUMPKIN harvest in the shed.
[IMPORTANT] Farm: Farm 2 finished its actions.
        """.trimIndent()
    }

    private fun result5(): String {
        return """
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 12 performs HARVESTING on tile 18 for 2 days.
[IMPORTANT] Farm Harvest: Machine 12 has collected 600000 g of GRAPE harvest.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm Machine: Machine 12 unloads 600000 g of GRAPE harvest in the shed.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 12 started at tick 18 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 76.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 13 started at tick 19 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 62.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
[IMPORTANT] Farm Action: Machine 4 performs SOWING on tile 10 for 2 days.
[IMPORTANT] Farm Sowing: Machine 4 has sowed WHEAT according to sowing plan 3.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 12 performs IRRIGATING on tile 120 for 2 days.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm: Farm 1 finished its actions.
[DEBUG] Harvest Estimate: Required actions on tile 10 were not performed: IRRIGATING.
[INFO] Harvest Estimate: Harvest estimate on tile 10 changed to 1499900 g of WHEAT.
[INFO] Simulation Info: Tick 14 started at tick 20 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 62.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 4 performs IRRIGATING on tile 10 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 15 started at tick 21 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 48.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 12 performs CUTTING on tile 120 for 2 days.
[IMPORTANT] Farm Action: Machine 12 performs CUTTING on tile 150 for 2 days.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm: Farm 1 finished its actions.
        """.trimIndent()
    }

    private fun result6(): String {
        return """
[INFO] Harvest Estimate: Harvest estimate on tile 18 changed to 1200000 g of GRAPE.
[INFO] Harvest Estimate: Harvest estimate on tile 120 changed to 800000 g of ALMOND.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 1200000 g of CHERRY.
[INFO] Simulation Info: Tick 16 started at tick 22 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 48.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 4 performs WEEDING on tile 10 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 17 started at tick 23 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 34.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 12 performs IRRIGATING on tile 18 for 2 days.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 18 started at tick 24 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 34.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 12 performs IRRIGATING on tile 150 for 2 days.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 19 started at tick 1 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 48.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 20 started at tick 2 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 1 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 48.
[IMPORTANT] Farm: Farm 2 starts its actions.
        """.trimIndent()
    }

    private fun result7(): String {
        return """
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 4 performs IRRIGATING on tile 10 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 12 performs IRRIGATING on tile 120 for 2 days.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 21 started at tick 3 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 62.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 22 started at tick 4 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 62.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 4 performs WEEDING on tile 10 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 23 started at tick 5 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 76.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 10 changed to 1349910 g of WHEAT.
[INFO] Simulation Info: Tick 24 started at tick 6 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 76.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 1 finished its actions.
        """.trimIndent()
    }

    private fun result8(): String {
        return """
[INFO] Harvest Estimate: Harvest estimate on tile 10 changed to 1214919 g of WHEAT.
[INFO] Simulation Info: Tick 25 started at tick 7 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 90.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 12 performs IRRIGATING on tile 18 for 2 days.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 10 changed to 984084 g of WHEAT.
[DEBUG] Harvest Estimate: Required actions on tile 18 were not performed: MOWING.
[INFO] Harvest Estimate: Harvest estimate on tile 18 changed to 1080000 g of GRAPE.
[INFO] Simulation Info: Tick 26 started at tick 8 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 90.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 4 performs IRRIGATING on tile 10 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 10 changed to 797107 g of WHEAT.
[INFO] Simulation Info: Tick 27 started at tick 9 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 2 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 118.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 12 performs IRRIGATING on tile 120 for 2 days.
[IMPORTANT] Farm Action: Machine 12 performs IRRIGATING on tile 150 for 2 days.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 10 changed to 581090 g of WHEAT.
[INFO] Harvest Estimate: Harvest estimate on tile 120 changed to 720000 g of ALMOND.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 1080000 g of CHERRY.
[INFO] Simulation Info: Tick 28 started at tick 10 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 118.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 1 finished its actions.
[IMPORTANT] Incident: Incident 9 of type BROKEN_MACHINE happened and affected tiles 37.
[INFO] Harvest Estimate: Harvest estimate on tile 10 changed to 423613 g of WHEAT.
[INFO] Harvest Estimate: Harvest estimate on tile 120 changed to 648000 g of ALMOND.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 972000 g of CHERRY.
        """.trimIndent()
    }
}
