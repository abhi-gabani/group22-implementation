package net.iczelia.entity

import net.iczelia.actions.ActionType
import net.iczelia.simulation.Farm
import net.iczelia.tile.Plant
import net.iczelia.tile.PlantType
import net.iczelia.tile.Tile

class Machine(
    val id: Int,
    private val availableActions: Set<ActionType>,
    private val availablePlantTypes: Set<PlantType>,
    private val usageDuration: Int,
    private val location: Tile
) {
    var totalHarvest: Long? = null

    var plant: PlantType? = null

    private var latestShed: Tile = location

    /** performs specific action available to the machine to target location and resumes with continuous action */
    fun performAction(
        action: ActionType,
        plant: Plant?,
        tile: Tile,
        availableTiles: MutableList<Tile>,
        farm: Farm,
        remainingDays: Int
    ) {
    }

    /** tries to move machine back to shed and updates latest associated. unsuccessful if machine has harvest and has to travers over village tiles*/
    private fun moveToShed(farm: Farm) {}

    /** updates total harvest collect */
    private fun increaseTotalHarvest(harvest: Long) {}

    /** resets total harvest collected and plant processed */
    private fun unloadHarvest() {}
}