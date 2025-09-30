package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/** TestHarvestEstimationMika */
class TestHarvestEstimationMika : ExampleSystemTestExtension() {
    override val name = "TestHarvestEstimationMika"
    override val description =
        ""

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "TestHarvestEstimationMika/farm.json"
    override val scenario = "TestHarvestEstimationMika/scenario.json"
    override val map = "TestHarvestEstimationMika/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 100
    override val startYearTick = 1

    private val output = """
        [INFO] Simulation Info: Tick 0 started at tick 1 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [IMPORTANT] Incident: Incident 0 of type BEE_HAPPY happened and affected tiles .
        [IMPORTANT] Incident: Incident 1 of type BEE_HAPPY happened and affected tiles .
        [INFO] Simulation Info: Tick 1 started at tick 2 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [INFO] Simulation Info: Tick 2 started at tick 3 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [INFO] Simulation Info: Tick 3 started at tick 4 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 14 were not performed: CUTTING.
        [INFO] Harvest Estimate: Harvest estimate on tile 14 changed to 600000 g of CHERRY.
        [DEBUG] Harvest Estimate: Required actions on tile 15 were not performed: CUTTING.
        [INFO] Harvest Estimate: Harvest estimate on tile 15 changed to 600000 g of CHERRY.
        [INFO] Simulation Info: Tick 4 started at tick 5 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [INFO] Simulation Info: Tick 5 started at tick 6 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [INFO] Simulation Info: Tick 6 started at tick 7 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: MOWING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 1080000 g of GRAPE.
        [INFO] Simulation Info: Tick 7 started at tick 8 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [INFO] Simulation Info: Tick 8 started at tick 9 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [INFO] Harvest Estimate: Harvest estimate on tile 14 changed to 540000 g of CHERRY.
        [INFO] Harvest Estimate: Harvest estimate on tile 15 changed to 540000 g of CHERRY.
        [INFO] Simulation Info: Tick 9 started at tick 10 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [INFO] Harvest Estimate: Harvest estimate on tile 14 changed to 486000 g of CHERRY.
        [INFO] Harvest Estimate: Harvest estimate on tile 15 changed to 486000 g of CHERRY.
        [INFO] Simulation Info: Tick 10 started at tick 11 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 14 were not performed: MOWING.
        [INFO] Harvest Estimate: Harvest estimate on tile 14 changed to 393660 g of CHERRY.
        [DEBUG] Harvest Estimate: Required actions on tile 15 were not performed: MOWING.
        [INFO] Harvest Estimate: Harvest estimate on tile 15 changed to 393660 g of CHERRY.
        [INFO] Simulation Info: Tick 11 started at tick 12 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [INFO] Harvest Estimate: Harvest estimate on tile 14 changed to 354294 g of CHERRY.
        [INFO] Harvest Estimate: Harvest estimate on tile 15 changed to 354294 g of CHERRY.
        [INFO] Simulation Info: Tick 12 started at tick 13 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: MOWING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 972000 g of GRAPE.
        [INFO] Harvest Estimate: Harvest estimate on tile 14 changed to 318864 g of CHERRY.
        [INFO] Harvest Estimate: Harvest estimate on tile 15 changed to 318864 g of CHERRY.
        [INFO] Simulation Info: Tick 13 started at tick 14 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 14 were not performed: HARVESTING.
        [INFO] Harvest Estimate: Harvest estimate on tile 14 changed to 86093 g of CHERRY.
        [DEBUG] Harvest Estimate: Required actions on tile 15 were not performed: HARVESTING.
        [INFO] Harvest Estimate: Harvest estimate on tile 15 changed to 86093 g of CHERRY.
        [INFO] Simulation Info: Tick 14 started at tick 15 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 14 were not performed: HARVESTING.
        [INFO] Harvest Estimate: Harvest estimate on tile 14 changed to 0 g of CHERRY.
        [DEBUG] Harvest Estimate: Required actions on tile 15 were not performed: HARVESTING.
        [INFO] Harvest Estimate: Harvest estimate on tile 15 changed to 0 g of CHERRY.
        [INFO] Simulation Info: Tick 15 started at tick 16 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: CUTTING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 486000 g of GRAPE.
        [INFO] Simulation Info: Tick 16 started at tick 17 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: HARVESTING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 461700 g of GRAPE.
        [INFO] Simulation Info: Tick 17 started at tick 18 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: HARVESTING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 438615 g of GRAPE.
        [INFO] Simulation Info: Tick 18 started at tick 19 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: HARVESTING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 416684 g of GRAPE.
        [INFO] Simulation Info: Tick 19 started at tick 20 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: HARVESTING.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 0 g of GRAPE.
        [INFO] Simulation Info: Tick 20 started at tick 21 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 1200000 g of GRAPE.
        [INFO] Harvest Estimate: Harvest estimate on tile 14 changed to 1200000 g of CHERRY.
        [INFO] Harvest Estimate: Harvest estimate on tile 15 changed to 1200000 g of CHERRY.
        [INFO] Simulation Info: Tick 21 started at tick 22 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [INFO] Simulation Info: Tick 22 started at tick 23 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
        [INFO] Simulation Info: Tick 23 started at tick 24 within the year.
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.
        [IMPORTANT] Farm: Farm 5 starts its actions.
        [DEBUG] Farm: Farm 5 has the following active sowing plans it intends to pursue in this tick: .
        [IMPORTANT] Farm: Farm 5 finished its actions.
    """.trimIndent()

    override suspend fun run() {
        skipUntilString("[INFO] Simulation Info: Simulation started at tick 1 within the year.")
        for (line in output.lines()) {
            assertNextLine(line)
        }
    }
}
