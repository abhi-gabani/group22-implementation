package net.iczelia.entity

import net.iczelia.simulation.Environment
import net.iczelia.tile.Tile

class Cloud(
    var location: Tile,
    val duration: Int,
    val amount: Int,
    id: Int?,
    var traversedTiles: Int
) {
    companion object {
        private var maxId = 0
    }

    val id: Int

    init {
        // if null is passed as id, use maxId+1
        this.id = id ?: maxId + 1

        // increment maxId to current one
        if (this.id > maxId) maxId = this.id
    }

    /** handles cloud traversal, triggers rain, sunlight reduction, merging, dissipation */
    private fun move(environment: Environment) {
    }

    /** handles raining and eventual dissipation */
    private fun rain(environment: Environment) {}

    /** handles merge of */
    private fun tryMerge(environment: Environment) {}
}
