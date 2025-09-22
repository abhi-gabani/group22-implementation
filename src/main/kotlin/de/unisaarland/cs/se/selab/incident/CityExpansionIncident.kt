package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.simulation.Environment

class CityExpansionIncident(
    p: BasicIncidentProperties
) : Incident(p.id, p.tick, p.duration) {
    companion object {
        const val NAME = "CITY_EXPANSION"
    }

    override fun tick(e: Environment) {
        TODO("Not yet implemented")
    }
}
