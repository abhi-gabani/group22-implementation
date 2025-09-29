package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

// system test
/** */
class IrrigationSystemTest : ExampleSystemTestExtension() {
    override val name = "Irrigation action"
    override val description =
        "how exactly is irrigation action being performed"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Scenario3_irrigation_test/farm.json"
    override val scenario = "Scenario3_irrigation_test/scenario.json"
    override val map = "Scenario3_irrigation_test/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 4
    override val startYearTick = 19

    override suspend fun run() {
        skipUntilString(
            "[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 98."
        )
        assertNextLine("[IMPORTANT] Farm Action: Machine 4 performs SOWING on tile 6 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Sowing: Machine 4 has sowed WHEAT according to sowing plan 98.")
        assertNextLine("[IMPORTANT] Farm Action: Machine 4 performs SOWING on tile 10 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Sowing: Machine 4 has sowed WHEAT according to sowing plan 98.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 30.")
        assertNextLine("[IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 18 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 83 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 30.")

        skipUntilString("[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick:")
        assertNextLine("[IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 6 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 10 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 83 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 30.")
    }
}
