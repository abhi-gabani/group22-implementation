package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * Summary of the configuration:
 *  - sowing plan on tile 5 only
 *  - first city expansion on tile 4 next to village tile
 *  - second city expansion on tile 5 (field tile) next to affected tile of first city expansion incident (tile 4)
 *
 *  Consecutive city expansion incidents validate successfully
 *  BUT sowing plan is now invalid because its only tile has now changed is type to village
 *
 *  see spec 24:4:
 *
 *  It must be validated at the beginning of the simulation that the tiles affected by the sowing plan include at least
 *  one tile that is a FIELD tile throughout the entire simulation. This means the type of the tile is not changed by an
 *  incident at any tick, even after the simulation time exceeds the maximum number of ticks.
 */
class CityExpansionIncident : ExampleSystemTestExtension() {
    override val name = "CityExpansionIncident"
    override val description = "Tests if parser correctly accepts consecutive `CityExpansion` incidents."

    override val farms = "CityExpansionIncident/farms.json"
    override val scenario = "CityExpansionIncident/scenario.json"
    override val map = "CityExpansionIncident/map.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 0
    override val startYearTick = 1

    override suspend fun run() {
        assertNextLine("[INFO] Initialization Info: map.json successfully parsed and validated.")
        assertNextLine("[INFO] Initialization Info: farms.json successfully parsed and validated.")
        assertNextLine("[IMPORTANT] Initialization Info: scenario.json is invalid.")
    }
}
