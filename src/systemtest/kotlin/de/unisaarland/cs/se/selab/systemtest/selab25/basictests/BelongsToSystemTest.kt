package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/** lol whatever */
class BelongsToSystemTest : ExampleSystemTestExtension() {
    override val name = "Field Belongs to (Validation)"
    override val description = "Should not validate, cause field belongs to a farm, but the farm does not have them"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "BelongsTo/farms.json"
    override val scenario = "BelongsTo/scenario.json"
    override val map = "BelongsTo/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 1

    override suspend fun run() {
        assertNextLine("[INFO] Initialization Info: map.json successfully parsed and validated.")
        assertNextLine("[IMPORTANT] Initialization Info: farms.json is invalid.")
    }
}
