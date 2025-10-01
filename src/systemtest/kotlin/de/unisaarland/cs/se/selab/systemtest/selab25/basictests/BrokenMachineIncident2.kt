package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/** BrokenMachineIncident */
class BrokenMachineIncident2 : ExampleSystemTestExtension() {
    override val name = "BrokenMachineIncident v fucking 2"
    override val description =
        ""

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "BrokenMachineIncident/farm.json"
    override val scenario = "BrokenMachineIncident/scenario.json"
    override val map = "BrokenMachineIncident/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 5
    override val startYearTick = 17

    override suspend fun run() {
        val sowingPlanStarted =
            "[DEBUG] Farm: Farm 0 has the following active sowing plans it intends to pursue in this tick: ."

        val farmFinishedActions =
            "[IMPORTANT] Farm: Farm 0 finished its actions."

        val farmStartedActions =
            "[IMPORTANT] Farm: Farm 0 starts its actions."

        skipUntilString(farmStartedActions)

        assertNextLine(
            sowingPlanStarted
        )
        assertNextLine(
            "[IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 1 for 4 days."
        )
        assertNextLine("[IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 2 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.")
        assertNextLine(farmFinishedActions)
        assertNextLine("[IMPORTANT] Incident: Incident 0 of type BROKEN_MACHINE happened and affected tiles 0.")

        skipUntilString("[INFO] Simulation Info: Tick 1 started at tick 18 within the year.")

        skipUntilString(farmStartedActions)
        assertNextLine(
            sowingPlanStarted
        )
        assertNextLine(farmFinishedActions)

        skipUntilString("[INFO] Simulation Info: Tick 2 started at tick 19 within the year.")

        skipUntilString(farmStartedActions)
        assertNextLine(
            sowingPlanStarted
        )
        assertNextLine(farmFinishedActions)
    }
}
