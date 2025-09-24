package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * system test for scenario3
 */
class Scenario3 : ExampleSystemTestExtension() {
    override val name = "Scenario 3 IMPORTANT test"
    override val description = "Tests ordering of IMPORTANT log levels for scenario 3 of the script"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Scenario3/farm3.json"
    override val scenario = "Scenario3/scenario3.json"
    override val map = "Scenario3/map3.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 8

    override suspend fun run() {
        val expectedLine =
            "[IMPORTANT] Cloud Union: Clouds 3 and 5 united to cloud 10 with 6000 L water and duration -1 on tile 18."
        assert(skipUntilLogType(LogLevel.IMPORTANT, LogType.CLOUD_UNION) == expectedLine)

        val expectedLine2 =
            "[IMPORTANT] Cloud Rain: Cloud 10 on tile 18 rained down 100 L water."
        assert(skipUntilLogType(LogLevel.IMPORTANT, LogType.CLOUD_RAIN) == expectedLine2)

        val expectedLine3 =
            "[IMPORTANT] Cloud Rain: Cloud 10 on tile 17 rained down 100 L water."
        assert(skipUntilLogType(LogLevel.IMPORTANT, LogType.CLOUD_RAIN) == expectedLine3)

        val expectedLine4 =
            "[IMPORTANT] Cloud Rain: Cloud 10 on tile 150 rained down 100 L water."
        assert(skipUntilLogType(LogLevel.IMPORTANT, LogType.CLOUD_RAIN) == expectedLine4)

        val expectedLine5 =
            "[IMPORTANT] Farm: Farm 2 started its actions."
        assert(skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM) == expectedLine5)

        val expectedLine6 =
            "[IMPORTANT] Farm: Farm 2 finished its actions."
        assert(skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM) == expectedLine6)

        val expectedLine7 =
            "[IMPORTANT] Incident: Incident 2 of type ANIMAL_ATTACK happened and affected tiles 18, 17."
        assert(skipUntilLogType(LogLevel.IMPORTANT, LogType.INCIDENT) == expectedLine7)

        val expectedLine8 =
            "[IMPORTANT] Incident: Incident 3 of type BEE_HAPPY happened and affected tiles 150."
        assert(skipUntilLogType(LogLevel.IMPORTANT, LogType.INCIDENT) == expectedLine8)

        val expectedLine9 =
            "[IMPORTANT] Simulation Info: Simulation ended at tick 1."
        assert(skipUntilLogType(LogLevel.IMPORTANT, LogType.SIMULATION_INFO) == expectedLine9)

        val expectedLine10 =
            "[IMPORTANT] Simulation Info: Simulation statistics are calculated."
        assert(skipUntilLogType(LogLevel.IMPORTANT, LogType.SIMULATION_INFO) == expectedLine10)

        val expectedLine11 =
            "[IMPORTANT] Simulation Statistics: Farm 2 collected 0 g of harvest."
        assert(skipUntilLogType(LogLevel.IMPORTANT, LogType.SIMULATION_STATISTICS) == expectedLine11)

        listOf("POTATO", "WHEAT", "OAT", "PUMPKIN", "APPLE", "GRAPE", "ALMOND", "CHERRY").forEach { plant ->
            assertNextLine("[IMPORTANT] Simulation Statistics: Total amount of $plant harvested: 0 g.")
        }
        assertNextLine(
            "[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 4560000 g."
        )
    }
}
