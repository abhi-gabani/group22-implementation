package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.simulation.Environment

/**
 * city expansion
 */
class CityExpansionIncident(
    p: BasicIncidentProperties
) : Incident(p.id, p.tick, p.duration) {

    /**
     * static NAME
     */
    companion object {
        const val NAME = "CITY_EXPANSION"
    }

    /**
     * simulate the incident for 1 tick
     */
    override fun tick(e: Environment) {
        TODO("Not yet implemented")
    }
}
