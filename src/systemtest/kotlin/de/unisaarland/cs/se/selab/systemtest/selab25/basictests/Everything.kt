package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * system test for scenario3
 */
class Everything : ExampleSystemTestExtension() {
    override val name = "Everything"
    override val description =
        "testing every machine, every plant, every incident"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Everything/farms.json"
    override val scenario = "Everything/scenario.json"
    override val map = "Everything/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 30
    override val startYearTick = 6

    override suspend fun run() {
//        result()
//            .lineSequence()
//            .forEach { line ->
//                assertNextLine(line)
//            }
//        result1()
//            .lineSequence()
//            .forEach { line ->
//                assertNextLine(line)
//            }
//        result2()
//            .lineSequence()
//            .forEach { line ->
//                assertNextLine(line)
//            }
//        result3()
//            .lineSequence()
//            .forEach { line ->
//                assertNextLine(line)
//            }
//        result4()
//            .lineSequence()
//            .forEach { line ->
//                assertNextLine(line)
//            }
//        result5()
//            .lineSequence()
//            .forEach { line ->
//                assertNextLine(line)
//            }
//        result6()
//            .lineSequence()
//            .forEach { line ->
//                assertNextLine(line)
//            }
//        result7()
//            .lineSequence()
//            .forEach { line ->
//                assertNextLine(line)
//            }
//        result8()
//            .lineSequence()
//            .forEach { line ->
//                assertNextLine(line)
//            }
//    }
//    private fun result(): String = """
//
//    """.trimIndent()
//
//    private fun result1(): String {
//        return """
//
//        """.trimIndent()
//    }
//
//    private fun result2(): String {
//        return """
//
//        """.trimIndent()
//    }
//
//    private fun result3(): String {
//        return """
//
//        """.trimIndent()
//    }
//
//    private fun result4(): String {
//        return """
//
//        """.trimIndent()
//    }
//
//    private fun result5(): String {
//        return """
//
//        """.trimIndent()
//    }
//
//    private fun result6(): String {
//        return """
//
//        """.trimIndent()
//    }
//
//    private fun result7(): String {
//        return """
//
//        """.trimIndent()
//    }
//
//    private fun result8(): String {
//        return """
//
//        """.trimIndent()
    }
}
