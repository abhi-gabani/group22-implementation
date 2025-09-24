package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension
import java.io.File

const val PATH2 = "src/systemtest/kotlin/de/unisaarland/cs/se/selab/systemtest/selab25/basictests/outputScenario2.txt"

/**
 * system test
 */
class SysTest2 : ExampleSystemTestExtension() {
    override val name = "ExampleTest"
    override val description = "Tests statistics after 0 ticks."

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Scenario5/farms.json"
    override val scenario = "Scenario5/scenario.json"
    override val map = "Scenario5/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 20
    override val startYearTick = 20

    override suspend fun run() {
        val lines = File(PATH2).readLines().toMutableList()

        for (line in lines) {
            assertNextLine(line)
        }
    }
}
