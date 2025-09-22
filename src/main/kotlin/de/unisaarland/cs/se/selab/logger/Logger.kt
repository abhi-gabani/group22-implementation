package de.unisaarland.cs.se.selab.logger

import de.unisaarland.cs.se.selab.MagicGobbler
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.Tick

/**
 * A singleton logger class for logging messages with different severity levels.
 */
class Logger: Logger1(){

    /**
     * Get the singleton instance of the Logger.
     */
    companion object {
        private var instance: Logger? = null

        /**
         * Returns the singleton instance of the Logger.
         */
        fun getInstance(): Logger {
            if (instance == null) {
                instance = Logger()
            }
            return instance!!
        }
    }

    /**
     * Displays the collected statistics at the end of the simulation.
     */
    fun displayStatistics() {
        throw NotImplementedError("Method not implemented yet")
    }

    /**
     * Logging methods for various events in the simulation.
     */
    fun logFileParsedAndValidated(filePath: String) {
        log(LogLevel.INFO, "Initialization Info: $filePath successfully parsed and validated.")
    }

    /**
     * Logs an invalid file event.
     */
    fun logFileInvalid(filePath: String) {
        log(LogLevel.IMPORTANT, "Initialization Info: $filePath is invalid.")
    }

    /**
     * Logs the start of the simulation.
     */
    fun logSimulationStart(currentYearTick: Int) {
        log(LogLevel.INFO, "Simulation Info: Simulation started at tick $currentYearTick within the year.")
    }

    /**
     * Logs the end of the simulation.
     */
    fun logSimulationEnd(simulationTick: Int) {
        log(LogLevel.IMPORTANT, "Simulation Info: Simulation ended at tick $simulationTick.")
    }

    /**
     * Logs the start of a tick.
     */
    fun logTickStart(tick: Tick) {
        log(
            LogLevel.INFO,
            "Simulation Info:" +
                " Tick ${tick.simulationTick} started at tick ${tick.currentYearTick} within the year."
        )
    }

    /**
     * Logs the end of a tick.
     */
    fun logSoilMoistureBelowThreshold(fieldTiles: Int, plantationTiles: Int) {
        log(
            LogLevel.INFO,
            "Soil Moisture: " +
                "The soil moisture is below threshold in $fieldTiles FIELD and $plantationTiles PLANTATION tiles."
        )
    }

    /**
     * Logs the end of a tick.
     */
    fun logCloudRained(cloudId: Int, tileId: Int, amount: Int) {
        log(LogLevel.IMPORTANT, "Cloud Rain: Cloud $cloudId on tile $tileId rained down $amount L water.")
    }

    /**
     * Logs the movement of a cloud.
     */
    fun logCloudMoved(cloudId: Int, cloudWaterContent: Int, fromTileId: Int, toTileId: Int) {
        log(
            LogLevel.INFO,
            "Cloud Movement: " +
                "Cloud $cloudId with $cloudWaterContent L water moved from tile $fromTileId to tile $toTileId."
        )
    }

    /**
     * Logs the change in sunlight due to cloud movement.
     */
    fun logCloudSunlightChange(cloudStartingTileId: Int, newSunlight: Int) {
        log(LogLevel.DEBUG, "Cloud Movement: On tile $cloudStartingTileId, the amount of sunlight is $newSunlight.")
    }




}
