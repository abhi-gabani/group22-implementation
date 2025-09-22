package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.MagicGobbler
import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.simulation.Environment

/**a*/
class CloudFormationIncident(
    p: BasicIncidentProperties,
    val amount: Int
) : Incident(p.id, p.tick, p.duration) {
    private val clouds = mutableListOf<Cloud>()

    /**a*/
    companion object {
        const val NAME = "CLOUD_FORMATION"
    }

    /**
     * tick
     */
    override fun tick(e: Environment) {
        TODO("Not yet implemented")
        MagicGobbler.gobble(clouds)
    }
}
