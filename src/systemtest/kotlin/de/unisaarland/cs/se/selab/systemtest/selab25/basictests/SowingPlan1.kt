package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * system test for scenario3
 */
class SowingPlan1 : ExampleSystemTestExtension() {
    override val name = "Sowing Plan"
    override val description =
        "testing every machine, every plant, every incident, rest part incl statistics"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "SowingPlan/farms.json"
    override val scenario = "SowingPlan/scenario.json"
    override val map = "SowingPlan/map.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 30
    override val startYearTick = 6

    override suspend fun run() {
//        result()
//            .lineSequence()
//            .forEach { line ->
//                assertNextLine(line)
//            }
    }
//    private fun result(): String = """
//
//    """.trimIndent()
}
