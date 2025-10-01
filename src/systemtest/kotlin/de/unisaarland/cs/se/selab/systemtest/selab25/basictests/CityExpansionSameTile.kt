package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * checks Machine functionality
 */
class CityExpansionSameTile : ExampleSystemTestExtension() {
    override val name = "City expansion on neighbouring tiles."
    override val description =
        "Self-explanatory, isn't it?"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Kamila/ce_f.json"
    override val scenario = "Kamila/ce_s.json"
    override val map = "Kamila/ce_m.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 1
    override val startYearTick = 8

    override suspend fun run() {
        assertNextLine("[IMPORTANT] Farm: Farm 2 starts its actions.")
    }
}
