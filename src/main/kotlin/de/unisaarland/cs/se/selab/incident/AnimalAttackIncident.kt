package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.simulation.Environment

class AnimalAttackIncident(
    p: BasicIncidentProperties
) : Incident(p.id, p.tick, p.duration) {
    companion object {
        const val NAME = "ANIMAL_ATTACK"
    }

    override fun tick(e: Environment) {
        TODO("Not yet implemented")
    }
}