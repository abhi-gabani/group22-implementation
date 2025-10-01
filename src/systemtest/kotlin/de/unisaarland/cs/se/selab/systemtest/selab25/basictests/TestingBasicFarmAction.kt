package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

// system test
/** */
class TestingBasicFarmAction : ExampleSystemTestExtension() {
    override val name = "Farm action assignment"
    override val description =
        "Testing if farm assign correct actions"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "MachineAssignment/farm.json"
    override val scenario = "MachineAssignment/scenario.json"
    override val map = "MachineAssignment/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 3
    override val startYearTick = 17

    override suspend fun run() {
        skipUntilString(
            "[DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: ."
        )

        assertNextLine("[IMPORTANT] Farm Action: Machine 10 performs HARVESTING on tile 14 for 2 days.")
        assertNextLine("[IMPORTANT] Farm Harvest: Machine 10 has collected 1700000 g of APPLE harvest.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 10 is finished but failed to return.")
        assertNextLine("[IMPORTANT] Farm: Farm 5 finished its actions.")

        skipUntilString(
            "[DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: 3."
        )
        assertNextLine("[IMPORTANT] Farm Action: Machine 11 performs SOWING on tile 1 for 3 days.")
        assertNextLine("[IMPORTANT] Farm Sowing: Machine 11 has sowed WHEAT according to sowing plan 3.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 11 is finished and returns to the shed at 9.")
        assertNextLine("[IMPORTANT] Farm: Farm 5 finished its actions.")
    }
}
