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
        val finishedAction = "[IMPORTANT] Farm: Farm 2 finished its actions."
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION)
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 2 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.")
        assertNextLine(finishedAction)
        assertNextLine("[DEBUG] Harvest Estimate: Required actions on tile 2 were not performed: CUTTING.")
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 600000 g of CHERRY.")
        skipUntilLogType(LogLevel.INFO, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 540000 g of CHERRY.")
        assertNextLine("[INFO] Simulation Info: Tick 9 started at tick 10 within the year.")
        skipUntilLogType(LogLevel.DEBUG, LogType.HARVEST_ESTIMATE)
        assertCurrentLine("[DEBUG] Harvest Estimate: Required actions on tile 2 were not performed: MOWING.")
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 393660 g of CHERRY.")
        assertNextLine("[INFO] Simulation Info: Tick 11 started at tick 12 within the year.")
        assertNextLine("[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 1 PLANTATION tiles.")
        assertNextLine("[IMPORTANT] Farm: Farm 2 starts its actions.")
        assertNextLine(
            "[DEBUG] Farm: Farm 2 has the following active sowing plans it intends to pursue in this tick: 1,2."
        )
        assertNextLine("[IMPORTANT] Farm Action: Machine 5 performs IRRIGATING on tile 2 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 5 is finished and returns to the shed at 12.")
        assertNextLine(finishedAction)
        assertNextLine("[IMPORTANT] Incident: Incident 2 of type DROUGHT happened and affected tiles 1,2.")
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 2 changed to 0 g of CHERRY.")
        skipUntilLogType(LogLevel.IMPORTANT, LogType.INCIDENT)
        assertCurrentLine("[IMPORTANT] Incident: Incident 4 of type CLOUD_CREATION happened and affected tiles 1.")
        assertNextLine("[INFO] Simulation Info: Tick 18 started at tick 19 within the year.")
        assertNextLine("[INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 0 PLANTATION tiles.")
        assertNextLine("[IMPORTANT] Cloud Rain: Cloud 0 on tile 1 rained down 30 L water.")
        assertNextLine("[DEBUG] Cloud Position: Cloud 0 is on tile 1, where the amount of sunlight is 62.")
        assertNextLine("[IMPORTANT] Farm: Farm 2 starts its actions.")
        assertNextLine(
            "[DEBUG] Farm: Farm 2 has the following active sowing plans " +
                "it intends to pursue in this tick: 1,2."
        )
        assertNextLine("[IMPORTANT] Farm Action: Machine 4 performs SOWING on tile 1 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Sowing: Machine 4 has sowed WHEAT according to sowing plan 1.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 12.")
        assertNextLine(finishedAction)
        assertNextLine("[DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: IRRIGATING.")
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 1499800 g of WHEAT.")
        assertNextLine("[INFO] Simulation Info: Tick 19 started at tick 20 within the year.")
        assertNextLine("[INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 0 PLANTATION tiles.")
        skipUntilLogType(LogLevel.DEBUG, LogType.HARVEST_ESTIMATE)
        skipUntilLogType(LogLevel.DEBUG, LogType.HARVEST_ESTIMATE)
        skipUntilLogType(LogLevel.DEBUG, LogType.HARVEST_ESTIMATE)
        assertCurrentLine(
            "[DEBUG] Harvest Estimate: Required actions on tile 1 were not performed: WEEDING,IRRIGATING."
        )
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 1349280 g of WHEAT.")
        assertNextLine("[INFO] Simulation Info: Tick 22 started at tick 23 within the year.")
        assertNextLine(
            "[INFO] Soil Moisture: The soil moisture is below threshold in 1 FIELD and 0 PLANTATION tiles."
        )
        assertNextLine("[IMPORTANT] Cloud Rain: Cloud 0 on tile 1 rained down 30 L water.")
        assertNextLine("[DEBUG] Cloud Position: Cloud 0 is on tile 1, where the amount of sunlight is 34.")
        run2()
    }

    suspend fun run2() {
        skipUntilLogType(LogLevel.IMPORTANT, LogType.SIMULATION_STATISTICS)
        assertCurrentLine("[IMPORTANT] Simulation Statistics: Farm 2 collected 0 g of harvest.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of POTATO harvested: 0 g.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of WHEAT harvested: 0 g.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of OAT harvested: 0 g.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of PUMPKIN harvested: 0 g.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of APPLE harvested: 0 g.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of GRAPE harvested: 0 g.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of ALMOND harvested: 0 g.")
        assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of CHERRY harvested: 0 g.")
        assertNextLine(
            "[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 1212872 g."
        )
    }
}
