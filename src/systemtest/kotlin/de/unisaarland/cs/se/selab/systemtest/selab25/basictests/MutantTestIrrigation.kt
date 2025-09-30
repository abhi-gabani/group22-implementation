package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/** */
class MutantTestIrrigation : ExampleSystemTestExtension() {
    override val name = "MutantTestIrrigation"
    override val description =
        ""

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "MutantTestIrrigation/farm.json"
    override val scenario = "MutantTestIrrigation/scenario.json"
    override val map = "MutantTestIrrigation/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 2
    override val startYearTick = 20

    private val expectedOutput = """
        [DEBUG] Farm: Farm 0 has the following active sowing plans it intends to pursue in this tick: 0.
        [IMPORTANT] Farm Action: Machine 1 performs SOWING on tile 1 for 2 days.
        [IMPORTANT] Farm Sowing: Machine 1 has sowed WHEAT according to sowing plan 0.
        [IMPORTANT] Farm Action: Machine 1 performs SOWING on tile 2 for 2 days.
        [IMPORTANT] Farm Sowing: Machine 1 has sowed WHEAT according to sowing plan 0.
        [IMPORTANT] Farm Machine: Machine 1 is finished and returns to the shed at 0.
        [IMPORTANT] Farm Action: Machine 0 performs IRRIGATING on tile 3 for 2 days.
        [IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.
        [IMPORTANT] Farm: Farm 0 finished its actions.
    """.trimIndent()

    override suspend fun run() {
        skipUntilString("[IMPORTANT] Farm: Farm 0 starts its actions.")
        for (line in expectedOutput.lines()) {
            assertNextLine(line)
        }
    }
}
