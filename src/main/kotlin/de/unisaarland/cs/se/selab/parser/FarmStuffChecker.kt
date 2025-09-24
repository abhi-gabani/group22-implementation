package de.unisaarland.cs.se.selab.parser

import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.Coordinate

object FarmStuffChecker {
    fun checkStuff(environment: Environment): Boolean {
        // ensure every farm and machine has an unique id
        val farmIdsSeen = mutableSetOf<Int>()
        val machineIdsSeen = mutableSetOf<Int>()
        for (farm in environment.farms) {
            if (farmIdsSeen.contains(farm.id)) {
                return false
            }
            farmIdsSeen.add(farm.id)
            for (machine in farm.ownedMachines) {
                if (machineIdsSeen.contains(machine.id)) {
                    return false
                }
                machineIdsSeen.add(machine.id)
            }
        }
        return true
    }
}
