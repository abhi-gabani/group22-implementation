package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.simulation.Environment

class DroughtIncident(
    p: BasicIncidentProperties
) : Incident(p.id, p.tick, p.duration) {
    companion object {
        const val NAME = "DROUGHT"
    }

    override fun tick(e: Environment) {
        TODO("Not yet implemented")
    }
}
