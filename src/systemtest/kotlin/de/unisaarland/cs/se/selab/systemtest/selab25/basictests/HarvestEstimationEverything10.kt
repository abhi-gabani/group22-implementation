package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * documentation
 */
class HarvestEstimationEverything10 : ExampleSystemTestExtension() {
    override val name = "harvest estimation check for the scenario everything"
    override val description =
        "comparing harvest estimation for everything for 10 ticks"

    override val logLevel = "DEBUG"
    override val maxTicks = 10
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
    [IMPORTANT] Simulation Statistics: Farm 1 collected 0 g of harvest.
    [IMPORTANT] Simulation Statistics: Farm 2 collected 0 g of harvest.
    [IMPORTANT] Simulation Statistics: Total amount of POTATO harvested: 0 g.
    [IMPORTANT] Simulation Statistics: Total amount of WHEAT harvested: 0 g.
    [IMPORTANT] Simulation Statistics: Total amount of OAT harvested: 0 g.
    [IMPORTANT] Simulation Statistics: Total amount of PUMPKIN harvested: 0 g.
    [IMPORTANT] Simulation Statistics: Total amount of APPLE harvested: 0 g.
    [IMPORTANT] Simulation Statistics: Total amount of GRAPE harvested: 0 g.
    [IMPORTANT] Simulation Statistics: Total amount of ALMOND harvested: 0 g.
    [IMPORTANT] Simulation Statistics: Total amount of CHERRY harvested: 0 g.
    [IMPORTANT] Simulation Statistics: Total harvest estimate still in fields and plantations: 3908863 g.
    """.trimIndent()
}
