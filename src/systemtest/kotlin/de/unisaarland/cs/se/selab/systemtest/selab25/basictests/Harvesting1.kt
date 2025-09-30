package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * system test for scenario3
 */
class Harvesting1 : ExampleSystemTestExtension() {
    override val name = "Harvesting1"
    override val description =
        "idk what i'm testing here, but this should pass, if not we have a problem"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Harvesting/farms.json"
    override val scenario = "Harvesting/scenario.json"
    override val map = "Harvesting/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 18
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
[INFO] Cloud Movement: Cloud 3 with 4000 L water moved from tile 23 to tile 22.
[INFO] Cloud Movement: Cloud 3 with 4000 L water moved from tile 22 to tile 21.
[INFO] Cloud Movement: Cloud 3 with 4000 L water moved from tile 21 to tile 20.
[INFO] Cloud Movement: Cloud 3 with 4000 L water moved from tile 20 to tile 18.
[IMPORTANT] Cloud Union: Clouds 5 and 3 united to cloud 10 with 6000 L water and duration -1 on tile 18.
[INFO] Cloud Movement: Cloud 9 with 4500 L water moved from tile 12 to tile 10.
[DEBUG] Cloud Movement: On tile 12, the amount of sunlight is 95.
[INFO] Cloud Movement: Cloud 9 with 4500 L water moved from tile 10 to tile 9.
[DEBUG] Cloud Movement: On tile 10, the amount of sunlight is 95.
[INFO] Cloud Movement: Cloud 9 with 4500 L water moved from tile 9 to tile 8.
[INFO] Cloud Movement: Cloud 9 with 4500 L water moved from tile 8 to tile 6.
[IMPORTANT] Cloud Rain: Cloud 10 on tile 18 rained down 100 L water.
[INFO] Cloud Movement: Cloud 10 with 5900 L water moved from tile 18 to tile 17.
[DEBUG] Cloud Movement: On tile 18, the amount of sunlight is 95.
[IMPORTANT] Cloud Rain: Cloud 10 on tile 17 rained down 100 L water.
[INFO] Cloud Movement: Cloud 10 with 5800 L water moved from tile 17 to tile 150.
[DEBUG] Cloud Movement: On tile 17, the amount of sunlight is 95.
[IMPORTANT] Cloud Rain: Cloud 10 on tile 150 rained down 100 L water.
[INFO] Cloud Movement: Cloud 10 with 5700 L water moved from tile 150 to tile 16.
[DEBUG] Cloud Movement: On tile 150, the amount of sunlight is 95.
[INFO] Cloud Dissipation: Cloud 10 got stuck on tile 16.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3,4,5,6.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Incident: Incident 2 of type ANIMAL_ATTACK happened and affected tiles 11,18.
[IMPORTANT] Incident: Incident 3 of type BEE_HAPPY happened and affected tiles .
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 1530000 g of APPLE.
[INFO] Harvest Estimate: Harvest estimate on tile 18 changed to 600000 g of GRAPE.
[INFO] Simulation Info: Tick 1 started at tick 2 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3,4,5,6.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 1377000 g of APPLE.
[INFO] Simulation Info: Tick 2 started at tick 3 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3,4,5,6.
[IMPORTANT] Farm Action: Machine 9 performs CUTTING on tile 17 for 2 days.
[IMPORTANT] Farm Machine: Machine 9 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 11 performs CUTTING on tile 120 for 2 days.
[IMPORTANT] Farm Machine: Machine 11 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 8 performs CUTTING on tile 150 for 2 days.
[IMPORTANT] Farm Machine: Machine 8 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 1115370 g of APPLE.
[INFO] Simulation Info: Tick 3 started at tick 4 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3,4,5,6.
[IMPORTANT] Farm: Farm 2 finished its actions.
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
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 903449 g of APPLE.
[INFO] Simulation Info: Tick 4 started at tick 5 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3,4,5,6.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 658613 g of APPLE.
[INFO] Simulation Info: Tick 5 started at tick 6 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3,4,5,6.
[IMPORTANT] Farm Action: Machine 5 performs SOWING on tile 13 for 2 days.
[IMPORTANT] Farm Sowing: Machine 5 has sowed OAT according to sowing plan 6.
[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 13 changed to 1080000 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 480127 g of APPLE.
[INFO] Simulation Info: Tick 6 started at tick 7 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3,4,5.
[IMPORTANT] Farm Action: Machine 4 performs SOWING on tile 11 for 2 days.
[IMPORTANT] Farm Sowing: Machine 4 has sowed POTATO according to sowing plan 4.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 5 performs WEEDING on tile 13 for 2 days.
[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 10 performs MOWING on tile 18 for 2 days.
[IMPORTANT] Farm Machine: Machine 10 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 11 performs IRRIGATING on tile 120 for 2 days.
[IMPORTANT] Farm Machine: Machine 11 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 13 changed to 874800 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 350011 g of APPLE.
[INFO] Simulation Info: Tick 7 started at tick 8 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3,5.
[IMPORTANT] Farm Action: Machine 4 performs IRRIGATING on tile 11 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 5 performs WEEDING on tile 13 for 2 days.
[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 13 changed to 708588 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 255157 g of APPLE.
[INFO] Simulation Info: Tick 8 started at tick 9 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3,5.
[IMPORTANT] Farm Action: Machine 4 performs WEEDING on tile 11 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 13 for 2 days.
[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 10 performs IRRIGATING on tile 18 for 2 days.
[IMPORTANT] Farm Machine: Machine 10 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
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
[INFO] Harvest Estimate: Harvest estimate on tile 11 changed to 900000 g of POTATO.
[DEBUG] Harvest Estimate: Required actions on tile 13 were not performed: WEEDING.
[INFO] Harvest Estimate: Harvest estimate on tile 13 changed to 464904 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 167407 g of APPLE.
[INFO] Harvest Estimate: Harvest estimate on tile 120 changed to 720000 g of ALMOND.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 1080000 g of CHERRY.
[INFO] Simulation Info: Tick 9 started at tick 10 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3,5.
[IMPORTANT] Farm Action: Machine 7 performs SOWING on tile 12 for 2 days.
[IMPORTANT] Farm Sowing: Machine 7 has sowed PUMPKIN according to sowing plan 5.
[IMPORTANT] Farm Machine: Machine 7 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 8 performs IRRIGATING on tile 150 for 2 days.
[IMPORTANT] Farm Machine: Machine 8 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 11 changed to 810000 g of POTATO.
[DEBUG] Harvest Estimate: Required actions on tile 12 were not performed: IRRIGATING.
[INFO] Harvest Estimate: Harvest estimate on tile 12 changed to 449850 g of PUMPKIN.
[INFO] Harvest Estimate: Harvest estimate on tile 13 changed to 338913 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 109835 g of APPLE.
[INFO] Harvest Estimate: Harvest estimate on tile 120 changed to 648000 g of ALMOND.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 972000 g of CHERRY.
[INFO] Simulation Info: Tick 10 started at tick 11 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
[IMPORTANT] Farm Action: Machine 4 performs WEEDING on tile 11 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 7 performs IRRIGATING on tile 12 for 2 days.
[IMPORTANT] Farm Machine: Machine 7 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 8 performs MOWING on tile 150 for 2 days.
[IMPORTANT] Farm Machine: Machine 8 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 9 performs IRRIGATING on tile 17 for 2 days.
[IMPORTANT] Farm Machine: Machine 9 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 11 performs MOWING on tile 120 for 2 days.
[IMPORTANT] Farm Machine: Machine 11 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 11 changed to 729000 g of POTATO.
[INFO] Harvest Estimate: Harvest estimate on tile 12 changed to 404865 g of PUMPKIN.
[INFO] Harvest Estimate: Harvest estimate on tile 13 changed to 247066 g of OAT.
[DEBUG] Harvest Estimate: Required actions on tile 17 were not performed: MOWING.
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 64854 g of APPLE.
[INFO] Harvest Estimate: Harvest estimate on tile 120 changed to 583200 g of ALMOND.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 874800 g of CHERRY.
[INFO] Simulation Info: Tick 11 started at tick 12 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
[IMPORTANT] Farm Action: Machine 7 performs WEEDING on tile 12 for 2 days.
[IMPORTANT] Farm Machine: Machine 7 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 11 changed to 656100 g of POTATO.
[INFO] Harvest Estimate: Harvest estimate on tile 12 changed to 364378 g of PUMPKIN.
[INFO] Harvest Estimate: Harvest estimate on tile 13 changed to 180110 g of OAT.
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
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 42549 g of APPLE.
[INFO] Harvest Estimate: Harvest estimate on tile 120 changed to 524880 g of ALMOND.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 787320 g of CHERRY.
[INFO] Simulation Info: Tick 12 started at tick 13 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
[IMPORTANT] Farm Action: Machine 8 performs HARVESTING on tile 150 for 2 days.
[IMPORTANT] Farm Harvest: Machine 8 has collected 787320 g of CHERRY harvest.
[IMPORTANT] Farm Machine: Machine 8 is finished and returns to the shed at 30.
[IMPORTANT] Farm Machine: Machine 8 unloads 787320 g of CHERRY harvest in the shed.
[IMPORTANT] Farm Action: Machine 5 performs HARVESTING on tile 13 for 2 days.
[IMPORTANT] Farm Harvest: Machine 5 has collected 180110 g of OAT harvest.
[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 30.
[IMPORTANT] Farm Machine: Machine 5 unloads 180110 g of OAT harvest in the shed.
[IMPORTANT] Farm Action: Machine 4 performs WEEDING on tile 11 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 10 performs MOWING on tile 18 for 2 days.
[IMPORTANT] Farm Machine: Machine 10 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 11 changed to 590490 g of POTATO.
[INFO] Harvest Estimate: Harvest estimate on tile 12 changed to 327940 g of PUMPKIN.
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 27915 g of APPLE.
[INFO] Harvest Estimate: Harvest estimate on tile 120 changed to 472392 g of ALMOND.
[INFO] Simulation Info: Tick 13 started at tick 14 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
[IMPORTANT] Farm Action: Machine 10 performs CUTTING on tile 18 for 2 days.
[IMPORTANT] Farm Machine: Machine 10 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 4 performs IRRIGATING on tile 11 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 7 performs WEEDING on tile 12 for 2 days.
[IMPORTANT] Farm Machine: Machine 7 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 11 performs IRRIGATING on tile 120 for 2 days.
[IMPORTANT] Farm Machine: Machine 11 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 11 changed to 531441 g of POTATO.
[INFO] Harvest Estimate: Harvest estimate on tile 12 changed to 295146 g of PUMPKIN.
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 18314 g of APPLE.
[INFO] Harvest Estimate: Harvest estimate on tile 120 changed to 425152 g of ALMOND.
[INFO] Simulation Info: Tick 14 started at tick 15 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
[IMPORTANT] Farm Action: Machine 4 performs WEEDING on tile 11 for 2 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 12 changed to 265631 g of PUMPKIN.
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 12014 g of APPLE.
[INFO] Simulation Info: Tick 15 started at tick 16 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
[IMPORTANT] Farm Action: Machine 11 performs HARVESTING on tile 120 for 2 days.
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
[IMPORTANT] Farm Harvest: Machine 11 has collected 425152 g of ALMOND harvest.
[IMPORTANT] Farm Machine: Machine 11 is finished and returns to the shed at 30.
[IMPORTANT] Farm Machine: Machine 11 unloads 425152 g of ALMOND harvest in the shed.
[IMPORTANT] Farm Action: Machine 7 performs IRRIGATING on tile 12 for 2 days.
[IMPORTANT] Farm Machine: Machine 7 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[DEBUG] Harvest Estimate: Required actions on tile 12 were not performed: WEEDING.
[INFO] Harvest Estimate: Harvest estimate on tile 12 changed to 215160 g of PUMPKIN.
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 7881 g of APPLE.
[INFO] Simulation Info: Tick 16 started at tick 17 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
[IMPORTANT] Farm Action: Machine 9 performs HARVESTING on tile 17 for 2 days.
[IMPORTANT] Farm Harvest: Machine 9 has collected 7881 g of APPLE harvest.
[IMPORTANT] Farm Machine: Machine 9 is finished and returns to the shed at 30.
[IMPORTANT] Farm Machine: Machine 9 unloads 7881 g of APPLE harvest in the shed.
[IMPORTANT] Farm Action: Machine 10 performs HARVESTING on tile 18 for 2 days.
[IMPORTANT] Farm Harvest: Machine 10 has collected 600000 g of GRAPE harvest.
[IMPORTANT] Farm Machine: Machine 10 is finished and returns to the shed at 30.
[IMPORTANT] Farm Machine: Machine 10 unloads 600000 g of GRAPE harvest in the shed.
[IMPORTANT] Farm Action: Machine 4 performs HARVESTING on tile 11 for 2 days.
[IMPORTANT] Farm Harvest: Machine 4 has collected 531441 g of POTATO harvest.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm Machine: Machine 4 unloads 531441 g of POTATO harvest in the shed.
[IMPORTANT] Farm Action: Machine 7 performs HARVESTING on tile 12 for 2 days.
[IMPORTANT] Farm Harvest: Machine 7 has collected 215160 g of PUMPKIN harvest.
[IMPORTANT] Farm Machine: Machine 7 is finished and returns to the shed at 30.
[IMPORTANT] Farm Machine: Machine 7 unloads 215160 g of PUMPKIN harvest in the shed.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Simulation Info: Tick 17 started at tick 18 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3.
[IMPORTANT] Farm Action: Machine 10 performs IRRIGATING on tile 18 for 2 days.
[IMPORTANT] Farm Machine: Machine 10 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[IMPORTANT] Simulation Info: Simulation ended at tick 18.
[IMPORTANT] Simulation Info: Simulation statistics are calculated.
[IMPORTANT] Simulation Statistics: Farm 2 collected 2747064 g of harvest.
[IMPORTANT] Simulation Statistics: Total amount of POTATO harvested: 531441 g.
[IMPORTANT] Simulation Statistics: Total amount of WHEAT harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of OAT harvested: 180110 g.
[IMPORTANT] Simulation Statistics: Total amount of PUMPKIN harvested: 215160 g.
[IMPORTANT] Simulation Statistics: Total amount of APPLE harvested: 7881 g.
[IMPORTANT] Simulation Statistics: Total amount of GRAPE harvested: 600000 g.
[IMPORTANT] Simulation Statistics: Total amount of ALMOND harvested: 425152 g.
[IMPORTANT] Simulation Statistics: Total amount of CHERRY harvested: 787320 g.
[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 0 g.
        """.trimIndent()
    }
}
