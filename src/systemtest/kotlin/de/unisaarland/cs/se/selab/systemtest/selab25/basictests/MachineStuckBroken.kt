package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

const val FARM_STARTS_ACTIONS = "[IMPORTANT] Farm: Farm 2 starts its actions."
const val FARM_FINISHED_ACTIONS = "[IMPORTANT] Farm: Farm 2 finished its actions."

/**
 * checks Machine functionality
 */
class MachineStuckBroken : ExampleSystemTestExtension() {
    override val name = "MachineStuck test + MachineBroken in subsequent tick."
    override val description =
        "Tests if machine traverses through a village tile, and after harvesting is able to return or not"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "MachineStuck/machine_farm.json"
    override val scenario = "MachineStuck/scenario_stuck.json"
    override val map = "MachineStuck/machine_map.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 3
    override val startYearTick = 13

    override suspend fun run() {
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM)
        assertCurrentLine(FARM_STARTS_ACTIONS)

        assertNextLine("[IMPORTANT] Farm Action: Machine 2 performs HARVESTING on tile 17 for 4 days.")

        assertNextLine("[IMPORTANT] Farm Harvest: Machine 2 has collected 1200000 g of CHERRY harvest.")

        assertNextLine("[IMPORTANT] Farm Machine: Machine 2 is finished but failed to return.")

        assertNextLine(FARM_FINISHED_ACTIONS)

        assertNextLine(FARM_STARTS_ACTIONS)

        assertNextLine(FARM_FINISHED_ACTIONS)

        assertNextLine("[IMPORTANT] Incident: Incident 9 of type BROKEN_MACHINE happened and affected tiles 17.")

        assertNextLine(FARM_STARTS_ACTIONS)

        assertNextLine(FARM_FINISHED_ACTIONS)

        assertNextLine("[IMPORTANT] Simulation Info: Simulation ended at tick 3.")

        assertNextLine("[IMPORTANT] Simulation Info: Simulation statistics are calculated.")

        assertNextLine("[IMPORTANT] Simulation Statistics: Farm 2 collected 1200000 g of harvest.")

        listOf("POTATO", "WHEAT", "OAT", "PUMPKIN", "APPLE", "GRAPE", "ALMOND").forEach { plant ->
            assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of $plant harvested: 0 g.")
        }

        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of CHERRY harvested: 1200000 g.")

        assertNextLine(
            "[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 0 g."
        )
    }
}
