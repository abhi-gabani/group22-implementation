package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * system test for scenario3
 */
class Jesus1 : ExampleSystemTestExtension() {
    override val name = "Jesus1"
    override val description = "sowing radius"
    // In map.json first tile has farm id =3, farm with id = 3 doesn't exist

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "SowingPlan/farms1.json"
    override val scenario = "SowingPlan/scenario1.json"
    override val map = "SowingPlan/map1.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 2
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
    }
    private fun result(): String = """
[INFO] Initialization Info: map1.json successfully parsed and validated.
[INFO] Initialization Info: farms1.json successfully parsed and validated.
[INFO] Initialization Info: scenario1.json successfully parsed and validated.
[INFO] Simulation Info: Simulation started at tick 6 within the year.
[INFO] Simulation Info: Tick 0 started at tick 6 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 1 finished its actions.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1,3,4,5,6.
[IMPORTANT] Farm Action: Machine 9 performs SOWING on tile 10 for 4 days.
[IMPORTANT] Farm Sowing: Machine 9 has sowed OAT according to sowing plan 1.
[IMPORTANT] Farm Action: Machine 9 performs SOWING on tile 11 for 4 days.
[IMPORTANT] Farm Sowing: Machine 9 has sowed OAT according to sowing plan 1.
[IMPORTANT] Farm Action: Machine 9 performs SOWING on tile 12 for 4 days.
[IMPORTANT] Farm Sowing: Machine 9 has sowed OAT according to sowing plan 1.
[IMPORTANT] Farm Machine: Machine 9 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 4 performs SOWING on tile 13 for 5 days.
[IMPORTANT] Farm Sowing: Machine 4 has sowed OAT according to sowing plan 1.
[IMPORTANT] Farm Action: Machine 4 performs SOWING on tile 36 for 5 days.
[IMPORTANT] Farm Sowing: Machine 4 has sowed OAT according to sowing plan 1.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 5 performs SOWING on tile 66 for 5 days.
[IMPORTANT] Farm Sowing: Machine 5 has sowed OAT according to sowing plan 1.
[IMPORTANT] Farm Action: Machine 5 performs SOWING on tile 69 for 5 days.
[IMPORTANT] Farm Sowing: Machine 5 has sowed OAT according to sowing plan 1.
[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 10 changed to 1080000 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 11 changed to 1080000 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 12 changed to 1080000 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 13 changed to 1080000 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 1239300 g of APPLE.
[INFO] Harvest Estimate: Harvest estimate on tile 36 changed to 1080000 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 66 changed to 1080000 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 69 changed to 1080000 g of OAT.
[INFO] Simulation Info: Tick 1 started at tick 7 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 29,30,40,50,60.
[IMPORTANT] Farm Action: Machine 13 performs SOWING on tile 6 for 4 days.
[IMPORTANT] Farm Sowing: Machine 13 has sowed OAT according to sowing plan 29.
[IMPORTANT] Farm Action: Machine 13 performs SOWING on tile 8 for 4 days.
[IMPORTANT] Farm Sowing: Machine 13 has sowed OAT according to sowing plan 29.
[IMPORTANT] Farm Action: Machine 13 performs SOWING on tile 63 for 4 days.
[IMPORTANT] Farm Sowing: Machine 13 has sowed OAT according to sowing plan 29.
[IMPORTANT] Farm Machine: Machine 13 is finished and returns to the shed at 37.
[IMPORTANT] Farm Action: Machine 12 performs SOWING on tile 62 for 5 days.
[IMPORTANT] Farm Sowing: Machine 12 has sowed OAT according to sowing plan 29.
[IMPORTANT] Farm Action: Machine 12 performs SOWING on tile 64 for 5 days.
    """.trimIndent()

    private fun result1(): String {
        return """
[IMPORTANT] Farm Sowing: Machine 12 has sowed OAT according to sowing plan 29.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm Action: Machine 14 performs SOWING on tile 65 for 5 days.
[IMPORTANT] Farm Sowing: Machine 14 has sowed OAT according to sowing plan 29.
[IMPORTANT] Farm Machine: Machine 14 is finished and returns to the shed at 37.
[IMPORTANT] Farm Action: Machine 15 performs SOWING on tile 67 for 5 days.
[IMPORTANT] Farm Sowing: Machine 15 has sowed OAT according to sowing plan 29.
[IMPORTANT] Farm Action: Machine 15 performs SOWING on tile 68 for 5 days.
[IMPORTANT] Farm Sowing: Machine 15 has sowed OAT according to sowing plan 29.
[IMPORTANT] Farm Machine: Machine 15 is finished and returns to the shed at 37.
[IMPORTANT] Farm Action: Machine 16 performs MOWING on tile 18 for 5 days.
[IMPORTANT] Farm Machine: Machine 16 is finished and returns to the shed at 37.
[IMPORTANT] Farm: Farm 1 finished its actions.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 3,4,5,6.
[IMPORTANT] Farm Action: Machine 9 performs WEEDING on tile 10 for 4 days.
[IMPORTANT] Farm Action: Machine 9 performs WEEDING on tile 11 for 4 days.
[IMPORTANT] Farm Action: Machine 9 performs WEEDING on tile 12 for 4 days.
[IMPORTANT] Farm Machine: Machine 9 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 4 performs WEEDING on tile 13 for 5 days.
[IMPORTANT] Farm Action: Machine 4 performs WEEDING on tile 36 for 5 days.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm Action: Machine 5 performs WEEDING on tile 66 for 5 days.
[IMPORTANT] Farm Action: Machine 5 performs WEEDING on tile 69 for 5 days.
[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 30.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 6 changed to 777600 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 8 changed to 777600 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 10 changed to 874800 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 11 changed to 874800 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 12 changed to 874800 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 13 changed to 874800 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 903449 g of APPLE.
[INFO] Harvest Estimate: Harvest estimate on tile 36 changed to 874800 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 62 changed to 777600 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 63 changed to 777600 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 64 changed to 777600 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 65 changed to 777600 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 66 changed to 874800 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 67 changed to 777600 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 68 changed to 777600 g of OAT.
[INFO] Harvest Estimate: Harvest estimate on tile 69 changed to 874800 g of OAT.
[IMPORTANT] Simulation Info: Simulation ended at tick 2.
[IMPORTANT] Simulation Info: Simulation statistics are calculated.
[IMPORTANT] Simulation Statistics: Farm 1 collected 0 g of harvest.
[IMPORTANT] Simulation Statistics: Farm 2 collected 0 g of harvest.
[IMPORTANT] Simulation Statistics: Total amount of POTATO harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of WHEAT harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of OAT harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of PUMPKIN harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of APPLE harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of GRAPE harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of ALMOND harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of CHERRY harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 16447849 g.
        """.trimIndent()
    }
}
