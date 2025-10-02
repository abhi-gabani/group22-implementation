package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * sess
 */
class BasicHarvestingAction : ExampleSystemTestExtension() {
    override val name = "BasicHarvesting"
    override val description =
        "To see if our Harvesting works fine"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "BasicHarvestingAction/farms.json"
    override val scenario = "BasicHarvestingAction/scenario.json"
    override val map = "BasicHarvestingAction/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 17

    override suspend fun run() {
        skipUntilString(
            "[DEBUG] Farm: Farm 0 has the following active sowing plans it intends to pursue in this tick: ."
        )
        assertNextLine("[IMPORTANT] Farm Action: Machine 0 performs HARVESTING on tile 1 for 4 days.")
        assertNextLine("[IMPORTANT] Farm Harvest: Machine 0 has collected 1200000 g of GRAPE harvest.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 0 is finished and returns to the shed at 0.")
        assertNextLine("[IMPORTANT] Farm Machine: Machine 0 unloads 1200000 g of GRAPE harvest in the shed.")
    }
}
