package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import java.io.File

const val PATH1 = "src/systemtest/kotlin/de/unisaarland/cs/se/selab/systemtest/selab25/basictests/outputScenario1.txt"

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
        val lines = File(PATH1).readLines().toMutableList()

        for (line in lines) {
            assertNextLine(line)
        }
    }
}
