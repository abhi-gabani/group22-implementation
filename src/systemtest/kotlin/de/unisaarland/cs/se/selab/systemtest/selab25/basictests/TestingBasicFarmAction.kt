package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

// system test
/** */
class TestingBasicFarmAction : ExampleSystemTestExtension() {
    override val name = "Farm action assignment"
    override val description =
        "Testing if farm assign correct actions"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "MachineAssignment/farm.json"
    override val scenario = "MachineAssignment/scenario.json"
    override val map = "MachineAssignment/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 8

    override suspend fun run() {
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 14 changed to 1260720 g of CHERRY.")
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 15 changed to 1260720 g of CHERRY.")
    }
}
