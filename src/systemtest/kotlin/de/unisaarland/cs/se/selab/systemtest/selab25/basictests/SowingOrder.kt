package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

class SowingOrder : ExampleSystemTestExtension() {
    override val name = "Sowing Plan"
    override val description =
        "testing every machine, every plant, every incident, rest part incl statistics"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "sowingOrder/farms.json"
    override val scenario = "sowingOrder/scenario.json"
    override val map = "sowingOrder/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 19

    override suspend fun run() {
        skipUntilString(
            "[IMPORTANT] Farm Action: Machine 4 performs SOWING on tile 40 for 7 days."
        )
        result()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
    }
    private fun result(): String = """
[IMPORTANT] Farm Sowing: Machine 4 has sowed WHEAT according to sowing plan 3.
[IMPORTANT] Farm Action: Machine 4 performs SOWING on tile 44 for 7 days.
[IMPORTANT] Farm Sowing: Machine 4 has sowed WHEAT according to sowing plan 3.
[IMPORTANT] Farm Machine: Machine 4 is finished and returns to the shed at 12.
[IMPORTANT] Farm Action: Machine 2 performs SOWING on tile 48 for 10 days.
[IMPORTANT] Farm Sowing: Machine 2 has sowed WHEAT according to sowing plan 3.
[IMPORTANT] Farm Machine: Machine 2 is finished and returns to the shed at 12.
    """.trimIndent()
}
