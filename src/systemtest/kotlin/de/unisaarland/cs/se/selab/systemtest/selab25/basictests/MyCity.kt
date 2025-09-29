package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * checks Machine functionality
 */
class MyCity : ExampleSystemTestExtension() {
    override val name = "My City"
    override val description =
        "just testing city expansion, with cloud dissipation"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "MyCity/farms.json"
    override val scenario = "MyCity/scenario.json"
    override val map = "MyCity/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 19

    override suspend fun run() {
        result()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
    }
    private fun result(): String = """
        [INFO] Initialization Info: map.json successfully parsed and validated.
        [INFO] Initialization Info: farms.json successfully parsed and validated.
        [INFO] Initialization Info: scenario.json successfully parsed and validated.
        [INFO] Simulation Info: Simulation started at tick 19 within the year.
        [INFO] Simulation Info: Tick 0 started at tick 19 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 0 starts its actions.
        [DEBUG] Farm: Farm 0 has the following active sowing plans it intends to pursue in this tick: 0.
        [IMPORTANT] Farm Action: Machine 0 performs SOWING on tile 5 for 4 days.
        [IMPORTANT] Farm Sowing: Machine 0 has sowed WHEAT according to sowing plan 0.
        [IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
        [IMPORTANT] Farm: Farm 0 finished its actions.
        [IMPORTANT] Incident: Incident 0 of type CITY_EXPANSION happened and affected tiles 4.
        [INFO] Cloud Dissipation: Cloud 3 got stuck on tile 4.
        [IMPORTANT] Incident: Incident 1 of type CITY_EXPANSION happened and affected tiles 2.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: HARVESTING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 688500 g of APPLE.
        [IMPORTANT] Simulation Info: Simulation ended at tick 1.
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
        [IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 2188500 g.
        """.trimIndent()
}
