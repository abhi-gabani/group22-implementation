package net.iczelia.entity

import net.iczelia.simulation.Environment
import net.iczelia.tile.Tick
import net.iczelia.tile.Tile

class Cloud(
    var location: Tile,
    val duration: Int,
    var amount: Int,
    id: Int?,
    var traversedTiles: Int
) {
    companion object {
        private var maxId = 0
    }

    // if null is passed as id, use maxId+1
    val id: Int = id ?: maxId + 1

    init {
        // increment maxId to current one
        if (this.id > maxId) maxId = this.id
    }

    /** handles cloud traversal, triggers rain, sunlight reduction, merging, dissipation */
    private fun move(environment: Environment) {
    }

    /** checks and executes raining and eventual dissipation */
    private fun rain(environment: Environment) {}

    /** executes merging: creates new cloud and dissipates involved ones */
    private fun tryMerge(environment: Environment) {}

    /** removes current cloud from the environment */
    fun dissipate(environment: Environment) {}

    /** handles tick logic for cloud */
    fun tick(environment: Environment) {}
}