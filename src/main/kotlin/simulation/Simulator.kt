package net.iczelia.simulation

import net.iczelia.tile.Tick

class Simulator(private var environment: Environment, startTick: Tick) {


    private fun resetSunLightAllTiles() {}

    private fun reduceSoilMoisture() {}

    private fun moveClouds() {}

    private fun finalReduceSunlight() {}

    private fun tickFarms() {}

    private fun applyIncidents() {}

    private fun updateHarvestEstimates() {}

    /** Method is responsible for running one Tick in the Simulation */
    fun tick() {
        resetSunLightAllTiles()
        reduceSoilMoisture()
        moveClouds()
        finalReduceSunlight()
        tickFarms()
        applyIncidents()
        updateHarvestEstimates()

    }

    /** Runs the simulation for the  */
    fun run(maxTicks: Int) {
        repeat(maxTicks) { tick() }
    }


}