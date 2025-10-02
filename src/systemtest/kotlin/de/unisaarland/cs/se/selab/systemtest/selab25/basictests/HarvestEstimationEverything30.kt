package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * documentation
 */
class HarvestEstimationEverything30 : ExampleSystemTestExtension() {
    override val name = "harvest estimation check for the scenario everything"
    override val description =
        "comparing harvest estimation for everything for 30 ticks"

    override val logLevel = "DEBUG"
    override val maxTicks = 30
    override val startYearTick = 1

    // Paths are relative from the `src/systemtest/resources` directory.
    override val farms = "Everything/farms.json"
    override val scenario = "Everything/scenario.json"
    override val map = "Everything/map.json"

    override suspend fun run() {
        skipUntilString("[IMPORTANT] Simulation Info: Simulation statistics are calculated.")
        result()
            .lineSequence()
            .forEach { line ->
                assertNextLine(line)
            }
    }
    private fun result(): String = """
[IMPORTANT] Simulation Statistics: Farm 1 collected 1812472 g of harvest.
[IMPORTANT] Simulation Statistics: Farm 2 collected 1205318 g of harvest.
[IMPORTANT] Simulation Statistics: Total amount of POTATO harvested: 810000 g.
[IMPORTANT] Simulation Statistics: Total amount of WHEAT harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of OAT harvested: 180110 g.
[IMPORTANT] Simulation Statistics: Total amount of PUMPKIN harvested: 215208 g.
[IMPORTANT] Simulation Statistics: Total amount of APPLE harvested: 0 g.
[IMPORTANT] Simulation Statistics: Total amount of GRAPE harvested: 600000 g.
[IMPORTANT] Simulation Statistics: Total amount of ALMOND harvested: 425152 g.
[IMPORTANT] Simulation Statistics: Total amount of CHERRY harvested: 787320 g.
[IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 3199950 g.
    """.trimIndent()
}
