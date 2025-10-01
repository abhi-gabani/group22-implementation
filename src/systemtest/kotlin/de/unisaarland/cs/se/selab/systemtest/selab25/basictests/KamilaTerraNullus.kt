package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * checks Machine functionality
 */
class KamilaTerraNullus : ExampleSystemTestExtension() {
    override val name = "Machine that's outside of a shed (but on a non-farmstead tile, non-shed tile)."
    override val description =
        "Self-explanatory, isn't it?"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Kamila/tn_f1.json"
    override val scenario = "Kamila/s1.json"
    override val map = "Kamila/tn_m1.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 13

    override suspend fun run() {
        assertNextLine("[IMPORTANT] Initialization Info: tn_f1.json is invalid.")
    }
}
