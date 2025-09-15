package net.iczelia.logger

import net.iczelia.simulation.Environment

/*
+ logSimulationStart(tick: Tick): void
+ logSimulationEnd(tick: Tick): void
+ logTickStart(tick: Tick): void
+ logSoilMoistureBelowThreshold( fieldTiles: Int, plantationTiles: Int): void
+ logCloudRained(cloudId: Int, tileId: Int, amount: Int): void
+ logCloudMoved(cloudId: Int, cloudWaterContent: Int, fromTileId: Int, toTileId: Int): void
+ logCloudSunlightChange(cloudId: Int, newSunlight: Int): void
+ logCloudUnion(cloudId1: Int, cloudId2: Int, newCloudId: Int, amountOfWater: Int, duration: Int, tileId: Int): void
+ logCloudStuckDissipated(cloudId: Int, tileId: Int): void
+ logCloudDurationDissipated(cloudId: Int, tileId: Int): void
+ logCloudPosition(cloudId: Int, tileId: Int, sunLight: Int): void
+ logFarmActionStarted(farmId: Int): void
+ logFarmSowingPlans(farmId: Int, planId: List<Int>): void
+ logFarmMachineAction(machineId: Int, action: ActionType, tileId: Int, duration: Int): void
+ logFarmMachineSowed(machineId: Int, plantType: PlantType, planId: Int): void
+ logFarmMachineHarvested(machineId: Int, amount: Int, plantType: PlantType): void
+ logFarmMachineReturnToShed(machineId: Int, shedTileId: Int): void
+ logFarmMachineFailedToReturnToShed(machineId: Int): void
+ logFarmMachineUnloadedHarvest(machineId: Int, amount: Int, plantType: PlantType): void
+ logFarmActionEnded(farmId: Int): void
+ logIncidentTriggered(incidentId: Int, incidentName: String, affectedTiles: List<Int>): void
+ logRequiredActionsNotPerformed(tileId: Int, missing: Set<ActionType>): void
+ logHarvestEstimateChanged(tileId: Int, plantType: PlantType, newEstimate: Int): void
- logSimulationStatisticsStart(): void
- logSimulationStatisticsFarmHarvestTotal(farmId: Int, total: Int): void
- logSimulationStatisticsFarmHarvestByPlant(farmId: Int, plantType: PlantType, total: Int): void
- logSimulationStatisticsTotalRemainingHarvestEstimate(total: Int): void
 */

class Logger {
    private var logLevel: LogLevel = LogLevel.DEBUG
    private var output = java.io.PrintWriter(System.out, true)
    companion object {
        private var instance: Logger? = null
        fun getInstance(): Logger {
            if (instance == null) {
                instance = Logger()
            }
            return instance!!
        }
    }
    fun setLogLevel(level: LogLevel) {
        this.logLevel = level
    }
    fun setOutput(pw: java.io.PrintWriter) {
        this.output = pw
    }
    fun displayStatistics(e: Environment) {
        throw NotImplementedError("Method not implemented yet")
    }

    private fun log(level: LogLevel, message: String) {
        val levels = listOf(LogLevel.DEBUG, LogLevel.INFO, LogLevel.IMPORTANT)
        if (levels.indexOf(level) >= levels.indexOf(this.logLevel)) {
            output.println("[${level.name}] $message")
        }
    }
    fun logFileParsedAndValidated(filePath: String) {
        log(LogLevel.INFO, "Initialization Info: $filePath successfully parsed and validated.")
    }
    fun logFileInvalid(filePath: String) {
        log(LogLevel.IMPORTANT, "Initialization Info: $filePath is invalid.")
    }
}