package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * sess
 */
class AnimalAttackMowing : ExampleSystemTestExtension() {
    override val name = "Animal attack resetting mowing"
    override val description =
        "animal attack on plantation"

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "animalAttakMowing/farm.json"
    override val scenario = "animalAttakMowing/scenario.json"
    override val map = "animalAttakMowing/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 2
    override val startYearTick = 10

    override suspend fun run() {
        skipUntilString("[IMPORTANT] Farm: Farm 2 finished its actions.")
        assertNextLine("[IMPORTANT] Incident: Incident 2 of type ANIMAL_ATTACK happened and affected tiles 11,18.")

        skipUntilString("[IMPORTANT] Farm: Farm 2 finished its actions.")
        assertNextLine("[DEBUG] Harvest Estimate: Required actions on tile 17 were not performed: MOWING.")
        assertNextLine("[INFO] Harvest Estimate: Harvest estimate on tile 17 changed to 874800 g of CHERRY.")
    }
}
