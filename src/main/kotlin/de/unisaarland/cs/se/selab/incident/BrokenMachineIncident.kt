package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.simulation.Environment

class BrokenMachineIncident(
    p: BasicIncidentProperties
) : Incident(p.id, p.tick, p.duration) {
    companion object {
        const val NAME = "BROKEN_MACHINE"
    }

    override fun tick(e: Environment) {
        TODO("Not yet implemented")
    }
}