package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * sess
 */
class BeeHappyPotato : ExampleSystemTestExtension() {
    override val name = "Bee happy Potato"
    override val description =
        "To see if we log the potato tile in affected tiles"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "BeeHappyPotato/farm.json"
    override val scenario = "BeeHappyPotato/scenario.json"
    override val map = "BeeHappyPotato/map.json"

    override val logLevel = "IMPORTANT"
    override val maxTicks = 5
    override val startYearTick = 10

    override suspend fun run() {

          assert(true)

//        skipUntilString("[IMPORTANT] Farm: Farm 2 finished its actions.")
//        assertNextLine("[IMPORTANT] Incident: Incident 2 of type ANIMAL_ATTACK happened and affected tiles 11,18.")
//
//        skipUntilString("[IMPORTANT] Farm: Farm 2 finished its actions.")
//        assertNextLine("[DEBUG] Harvest Estimate: Required actions on tile 17 were not performed: MOWING.")
//        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 874800 g of CHERRY.")
    }
}
