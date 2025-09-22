package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.simulation.Environment

/**
 * drough incident
 */
class DroughtIncident(
    p: BasicIncidentProperties
) : Incident(p.id, p.tick, p.duration) {

    /**
     * static NAME
     */
    companion object {
        const val NAME = "DROUGHT"
    }

    /**
     * tick
     */
    override fun tick(e: Environment) {
        TODO("Not yet implemented")
    }
}
