package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.tile.Tile

/**
 * A data class to hold the basic properties of an incident.
 */
data class BasicIncidentProperties(
    val id: Int,
    val duration: Int,
    val tick: Int,
    var location: Tile?,
    val radius: Int?
)
