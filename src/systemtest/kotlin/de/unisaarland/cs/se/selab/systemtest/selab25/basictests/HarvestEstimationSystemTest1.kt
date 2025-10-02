package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * documentation
 */
class HarvestEstimationSystemTest1 : ExampleSystemTestExtension() {
    override val name = "harvest estimation check"
    override val description =
        "comparing harvest estimation"

    override val logLevel = "DEBUG"
    override val maxTicks = 20
    override val startYearTick = 1

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "SmallFarmTest3/farms.json"
    override val scenario = "SmallFarmTest3/scenario.json"
    override val map = "SmallFarmTest3/map.json"

    override suspend fun run() {
        skipUntilString("[INFO] Harvest Estimate: Harvest estimate on tile 1 changed to 1499600 g of WHEAT.")
        result()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
    }
    private fun result(): String = """
    [IMPORTANT] Simulation Info: Simulation ended at tick 20.
    [IMPORTANT] Simulation Info: Simulation statistics are calculated.
    [IMPORTANT] Simulation Statistics: Farm 2 collected 0 g of harvest.
    [IMPORTANT] Simulation Statistics: Total amount of POTATO harvested: 0 g.
    [IMPORTANT] Simulation Statistics: Total amount of WHEAT harvested: 0 g.
    [IMPORTANT] Simulation Statistics: Total amount of OAT harvested: 0 g.
    [IMPORTANT] Simulation Statistics: Total amount of PUMPKIN harvested: 0 g.
    [IMPORTANT] Simulation Statistics: Total amount of APPLE harvested: 0 g.
    [IMPORTANT] Simulation Statistics: Total amount of GRAPE harvested: 0 g.
    [IMPORTANT] Simulation Statistics: Total amount of ALMOND harvested: 0 g.
    [IMPORTANT] Simulation Statistics: Total amount of CHERRY harvested: 0 g.
    [IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 1499600 g.
    """.trimIndent()
}
