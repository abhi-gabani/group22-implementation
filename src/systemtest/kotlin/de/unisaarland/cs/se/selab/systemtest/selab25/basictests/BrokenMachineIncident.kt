package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/** BrokenMachineIncident */
class BrokenMachineIncident : ExampleSystemTestExtension() {
    override val name = "BrokenMachineIncident"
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

        skipUntilString("[INFO] Simulation Info: Tick 3 started at tick 20 within the year.")

        skipUntilString(farmStartedActions)
        assertNextLine(
            sowingPlanStarted
        )
        assertNextLine(farmFinishedActions)

        skipUntilString("[INFO] Simulation Info: Tick 4 started at tick 21 within the year.")

        skipUntilString(farmStartedActions)
        assertNextLine(
            sowingPlanStarted
        )
        assertNextLine("[IMPORTANT] Farm Action: Machine 0 performs CUTTING on tile 1 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Action: Machine 0 performs CUTTING on tile 2 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.")
        assertNextLine(farmFinishedActions)
        assertNextLine("[DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: IRRIGATING.")
        assertNextLine("[DEBUG] Harvest Estimate: Required actions on tile 2 were not performed: IRRIGATING.")

        assertFinalHarvestEstimate()
    }

    suspend fun assertFinalHarvestEstimate() {
        skipUntilString("[IMPORTANT] Simulation Info: Simulation statistics are calculated.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Farm 0 collected 0 g of harvest.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of POTATO harvested: 0 g.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of WHEAT harvested: 0 g.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of OAT harvested: 0 g.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of PUMPKIN harvested: 0 g.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of APPLE harvested: 0 g.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of GRAPE harvested: 0 g.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of ALMOND harvested: 0 g.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of CHERRY harvested: 0 g.")
        assertNextLine(
            "[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 0 g."
        )
    }
}
