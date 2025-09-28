package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * documentation
 */
class ReallyReallySmall : ExampleSystemTestExtension() {
    override val name = "do we print harvest change"
    override val description =
        "do we print harvest change??"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "HarvestEstimateScenarios/reallyReallySmallFarm.json"
    override val scenario = "HarvestEstimateScenarios/scenario.json"
    override val map = "HarvestEstimateScenarios/reallyReallySmallMap.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 19

    override suspend fun run() {
        skipUntilLogType(LogLevel.INFO, LogType.SIMULATION_INFO)
        assertCurrentLine("[INFO] Simulation Info: Simulation started at tick 19 within the year.")
        assertNextLine("[INFO] Simulation Info: Tick 0 started at tick 19 within the year.")
        assertNextLine("[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.")
        assertNextLine("[IMPORTANT] Farm: Farm 34 starts its actions.")
        assertNextLine(
            "[DEBUG] Farm: Farm 34 has the following active sowing plans it intends to pursue in this tick: ."
        )
        assertNextLine("[IMPORTANT] Farm: Farm 34 finished its actions.")
        assertNextLine("[IMPORTANT] Simulation Info: Simulation ended at tick 1.")
        assertNextLine("[IMPORTANT] Simulation Info: Simulation statistics are calculated.")
    }
}
