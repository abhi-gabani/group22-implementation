package de.unisaarland.cs.se.selab.entity

import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.Tile
import kotlin.math.min


class Cloud(
    var location: Tile,
    var duration: Int,
    var amount: Int,
    id: Int?,
    var traversedTiles: Int
) {
    private var isDissipated = false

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

        rain(environment)
        val airFlow = location.airflow

        if (airFlow == null) return

        val nextTile = location.getNeighbour(airFlow)

        if (nextTile == null) return

        location.reduceSunlight(3)

        location = nextTile

        tryMerge(environment)


    }

    /** checks and executes raining and eventual dissipation */
    private fun rain(environment: Environment) {}

    /** executes merging: creates new cloud and dissipates involved ones */
    private fun tryMerge(environment: Environment) {

        // getting all the clouds from the environment and checking if there is already a cloud on a tile
        val cloud = environment.clouds.find { it.location == location && it.id != id }

        // InCase there is no cloud, we return since no merging will take place
        if (cloud == null) return

        // Preparing the properties of the new Cloud
        val newAmount = cloud.amount + amount
        val newDuration = min(cloud.duration, duration)
        val newTraversedTiles = min(cloud.traversedTiles, traversedTiles)

        val mergeCloud = Cloud(location, newDuration, newAmount, null, newTraversedTiles)

        // Setting isDissipated to true to make sure we don't move the cloud anymore
        isDissipated = true

        // removing the two old Clouds from the environment and adding the new one
        environment.removeCloud(this)
        environment.removeCloud(cloud)
        environment.addCloud(mergeCloud)


        Logger.getInstance().logCloudUnion(this.id, cloud.id, mergeCloud.id, newAmount, newDuration, location.id)

    }

    /** removes current cloud from the environment */
    fun dissipate(environment: Environment) {}

    /** handles tick logic for cloud */
    fun tick(environment: Environment) {
        if (duration == 0) {
            dissipate(environment)
            return
        }
        do {
            move(environment)
        } while (traversedTiles < 10 || !isDissipated)

        if (duration != -1) duration -= 1


    }
}