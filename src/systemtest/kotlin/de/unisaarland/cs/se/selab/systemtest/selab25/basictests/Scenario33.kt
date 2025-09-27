package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * system test for scenario3
 */
class Scenario33 : ExampleSystemTestExtension() {
    override val name = "Scenario 33 test"
    override val description = "at least the rain logic is fine, and also the cloud new id"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Scenario3/farms.json"
    override val scenario = "Scenario3/scenario.json"
    override val map = "Scenario3/map.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 8

    override suspend fun run() {
        val expectedLine =
            "[IMPORTANT] Cloud Union: Clouds 3 and 5 united to cloud 10 with 6000 L water and duration -1 on tile 18."
        skipUntilLogType(LogLevel.IMPORTANT, LogType.CLOUD_UNION)
        assertCurrentLine(expectedLine)
        skipUntilLogType(LogLevel.IMPORTANT, LogType.CLOUD_RAIN)
        val expectedLine2 =
            "[IMPORTANT] Cloud Rain: Cloud 10 on tile 18 rained down 100 L water."
        assertNextLine(expectedLine2)

        val expectedLine3 =
            "[IMPORTANT] Cloud Rain: Cloud 10 on tile 17 rained down 100 L water."
        assertNextLine(expectedLine3)
//
//        val expectedLine4 =
//            "[IMPORTANT] Cloud Rain: Cloud 10 on tile 150 rained down 100 L water."
//        assertNextLine(expectedLine4)
//
//        val expectedLine5 =
//            "[IMPORTANT] Farm: Farm 2 starts its actions."
//        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM)
//        assertCurrentLine(expectedLine5)
//
//        val expectedLine6 =
//            "[IMPORTANT] Farm: Farm 2 finished its actions."
//        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM)
//        assertCurrentLine(expectedLine6)
//
//        val expectedLine7 =
//            "[IMPORTANT] Incident: Incident 2 of type ANIMAL_ATTACK happened and affected tiles 18."
//        skipUntilLogType(LogLevel.IMPORTANT, LogType.INCIDENT)
//        assertCurrentLine(expectedLine7)
//
//        val expectedLine8 =
//            "[IMPORTANT] Incident: Incident 3 of type BEE_HAPPY happened and affected tiles 150."
//        skipUntilLogType(LogLevel.IMPORTANT, LogType.INCIDENT)
//        assertCurrentLine(expectedLine8)
//
//        val expectedLine9 =
//            "[IMPORTANT] Simulation Info: Simulation ended at tick 1."
//        skipUntilLogType(LogLevel.IMPORTANT, LogType.SIMULATION_INFO)
//        assertCurrentLine(expectedLine9)
//
//        val expectedLine10 =
//            "[IMPORTANT] Simulation Info: Simulation statistics are calculated."
//        skipUntilLogType(LogLevel.IMPORTANT, LogType.SIMULATION_INFO)
//        assertCurrentLine(expectedLine10)
//
//        val expectedLine11 =
//            "[IMPORTANT] Simulation Statistics: Farm 2 collected 0 g of harvest."
//        skipUntilLogType(LogLevel.IMPORTANT, LogType.SIMULATION_STATISTICS)
//        assertCurrentLine(expectedLine11)
//
//        listOf("POTATO", "WHEAT", "OAT", "PUMPKIN", "APPLE", "GRAPE", "ALMOND", "CHERRY").forEach { plant ->
//            assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of $plant harvested: 0 g.")
//        }
//        assertNextLine(
//            "[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 3504000 g."
//        )
    }
}
