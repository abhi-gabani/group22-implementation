package de.unisaarland.cs.se.selab.incident

import de.unisaarland.cs.se.selab.simulation.Environment

/**
 * Abstract incident class, from which all incidents inherit.
 */
abstract class Incident(
    val id: Int,
    val tick: Int, // based on the simulation tick
    val duration: Int
) {
    /**
     * Execute the tick given the given environment state.
     */
    abstract fun tick(e: Environment)
}
