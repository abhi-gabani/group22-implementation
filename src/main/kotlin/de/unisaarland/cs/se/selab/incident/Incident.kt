package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.simulation.Environment

/**a*/
abstract class Incident(
    val id: Int,
    val tick: Int, // based on the simulation tick
    val duration: Int
) {
    /**a*/
    abstract fun tick(e: Environment)
}
