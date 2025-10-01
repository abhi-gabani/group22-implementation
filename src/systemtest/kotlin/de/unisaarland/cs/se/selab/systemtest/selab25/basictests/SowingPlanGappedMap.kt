package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

val EXPECTED_OUTPUT = """
[INFO] Simulation Info: Tick 0 started at tick 8 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: .
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Simulation Info: Tick 1 started at tick 9 within the year.
[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
[IMPORTANT] Farm: Farm 1 starts its actions.
[DEBUG] Farm: Farm 1 has the following active sowing plans it intends to pursue in this tick: 1.
[IMPORTANT] Farm Action: Machine 1 performs SOWING on tile 2 for 2 days.
[IMPORTANT] Farm Sowing: Machine 1 has sowed POTATO according to sowing plan 1.
[IMPORTANT] Farm Action: Machine 1 performs SOWING on tile 3 for 2 days.
[IMPORTANT] Farm Sowing: Machine 1 has sowed POTATO according to sowing plan 1.
[IMPORTANT] Farm Action: Machine 1 performs SOWING on tile 4 for 2 days.
[IMPORTANT] Farm Sowing: Machine 1 has sowed POTATO according to sowing plan 1.
[IMPORTANT] Farm Machine: Machine 1 is finished and returns to the shed at 1.
[IMPORTANT] Farm: Farm 1 finished its actions.
[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 900000 g of POTATO.
[INFO] Harvest Estimate: Harvest estimate on tile 3 changed to 900000 g of POTATO.
[INFO] Harvest Estimate: Harvest estimate on tile 4 changed to 900000 g of POTATO.
[IMPORTANT] Simulation Info: Simulation ended at tick 2.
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
[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 2700000 g.
""".trimIndent()

/**
 * checks Machine functionality
 */
class SowingPlanGappedMap : ExampleSystemTestExtension() {
    override val name = "Sowing plan on a map with a gap."
    override val description = "Will the plan cross the gap?"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Kamila/gap_f.json"
    override val scenario = "Kamila/s1.json"
    override val map = "Kamila/gap_m.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 2
    override val startYearTick = 8

    override suspend fun run() {
        skipUntilString("[INFO] Simulation Info: Simulation started at tick 8 within the year.")
        EXPECTED_OUTPUT.lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
    }
}
