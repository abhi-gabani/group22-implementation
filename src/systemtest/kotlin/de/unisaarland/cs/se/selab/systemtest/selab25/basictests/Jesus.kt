package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * system test for scenario3
 */
class Jesus : ExampleSystemTestExtension() {
    override val name = "Jesus"
    override val description = "sowing radius"
    // In map.json first tile has farm id =3, farm with id = 3 doesn't exist

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "SowingPlan/farms.json"
    override val scenario = "SowingPlan/scenario.json"
    override val map = "SowingPlan/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 6

    override suspend fun run() {
        skipUntilLogType(LogLevel.DEBUG, LogType.FARM )
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION )
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 7 performs SOWING on tile 10 for 2 days.")
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_SOWING )
        assertCurrentLine("[IMPORTANT] Farm Sowing: Machine 7 has sowed OAT according to sowing plan 1.")
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_ACTION )
        assertCurrentLine("[IMPORTANT] Farm Action: Machine 7 performs SOWING on tile 11 for 2 days.")
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_SOWING )
        assertCurrentLine("[IMPORTANT] Farm Sowing: Machine 7 has sowed OAT according to sowing plan 1.")
        skipUntilLogType(LogLevel.IMPORTANT, LogType.FARM_MACHINE )
        assertCurrentLine("[IMPORTANT] Farm Machine: Machine 7 is finished and returns to the shed at 30.")
    }
}
