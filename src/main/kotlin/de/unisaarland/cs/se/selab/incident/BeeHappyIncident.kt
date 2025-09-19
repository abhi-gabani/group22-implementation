package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.simulation.Environment

class BeeHappyIncident(
    p: BasicIncidentProperties,
    val effect: Float
) : Incident(p.id, p.tick, p.duration) {
    companion object {
        const val NAME = "BEE_HAPPY"
    }

    override fun tick(e: Environment) {
        TODO("Not yet implemented")
    }
}