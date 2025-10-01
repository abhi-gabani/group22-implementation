package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType

/**
 * Implements the "Bee Happy" incident.
 */
class BrokenMachineIncident(
    private val p: BasicIncidentProperties,
    private val machine: Machine,
    private val farm: Farm
) : Incident(p.id, p.tick, p.duration) {
    /**
     * Static properties of the class: the incident logging name.
     */
    companion object {
        const val NAME = "BROKEN_MACHINE"
    }

    /**
     * Execute the tick action on the specified tile.
     */
    override fun tick(e: Environment) {
        // current tick from the environment
        val tick = e.tick

        if (tick.simulationTick == p.tick) {
            // we remove the machine from the farm and log the incident
            farm.unregisterOwnedMachine(machine)
            val affectedTiles = mutableListOf(machine.location.id)
            Logger.getInstance().logIncidentTriggered(p.id, NAME, affectedTiles)

            // In case the machine cannot be repaired we remove the incident from environment
            if (duration == -1) e.removeIncident(this)
        } else if (tick.simulationTick == p.tick + p.duration && duration != -1) {
            // In case the tile turn into a village simply remove the incident
            if (machine.location is BasicTile && (machine.location as BasicTile).type == BasicTileType.VILLAGE) {
                e.removeIncident(this)
                return
            }

            // when the time period is up, machine added back to the environment and the incident is removed
            if (machine.location is BasicTile && (machine.location as BasicTile).type == BasicTileType.FARMSTEAD) {
                farm.registerOwnedMachine(machine)
            }
            e.removeIncident(this)
        }
    }
}
