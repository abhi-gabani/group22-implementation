package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * system test for scenario3
 */
class SowingPlan1 : ExampleSystemTestExtension() {
    override val name = "Sowing Plan25"
    override val description =
        "testing every machine, every plant, every incident, rest part incl statistics"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "SowingPlan/farms.json"
    override val scenario = "SowingPlan/scenario.json"
    override val map = "SowingPlan/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 30
    override val startYearTick = 6

    override suspend fun run() {
        skipUntilString(
            "[DEBUG] Farm: Farm 1 has the " +
                "following active sowing plans it intends to pursue in this tick: 29,30,40,50,60."
        )
        result()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
    }
    private fun result(): String = """
[IMPORTANT] Farm Action: Machine 13 performs SOWING on tile 6 for 2 days.
[IMPORTANT] Farm Sowing: Machine 13 has sowed POTATO according to sowing plan 40.
[IMPORTANT] Farm Action: Machine 13 performs SOWING on tile 8 for 2 days.
[IMPORTANT] Farm Sowing: Machine 13 has sowed POTATO according to sowing plan 40.
[IMPORTANT] Farm Action: Machine 13 performs SOWING on tile 64 for 2 days.
[IMPORTANT] Farm Sowing: Machine 13 has sowed POTATO according to sowing plan 40.
[IMPORTANT] Farm Action: Machine 13 performs SOWING on tile 65 for 2 days.
[IMPORTANT] Farm Sowing: Machine 13 has sowed POTATO according to sowing plan 40.
    """.trimIndent()
}
