package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * checks Machine functionality
 */
class MachineHarvesting : ExampleSystemTestExtension() {
    override val name = "MachineHarvesting Village"
    override val description =
        "Tests if machine traverses through a village tile, and after harvesting is able to return to other shed"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "MachineReturns/machine_farm2.json"
    override val scenario = "MachineReturns/scenario2.json"
    override val map = "MachineReturns/machine_map2.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 13

    override suspend fun run() {
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM)
        assertCurrentLine("[IMPORTANT] Farm: Farm 2 starts its actions.")

        assertNextLine("[IMPORTANT] Farm Action: Machine 2 performs HARVESTING on tile 1 for 4 days.")

        assertNextLine("[IMPORTANT] Farm Harvest: Machine 2 has collected 1200000 g of CHERRY harvest.")

        assertNextLine("[IMPORTANT] Farm Machine: Machine 2 is finished and returns to the shed at 2.")

        assertNextLine("[IMPORTANT] Farm Machine: Machine 2 unloads 1200000 g of CHERRY harvest in the shed.")

        assertNextLine("[IMPORTANT] Farm: Farm 2 finished its actions.")

        assertNextLine("[IMPORTANT] Simulation Info: Simulation ended at tick 1.")

        assertNextLine("[IMPORTANT] Simulation Info: Simulation statistics are calculated.")

        assertNextLine("[IMPORTANT] Simulation Statistics: Farm 2 collected 1200000 g of harvest.")

        listOf("POTATO", "WHEAT", "OAT", "PUMPKIN", "APPLE", "GRAPE", "ALMOND").forEach { plant ->
            assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of $plant harvested: 0 g.")
        }

        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of CHERRY harvested: 1200000 g.")

        assertNextLine(
            "[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 1080000 g."
        )
    }
}
