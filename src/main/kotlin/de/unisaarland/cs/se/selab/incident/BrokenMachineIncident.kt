package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType

/**a*/
class BrokenMachineIncident(
    private val p: BasicIncidentProperties,
    private val machine: Machine,
    private val farm: Farm
) : Incident(p.id, p.tick, p.duration) {
    /**a*/
    companion object {
        const val NAME = "BROKEN_MACHINE"
    }

    /**a*/
    override fun tick(e: Environment) {

        // current tick from the environment
        val tick = e.tick

        if (tick.currentTick == p.tick){
            // we remove the machine from the farm and log the incident
            farm.unregisterOwnedMachine(machine)
            val affectedTiles =  mutableListOf(machine.location.id)
            Logger.getInstance().logIncidentTriggered(p.id,NAME,affectedTiles)

            // incase the machine cannot be repaired we remove the incident from environment
            if(duration == -1) e.removeIncident(this)

        }else if(tick.currentTick == p.tick + p.duration && duration != -1){

            // Incase the tile turn into a village simply remove the incident
            if((machine.location as BasicTile).type == BasicTileType.VILLAGE){
                e.removeIncident(this)
                return
            }

            // when the time period is up, machine added back to the environment and the incident is removed
            farm.registerOwnedMachine(machine)
            e.removeIncident(this)

        }else {return}

    }
}
