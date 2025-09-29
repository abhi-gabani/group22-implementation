package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * checks Machine functionality
 */
class MyCity : ExampleSystemTestExtension() {
    override val name = "My City"
    override val description =
        "just testing what is breaking city expansion"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "MyCity/farms.json"
    override val scenario = "MyCity/scenario.json"
    override val map = "MyCity/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 19

    override suspend fun run() {
//        skipUntilLogType(LogLevel.IMPORTANT, LogType.INCIDENT)
//        assertNextLine(
//            "[IMPORTANT] Cloud Union: Clouds 0 and 2 united to cloud 4 with 4400 L water and duration -1 on tile 2."
//        )
    }
}
