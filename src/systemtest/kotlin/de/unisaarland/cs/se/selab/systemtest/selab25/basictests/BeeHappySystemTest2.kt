package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * sss
 */
class BeeHappySystemTest2 : ExampleSystemTestExtension() {
    override val name = "Multiple Bee happy incidents Abhijeet Version"
    override val description =
        "how is the effect applied in bee happy incidents Abhijeet version"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "SystemTestIncident/farm.json"
    override val scenario = "SystemTestIncident/scenario.json"
    override val map = "SystemTestIncident/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 8

    override suspend fun run() {
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 14 changed to 1260000 g of CHERRY.")
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 15 changed to 1260000 g of CHERRY.")
    }
}
