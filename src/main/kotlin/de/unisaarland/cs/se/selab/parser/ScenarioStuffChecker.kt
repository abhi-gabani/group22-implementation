package de.unisaarland.cs.se.selab.parser

import de.unisaarland.cs.se.selab.incident.CloudFormationIncident
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BFS

/**
 * Auxiliary validator for scenario JSON files.
 */
object ScenarioStuffChecker {
    /**
     * Validate that cloud formations that fire on the same tick do not overlap.
     */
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

    /**
     * Validate initial positions of the clouds, ensuring that they do not end up on the same tile.
     */
    fun validateInitialClouds(environment: Environment) {
        val initialCloudTiles = environment.clouds.map { it.location }
        val uniqueTiles = initialCloudTiles.toSet()
        require(initialCloudTiles.size == uniqueTiles.size)
    }
}
