package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogLevel
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.LogType
import java.io.File

/**
 * system test
 */
class SysTest1 : ExampleSystemTestExtension() {
    override val name = "ExampleTest"
    override val description = "Tests statistics after 0 ticks."

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Scenario2/farms.json"
    override val scenario = "Scenario2/scenario.json"
    override val map = "Scenario2/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 17
    override val startYearTick = 20

    override suspend fun run() {
        val lines = File("src/systemtest/kotlin/de/unisaarland/cs/se/selab/systemtest/selab25/basictests/outputScenario1.txt").readLines().toMutableList()

        for (line in lines) {
            assertNextLine(line)
        }
    }
}
