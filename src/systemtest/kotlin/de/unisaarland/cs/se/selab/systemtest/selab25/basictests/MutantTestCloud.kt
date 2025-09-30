package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/** */
class MutantTestCloud : ExampleSystemTestExtension() {
    override val name = "MutantTestCloud"
    override val description =
        ""

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "MutantTestCloud/farm.json"
    override val scenario = "MutantTestCloud/scenario.json"
    override val map = "MutantTestCloud/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 200
    override val startYearTick = 1

    private val expectedOutput = """
        [INFO] Soil Moisture: The soil moisture is below threshold in 0 FIELD and 4 PLANTATION tiles.
        [INFO] Cloud Movement: Cloud 0 with 4900 L water moved from tile 4 to tile 3.
        [DEBUG] Cloud Movement: On tile 4, the amount of sunlight is 137.
        [INFO] Cloud Movement: Cloud 0 with 4900 L water moved from tile 3 to tile 1.
        [DEBUG] Cloud Movement: On tile 3, the amount of sunlight is 137.
        [INFO] Cloud Movement: Cloud 0 with 4900 L water moved from tile 1 to tile 2.
        [DEBUG] Cloud Movement: On tile 1, the amount of sunlight is 137.
        [INFO] Cloud Movement: Cloud 0 with 4900 L water moved from tile 2 to tile 4.
        [DEBUG] Cloud Movement: On tile 2, the amount of sunlight is 137.
        [INFO] Cloud Movement: Cloud 0 with 4900 L water moved from tile 4 to tile 3.
        [DEBUG] Cloud Movement: On tile 4, the amount of sunlight is 134.
        [INFO] Cloud Movement: Cloud 0 with 4900 L water moved from tile 3 to tile 1.
        [DEBUG] Cloud Movement: On tile 3, the amount of sunlight is 134.
        [INFO] Cloud Movement: Cloud 0 with 4900 L water moved from tile 1 to tile 2.
        [DEBUG] Cloud Movement: On tile 1, the amount of sunlight is 134.
        [INFO] Cloud Movement: Cloud 0 with 4900 L water moved from tile 2 to tile 4.
        [DEBUG] Cloud Movement: On tile 2, the amount of sunlight is 134.
        [INFO] Cloud Movement: Cloud 0 with 4900 L water moved from tile 4 to tile 3.
        [DEBUG] Cloud Movement: On tile 4, the amount of sunlight is 131.
        [INFO] Cloud Movement: Cloud 0 with 4900 L water moved from tile 3 to tile 1.
        [DEBUG] Cloud Movement: On tile 3, the amount of sunlight is 131.
        [DEBUG] Cloud Position: Cloud 0 is on tile 1, where the amount of sunlight is 84.
    """.trimIndent()

    override suspend fun run() {
        skipUntilString("[INFO] Simulation Info: Tick 198 started at tick 7 within the year.")
        for (line in expectedOutput.lines()) {
            assertNextLine(line)
        }
    }
}
