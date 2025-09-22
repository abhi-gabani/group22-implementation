package de.unisaarland.cs.se.selab.logger

import de.unisaarland.cs.se.selab.MagicGobbler
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.Tick

/**
 * A singleton logger class for logging messages with different severity levels.
 */
class Logger {
    private var logLevel: LogLevel = LogLevel.DEBUG
    private var output = java.io.PrintWriter(System.out, true)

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
     * Sets the log level for the logger.
     */
    fun setLogLevel(level: LogLevel) {
        this.logLevel = level
    }

    /**
     * Sets the output destination for the logger.
     */
    fun setOutput(pw: java.io.PrintWriter) {
        this.output = pw
    }

    /**
     * Displays the collected statistics at the end of the simulation.
     */
    fun displayStatistics(e: Environment) {
        MagicGobbler.gobble(e)
        throw NotImplementedError("Method not implemented yet")
    }

    /**
     * Logs a message if its level is at or above the current log level.
     */
    private fun log(level: LogLevel, message: String) {
        val levels = listOf(LogLevel.DEBUG, LogLevel.INFO, LogLevel.IMPORTANT)
        if (levels.indexOf(level) >= levels.indexOf(this.logLevel)) {
            output.println("[${level.name}] $message")
        }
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

    /**
     * Logs the union of two clouds.
     */
    fun logCloudUnion(
        cloudIDFromTile: Int,
        cloudIDMovingToTile: Int,
        cloudIDNew: Int,
        amountOfWater: Int,
        duration: Int,
        tileId: Int
    ) {
        log(
            LogLevel.IMPORTANT,
            "Cloud Union: " +
                "Clouds $cloudIDFromTile and $cloudIDMovingToTile united to cloud " +
                "$cloudIDNew with $amountOfWater L water and duration $duration on tile $tileId."
        )
    }

    /**
     * Logs the dissipation of a cloud.
     */
    fun logCloudStuckDissipated(cloudId: Int, tileId: Int) {
        log(LogLevel.INFO, "Cloud Dissipation: Cloud $cloudId got stuck on tile $tileId.")
    }

    /**
     * Logs the dissipation of a cloud.
     */
    fun logCloudDurationDissipated(cloudId: Int, tileId: Int) {
        log(LogLevel.INFO, "Cloud Dissipation: Cloud $cloudId dissipates on tile $tileId.")
    }

    /**
     * Logs the position of a cloud.
     */
    fun logCloudPosition(cloudId: Int, tileId: Int, sunLight: Int) {
        log(
            LogLevel.DEBUG,
            "Cloud Position: " +
                "Cloud $cloudId is on tile $tileId, where the amount of sunlight is $sunLight."
        )
    }

    /**
     * Logs the start of farm actions.
     */
    fun logFarmActionStarted(farmId: Int) {
        log(LogLevel.IMPORTANT, "Farm: Farm $farmId started its actions.")
    }

    /**
     * Logs the sowing plans of a farm.
     */
    fun logFarmSowingPlans(farmId: Int, planId: List<Int>) {
        log(
            LogLevel.DEBUG,
            "Farm: Farm " +
                "$farmId has the following active sowing plans it intends to pursue in this " +
                "tick: ${planId.joinToString(", ")}."
        )
    }

    /**
     * Logs the actions of a farm machine.
     */
    fun logFarmMachineAction(machineId: Int, action: String, tileId: Int, duration: Int) {
        log(LogLevel.IMPORTANT, "Farm Action: Machine $machineId performs $action on tile $tileId for $duration days.")
    }

    /**
     * Logs the sowing action of a farm machine.
     */
    fun logFarmMachineSowed(machineId: Int, plantType: String, planId: Int) {
        log(
            LogLevel.IMPORTANT,
            "Farm Sowing: " +
                "Machine $machineId has sowed $plantType according to sowing plan $planId."
        )
    }

    /**
     * Logs the fertilizing action of a farm machine.
     */
    fun logFarmMachineHarvested(machineId: Int, amount: Int, plantType: String) {
        log(LogLevel.IMPORTANT, "Farm Harvest: Machine $machineId has collected $amount g of $plantType harvest.")
    }

    /**
     * Logs the fertilizing action of a farm machine.
     */
    fun logFarmMachineReturnToShed(machineId: Int, shedTileId: Int) {
        log(LogLevel.IMPORTANT, "Farm Machine: Machine $machineId is finished and returns to the shed at $shedTileId.")
    }

    /**
     * Logs the failure of a farm machine to return to the shed.
     */
    fun logFarmMachineFailedToReturnToShed(machineId: Int) {
        log(LogLevel.IMPORTANT, "Farm Machine: Machine $machineId is finished but failed to return.")
    }

    /**
     * Logs the unloading of harvest by a farm machine.
     */
    fun logFarmMachineUnloadedHarvest(machineId: Int, amount: Int, plantType: String) {
        log(LogLevel.IMPORTANT, "Farm Machine: Machine $machineId unloads $amount g of $plantType harvest in the shed.")
    }

    /**
     * Farm finished its actions.
     */
    fun logFarmActionEnded(farmId: Int) {
        log(LogLevel.IMPORTANT, "Farm: Farm $farmId finished its actions.")
    }

    /**
     * Logs an incident being triggered.
     */
    fun logIncidentTriggered(incidentId: Int, incidentName: String, affectedTiles: List<Int>) {
        log(
            LogLevel.IMPORTANT,
            "Incident: Incident $incidentId of " +
                "type $incidentName happened and affected tiles ${affectedTiles.joinToString(", ")}."
        )
    }

    /**
     * Logs required actions not performed on a tile.
     */
    fun logRequiredActionsNotPerformed(tileId: Int, missing: Set<String>) {
        log(
            LogLevel.DEBUG,
            "Harvest Estimate:" +
                " Required actions on tile $tileId were not performed: ${missing.joinToString(", ")}."
        )
    }

    /**
     * Logs a change in the harvest estimate of a tile.
     */
    fun logHarvestEstimateChanged(tileId: Int, plantType: String, newEstimate: Int) {
        log(
            LogLevel.INFO,
            "Harvest Estimate:" +
                " Harvest estimate on tile $tileId changed to $newEstimate g of $plantType."
        )
    }

    /**
     * Logs the calculation of simulation statistics.
     */
    fun logSimulationStatisticsStart() {
        log(LogLevel.IMPORTANT, "Simulation Info: Simulation statistics are calculated.")
    }

    /**
     * Logs the the calculation of simulation statistics.
     */
    fun logSimulationStatisticsFarmHarvestTotal(farmId: Int, total: Int) {
        log(LogLevel.IMPORTANT, "Simulation Statistics: Farm $farmId collected $total g of harvest.")
    }

    /**
     * Logs the the calculation of simulation statistics.
     */
    fun logSimulationStatisticsFarmHarvestByPlant(plantType: String, total: Int) {
        log(LogLevel.IMPORTANT, "Simulation Statistics: Total amount of $plantType harvested: $total g.")
    }

    /**
     * Logs the the calculation of simulation statistics.
     */
    fun logSimulationStatisticsTotalRemainingHarvestEstimate(total: Int) {
        log(
            LogLevel.IMPORTANT,
            "Simulation Statistics: Total harvest estimate still in fields and plantations: $total g."
        )
    }
}
