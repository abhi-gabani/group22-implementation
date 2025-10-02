package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * system test for scenario4
 */
class Scenario4 : ExampleSystemTestExtension() {
    override val name = "Scenario 4 test"
    override val description = ""

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Scenario4/farm4.json"
    override val scenario = "Scenario4/scenario4.json"
    override val map = "Scenario4/map4.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 19

    override suspend fun run() {
        skipUntilString("[IMPORTANT] Farm: Farm 5 starts its actions.")

        assertNextLine(
            "[DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: 98"
        )
        assertNextLine("[IMPORTANT] Farm Action: Machine 10 performs SOWING on tile 7 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Sowing: Machine 10 has sowed WHEAT according to sowing plan 98.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 10 is finished and returns to the shed at 9.")
        assertNextLine("[IMPORTANT] Farm: Farm 5 finished its actions.")
        assertNextLine("[IMPORTANT] Incident: Incident 3 of type CLOUD_CREATION happened and affected tiles 7.")

        assertNextLine(
            "[DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: HARVESTING."
        )
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 1028850 g of GRAPE.")
        skipUntilString("[IMPORTANT] Simulation Statistics: Total amount of CHERRY harvested: 0 g.")
        assertNextLine(
            "[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 2528850 g."
        )
    }
}
