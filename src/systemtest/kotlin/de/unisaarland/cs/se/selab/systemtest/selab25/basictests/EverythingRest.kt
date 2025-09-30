package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * system test for scenario3
 */
class EverythingRest : ExampleSystemTestExtension() {
    override val name = "EverythingRest"
    override val description =
        "testing every machine, every plant, every incident, rest part incl statistics"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Everything/farms.json"
    override val scenario = "Everything/scenario.json"
    override val map = "Everything/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 30
    override val startYearTick = 6

    override suspend fun run() {
        skipUntilString("[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 972000 g of CHERRY.")
        skipUntilString("[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 972000 g of CHERRY.")
        result()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
    }
    private fun result(): String = """
[INFO] Simulation Info: Tick 29 started at tick 11 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[DEBUG] Cloud Position: Cloud 14 is on tile 11, where the amount of sunlight is 118.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 12 performs MOWING on tile 120 for 2 days.
[IMPORTANT] Farm Action: Machine 12 performs MOWING on tile 150 for 2 days.
[IMPORTANT] Farm Machine: Machine 12 is finished and returns to the shed at 37.
[IMPORTANT] Farm: Farm 1 finished its actions.
[IMPORTANT] Farm: Farm 2 starts its actions.
[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm Action: Machine 4 performs HARVESTING on tile 10 for 2 days.
[IMPORTANT] Farm Harvest: Machine 4 has collected 423613 g of WHEAT harvest.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.
[IMPORTANT] Farm Machine: Machine 4 unloads 423613 g of WHEAT harvest in the shed.
[IMPORTANT] Farm: Farm 2 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 120 changed to 583200 g of ALMOND.
[INFO] Harvest Estimate: Harvest estimate on tile 150 changed to 874800 g of CHERRY.
[IMPORTANT] Simulation Info: Simulation ended at tick 30.
[IMPORTANT] Simulation Info: Simulation statistics are calculated.
[IMPORTANT] Simulation Statistics: Farm 1 collected 1812472 g of harvest.
[IMPORTANT] Simulation Statistics: Farm 2 collected 1738969 g of harvest.
[IMPORTANT] Simulation Statistics: Total amount of POTATO harvested: 900000 g.
[IMPORTANT] Simulation Statistics: Total amount of WHEAT harvested: 423613 g.
[IMPORTANT] Simulation Statistics: Total amount of OAT harvested: 200123 g.
[IMPORTANT] Simulation Statistics: Total amount of PUMPKIN harvested: 215233 g.
[IMPORTANT] Simulation Statistics: Total amount of APPLE harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of GRAPE harvested: 600000 g.
[IMPORTANT] Simulation Statistics: Total amount of ALMOND harvested: 425152 g.
[IMPORTANT] Simulation Statistics: Total amount of CHERRY harvested: 787320 g.
[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 2538000 g.
    """.trimIndent()
}
