package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * sess
 */
class BeeHappySystemTest4 : ExampleSystemTestExtension() {
    override val name = "BeeHappySystemTest4"
    override val description =
        "checks for correct affected tiles"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "BeeHappyIncident/farms.json"
    override val scenario = "BeeHappyIncident/scenario.json"
    override val map = "BeeHappyIncident/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 8

    override suspend fun run() {
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 14 changed to 1224000 g of CHERRY.")
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 15 changed to 1224000 g of CHERRY.")
    }
}
