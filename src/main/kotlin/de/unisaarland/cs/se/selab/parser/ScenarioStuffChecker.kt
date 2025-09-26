package de.unisaarland.cs.se.selab.parser

import de.unisaarland.cs.se.selab.incident.CloudFormationIncident
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BFS

/**a*/
object ScenarioStuffChecker {
    /**a*/
    fun validateCloudFormations(environment: Environment) {
        // Group cloud formation incidents by tick that they happen.
        val cloudFormationIncidentsByTick = environment.incidents
            .filter { it is CloudFormationIncident }
            .groupBy { it.tick }
        // For each tick, check if there are multiple cloud formation incidents on the same tile.
        for ((tick, incidents) in cloudFormationIncidentsByTick) {
            val tiles = incidents.sortedBy { it.id }.map {
                val incident = it as CloudFormationIncident
                BFS.tilesInRadius(requireNotNull(incident.p.location), requireNotNull(incident.p.radius))
            }
            val allTiles = tiles.flatten()
            val uniqueTiles = allTiles.toSet()
            require(allTiles.size == uniqueTiles.size)
        }
    }

    /**a*/
    fun validateInitialClouds(environment: Environment) {
        val initialCloudTiles = environment.clouds.map { it.location }
        val uniqueTiles = initialCloudTiles.toSet()
        require(initialCloudTiles.size == uniqueTiles.size)
    }
}
