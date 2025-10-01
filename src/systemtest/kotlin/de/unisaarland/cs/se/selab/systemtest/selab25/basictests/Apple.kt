package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * checks Machine functionality
 */
class Apple : ExampleSystemTestExtension() {
    override val name = "Apple test"
    override val description =
        "Tests plant Apple"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Apple/farms.json"
    override val scenario = "Apple/scenario.json"
    override val map = "Apple/map.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 14
    override val startYearTick = 11

    override suspend fun run() {
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 2 performs MOWING on tile 17 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 2 is finished and returns to the shed at 19.")

        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 2 performs HARVESTING on tile 17 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Harvest: Machine 2 has collected 135599 g of APPLE harvest.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 2 is finished and returns to the shed at 19.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 2 unloads 135599 g of APPLE harvest in the shed.")

        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 2 performs IRRIGATING on tile 17 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 2 is finished and returns to the shed at 19.")

        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 2 performs CUTTING on tile 17 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 2 is finished and returns to the shed at 19.")

        skipUntilLogType(LogLevel.IMPORTANT, LogType.SIMULATION_STATISTICS)
        assertCurrentLine("[IMPORTANT] Simulation Statistics: Farm 2 collected 135599 g of harvest.")

        skipLines(4)
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of APPLE harvested: 135599 g.")
        skipLines(3)
        assertNextLine(
            "[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 1115370 g."
        )
    }
}
