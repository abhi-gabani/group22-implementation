package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * documentation
 */
class CloudAfterDroughtSystemTest1 : ExampleSystemTestExtension() {
    override val name = "raining on the tile after drought"
    override val description =
        "we have a field with a very low moisture capacity, where there is a cloud and we rain there every tick"

    override val logLevel = "DEBUG"
    override val maxTicks = 30
    override val startYearTick = 1

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "SmallFarmTest3/farms.json"
    override val scenario = "SmallFarmTest3/scenario.json"
    override val map = "SmallFarmTest3/map.json"

    override suspend fun run() {
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 2 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.")
        assertNextLine("[IMPORTANT] Farm: Farm 2 finished its actions.")
        assertNextLine("[DEBUG] Harvest Estimate: Required actions on tile 2 were not performed: CUTTING.")
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 600000 g of CHERRY.")
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 540000 g of CHERRY.")
        assertNextLine("[INFO] Simulation Info: Tick 9 started at tick 10 within the year.")
    }
}
