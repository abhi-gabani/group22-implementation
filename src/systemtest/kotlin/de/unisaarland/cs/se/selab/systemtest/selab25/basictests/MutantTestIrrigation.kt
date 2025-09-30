package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/** */
class MutantTestIrrigation : ExampleSystemTestExtension() {
    override val name = "MutantTestIrrigation"
    override val description =
        ""

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "MutantTestIrrigation/farm.json"
    override val scenario = "MutantTestIrrigation/scenario.json"
    override val map = "MutantTestIrrigation/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 1

    private val expectedOutput = """
        [INFO] Initialization Info: map.json successfully parsed and validated.
        [INFO] Initialization Info: farm.json successfully parsed and validated.
        [INFO] Initialization Info: scenario.json successfully parsed and validated.
        [INFO] Simulation Info: Simulation started at tick 1 within the year.
        [INFO] Simulation Info: Tick 0 started at tick 1 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 0 starts its actions.
        [DEBUG] Farm: Farm 0 has the following active sowing plans it intends to pursue in this tick: 0.
        [IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 2 for 2 days.
        [IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
        [IMPORTANT] Farm: Farm 0 finished its actions.
        [INFO] Simulation Info: Tick 1 started at tick 2 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 0 starts its actions.
        [DEBUG] Farm: Farm 0 has the following active sowing plans it intends to pursue in this tick: 0.
        [IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 2 for 2 days.
        [IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
        [IMPORTANT] Farm: Farm 0 finished its actions.
        [INFO] Simulation Info: Tick 2 started at tick 3 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 0 starts its actions.
        [DEBUG] Farm: Farm 0 has the following active sowing plans it intends to pursue in this tick: 0.
        [IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 2 for 2 days.
        [IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
        [IMPORTANT] Farm: Farm 0 finished its actions.
        [INFO] Simulation Info: Tick 3 started at tick 4 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 0 starts its actions.
        [DEBUG] Farm: Farm 0 has the following active sowing plans it intends to pursue in this tick: 0.
        [IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 2 for 2 days.
        [IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
        [IMPORTANT] Farm: Farm 0 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 2 were not performed: CUTTING.
        [INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 600000 g of CHERRY.
        [INFO] Simulation Info: Tick 4 started at tick 5 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 0 starts its actions.
        [DEBUG] Farm: Farm 0 has the following active sowing plans it intends to pursue in this tick: 0.
        [IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 2 for 2 days.
        [IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
        [IMPORTANT] Farm: Farm 0 finished its actions.
        [IMPORTANT] Simulation Info: Simulation ended at tick 5.
        [IMPORTANT] Simulation Info: Simulation statistics are calculated.
        [IMPORTANT] Simulation Statistics: Farm 0 collected 0 g of harvest.
        [IMPORTANT] Simulation Statistics: Total amount of POTATO harvested: 0 g.
        [IMPORTANT] Simulation Statistics: Total amount of WHEAT harvested: 0 g.
        [IMPORTANT] Simulation Statistics: Total amount of OAT harvested: 0 g.
        [IMPORTANT] Simulation Statistics: Total amount of PUMPKIN harvested: 0 g.
        [IMPORTANT] Simulation Statistics: Total amount of APPLE harvested: 0 g.
        [IMPORTANT] Simulation Statistics: Total amount of GRAPE harvested: 0 g.
        [IMPORTANT] Simulation Statistics: Total amount of ALMOND harvested: 0 g.
        [IMPORTANT] Simulation Statistics: Total amount of CHERRY harvested: 0 g.
        [IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 600000 g.
    """.trimIndent()

    override suspend fun run() {
        for (line in expectedOutput.lines()) {
            assertNextLine(line)
        }
    }
}
