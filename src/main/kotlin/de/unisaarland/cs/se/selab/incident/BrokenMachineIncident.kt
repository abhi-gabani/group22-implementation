package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Farm

/**a*/
class BrokenMachineIncident(
    p: BasicIncidentProperties,
    val machine: Machine,
    val farm: Farm
) : Incident(p.id, p.tick, p.duration) {
    /**a*/
    companion object {
        const val NAME = "BROKEN_MACHINE"
    }

    /**a*/
    override fun tick(e: Environment) {
        TODO("Not yet implemented")
    }
}
