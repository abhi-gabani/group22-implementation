package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.simulation.Environment

/**a*/
class AnimalAttackIncident(
    p: BasicIncidentProperties
) : Incident(p.id, p.tick, p.duration) {
    /**a*/
    companion object {
        const val NAME = "ANIMAL_ATTACK"
    }

    /**a*/
    override fun tick(e: Environment) {
        TODO("Not yet implemented")
    }
}
