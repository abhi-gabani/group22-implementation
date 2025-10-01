package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * checks Machine functionality
 */
class YesPleaseInMyBackyard2 : ExampleSystemTestExtension() {
    override val name = "Machine that's outside of a shed (but on a non-farmstead tile)."
    override val description =
        "Self-explanatory, isn't it?"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Kamila/f1.json"
    override val scenario = "Kamila/s1.json"
    override val map = "Kamila/m2.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 13

    override suspend fun run() {
        assertNextLine("[IMPORTANT] Initialization Info: m2.json is invalid.")
    }
}
