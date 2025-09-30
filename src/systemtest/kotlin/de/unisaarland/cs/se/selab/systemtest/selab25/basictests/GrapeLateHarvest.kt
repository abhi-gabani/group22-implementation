package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * d
 */
class GrapeLateHarvest : ExampleSystemTestExtension() {
    override val name = "grape late harvest"
    override val description =
        "harvesting the grape late"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "BasicHarvestingAction/farms.json"
    override val scenario = "BasicHarvestingAction/scenario.json"
    override val map = "BasicHarvestingAction/map.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 19

    override suspend fun run() {
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_HARVEST)
        assertCurrentLine("[IMPORTANT] Farm Harvest: Machine 0 has collected 1083000 g of GRAPE harvest.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 0 unloads 1083000 g of GRAPE harvest in the shed.")
    }
}
