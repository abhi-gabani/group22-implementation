package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.simulation.Environment

class CloudFormationIncident(
    p: BasicIncidentProperties,
    val amount: Int
) : Incident(p.id, p.tick, p.duration) {
    private val clouds = mutableListOf<Cloud>()

    companion object {
        const val NAME = "CLOUD_FORMATION"
    }
    
    override fun tick(e: Environment) {
        TODO("Not yet implemented")
    }
}
