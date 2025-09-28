package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * documentation
 */
class TwoMachineHarvesting : ExampleSystemTestExtension() {
    override val name = "2 machine do harvesting action"
    override val description =
        "two machines with low cooldown do Harvesting action"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "HarvestEstimateScenarios/smallFarm2MachineLowCooldown.json"
    override val scenario = "HarvestEstimateScenarios/scenario.json"
    override val map = "HarvestEstimateScenarios/smallMap.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 19

    override suspend fun run() {
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 1 performs HARVESTING on tile 44 for 1 days.")
        assertNextLine("[IMPORTANT] Farm Harvest: Machine 1 has collected 800000 g of ALMOND harvest.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 1 is finished and returns to the shed at 12.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 1 unloads 800000 g of ALMOND harvest in the shed.")
        assertNextLine("[IMPORTANT] Farm Action: Machine 2 performs HARVESTING on tile 54 for 2 days.")
        assertNextLine("[IMPORTANT] Farm Harvest: Machine 2 has collected 1700000 g of APPLE harvest.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 2 is finished and returns to the shed at 12.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 2 unloads 1700000 g of APPLE harvest in the shed.")
    }
}
