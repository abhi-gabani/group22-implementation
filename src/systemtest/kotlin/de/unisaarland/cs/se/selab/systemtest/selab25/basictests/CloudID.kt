package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType

/**
 * checks Machine functionality
 */
class CloudID : ExampleSystemTestExtension() {
    override val name = "Cloud ID"
    override val description =
        "Tests if clouds are getting right ids in cloud formation merge"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "CloudID/farm.json"
    override val scenario = "CloudID/scenario.json"
    override val map = "CloudID/map.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 1

    override suspend fun run() {
        skipUntilLogType(LogLevel.IMPORTANT, LogType.INCIDENT)
        assertNextLine(
            "[IMPORTANT] Cloud Union: Clouds 0 and 2 united to cloud 3 with 4400 L water and duration -1 on tile 2."
        )
    }
}
