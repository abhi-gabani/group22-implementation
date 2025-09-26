package de.unisaarland.cs.se.selab.entity

import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Tile
import kotlin.math.min

const val TRAVERSING_SUNLIGHT_REDUCTION = 3
const val MIN_RAIN_AMOUNT = 5000
const val MAX_TRAVERSING_TILES = 10

/** Cloud class handle all the logic for the clouds. The Parser create multiple instances of Clouds
 * and every cloud has its own tick method where it handles a Tick of simulation  */
class Cloud(
    var location: Tile,
    var duration: Int,
    var amount: Int,
    id: Int?,
    var traversedTiles: Int
) {
    private var isDissipated = false

    /**Every cloud is given a static max id field, While creating a new cloud we pass null as id and the maxid plus
     * one is assigned as ID  */
    companion object {
        var maxId = 0
    }

    // if null is passed as id, use maxId+1
    val id: Int = id ?: (maxId + 1)

    init {
        // increment maxId to current one
        if (this.id > maxId) maxId = this.id
    }

    /** handles cloud traversal, triggers rain, sunlight reduction, merging, dissipation */
    fun move(environment: Environment) {

        // first try to rain and eventually dissipate if possible
        rain(environment)

        // get next tile or return if cloud cannot move anymore
        val airFlow = location.airflow
        val nextTile = airFlow?.let { location.getNeighbour(it) }

        if (nextTile == null) return

        if (!isDissipated) {
            // move cloud to next tile and log
            Logger.getInstance().logCloudMoved(id, amount, location.id, nextTile.id)

            // reduce sunlight on field and plantation tiles only by 3 hours
            if (location !is BasicTile) {
                location.reduceSunlight(TRAVERSING_SUNLIGHT_REDUCTION)
                Logger.getInstance().logCloudSunlightChange(location.id, requireNotNull(location.sunlight))
            }
            location = nextTile

            // immediately dissipate if we are on a village tile
            if ((location as? BasicTile)?.type === BasicTileType.VILLAGE) {
                Logger.getInstance().logCloudStuckDissipated(id, location.id)
                dissipate(environment)
                return
            }

            tryMerge(environment)
        }
    }

    /** checks and executes raining and eventual dissipation */
    private fun rain(environment: Environment) {
        // only rain if cloud contains more than 5000L (spec) and we are not on a village tile
        if (amount < MIN_RAIN_AMOUNT || (location as? BasicTile)?.type == BasicTileType.VILLAGE) return

        val amountToRain =
            // if we are on a road, village, forest or farmstead, rain down the whole amount we hold
            if (location is BasicTile) {
                amount
            }
            // if we are on a field or plantation, only rain as much as the tile can take
            else {
                if (location.moisture == location.capacity) return // Tile at max Capacity no need to rain.
                min(requireNotNull(location.capacity) - requireNotNull(location.moisture), amount)
            }

        location.increaseMoisture(amountToRain)
        Logger.getInstance().logCloudRained(id, location.id, amountToRain)

        // reduce amount of water in rain and dissipate if empty
        amount -= amountToRain
        if (amount == 0) {
            Logger.getInstance().logCloudDurationDissipated(id, location.id)
            dissipate(environment)
        }
    }

    /** executes merging: creates new cloud and dissipates involved ones */
    fun tryMerge(environment: Environment) {
        // getting all the clouds from the environment and checking if there is already a cloud on a tile
        val cloud = environment.clouds.find { it.location == location && it.id != id }

        // InCase there is no cloud, we return since no merging will take place
        if (cloud == null) return

        // Preparing the properties of the new Cloud
        val newAmount = cloud.amount + amount
        val newDuration = when {
            cloud.duration == -1 && duration == -1 -> -1 // both unlimited → unlimited
            cloud.duration == -1 -> duration // one unlimited → pick the finite
            duration == -1 -> cloud.duration
            else -> minOf(cloud.duration, duration)
        }
        val newTraversedTiles = min(cloud.traversedTiles, traversedTiles)

        val mergeCloud = Cloud(location, newDuration, newAmount, null, newTraversedTiles)

        // removing the two old Clouds from the environment and adding the new one
        dissipate(environment)
        cloud.isDissipated = true
        environment.removeCloud(cloud)

        environment.addCloud(mergeCloud)

        Logger.getInstance().logCloudUnion(this.id, cloud.id, mergeCloud.id, newAmount, newDuration, location.id)
    }

    /** removes current cloud from the environment */
    fun dissipate(environment: Environment) {
        if (isDissipated) return
        isDissipated = true
        environment.removeCloud(this)
    }

    /** handles tick logic for cloud */
    fun tick(environment: Environment) {
        traversedTiles = 0

        // try to move up to 10 tiles or until we dissipate
        do {
            move(environment)
            traversedTiles += 1
        } while (traversedTiles < MAX_TRAVERSING_TILES && !isDissipated)

        // rain one more time after moving to catch the last tile in case we did not dissipate before
        if (!isDissipated) rain(environment)

        if (duration != -1) duration -= 1

        // check if we have to dissipate due to duration running out
        // see spec page 29 line 18
        if (duration == 0 && !isDissipated) {
            Logger.getInstance().logCloudDurationDissipated(id, location.id)
            dissipate(environment)
            environment.removeCloud(this)
            return
        }
    }

    override fun equals(other: Any?): Boolean {
        if (other is Cloud) {
            val c = other
            return c.id == this.id
        }
        return false
    }

    override fun hashCode(): Int {
        return id.hashCode()
    }
}
