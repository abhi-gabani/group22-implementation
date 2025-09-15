package net.iczelia.logger

import net.iczelia.simulation.Environment
import net.iczelia.tile.Tick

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
    fun logSimulationStart(tick: Tick) {
        log(LogLevel.INFO, "Simulation Info: Simulation started at tick ${tick.currentYearTick} within the year.")
    }
    fun logSimulationEnd(tick: Tick) {
        log(LogLevel.IMPORTANT, "Simulation Info: Simulation ended at tick ${tick.currentTick}.")
    }
    fun logTickStart(tick: Tick) {
        log(LogLevel.INFO, "Simulation Info: Tick ${tick.currentTick} started at tick ${tick.currentYearTick} within the year.")
    }
    fun logSoilMoistureBelowThreshold(fieldTiles: Int, plantationTiles: Int) {
        log(LogLevel.INFO, "Soil Moisture: The soil moisture is below threshold in $fieldTiles FIELD and $plantationTiles PLANTATION tiles.")
    }
    fun logCloudRained(cloudId: Int, tileId: Int, amount: Int) {
        log(LogLevel.IMPORTANT, "Cloud Rain: Cloud $cloudId on tile $tileId rained down $amount L water.")
    }
    fun logCloudMoved(cloudId: Int, cloudWaterContent: Int, fromTileId: Int, toTileId: Int) {
        log(LogLevel.INFO, "Cloud Movement: Cloud $cloudId with $cloudWaterContent L water moved from tile $fromTileId to tile $toTileId.")
    }
    fun logCloudSunlightChange(cloudStartingTileId: Int, newSunlight: Int) {
        log(LogLevel.DEBUG, "Cloud Movement: On tile $cloudStartingTileId, the amount of sunlight is $newSunlight.")
    }
    fun logCloudUnion(cloudIDFromTile: Int, cloudIDMovingToTile: Int, cloudIDNew: Int, amountOfWater: Int, duration: Int, tileId: Int) {
        log(LogLevel.IMPORTANT, "Cloud Union: Clouds $cloudIDFromTile and $cloudIDMovingToTile united to cloud $cloudIDNew with $amountOfWater L water and duration $duration on tile $tileId.")
    }
    fun logCloudStuckDissipated(cloudId: Int, tileId: Int) {
        log(LogLevel.INFO, "Cloud Dissipation: Cloud $cloudId got stuck on tile $tileId.")
    }
    fun logCloudDurationDissipated(cloudId: Int, tileId: Int) {
        log(LogLevel.INFO, "Cloud Dissipation: Cloud $cloudId dissipates on tile $tileId.")
    }
    fun logCloudPosition(cloudId: Int, tileId: Int, sunLight: Int) {
        log(LogLevel.DEBUG, "Cloud Position: Cloud $cloudId is on tile $tileId, where the amount of sunlight is $sunLight.")
    }
    fun logFarmActionStarted(farmId: Int) {
        log(LogLevel.IMPORTANT, "Farm: Farm $farmId started its actions.")
    }
    fun logFarmSowingPlans(farmId: Int, planId: List<Int>) {
        log(LogLevel.DEBUG, "Farm: Farm $farmId has the following active sowing plans it intends to pursue in this tick: ${planId.joinToString(", ")}.")
    }
    fun logFarmMachineAction(machineId: Int, action: String, tileId: Int, duration: Int) {
        log(LogLevel.IMPORTANT, "Farm Action: Machine $machineId performs $action on tile $tileId for $duration days.")
    }
    fun logFarmMachineSowed(machineId: Int, plantType: String, planId: Int) {
        log(LogLevel.IMPORTANT, "Farm Sowing: Machine $machineId has sowed $plantType according to sowing plan $planId.")
    }
    fun logFarmMachineHarvested(machineId: Int, amount: Int, plantType: String) {
        log(LogLevel.IMPORTANT, "Farm Harvest: Machine $machineId has collected $amount g of $plantType harvest.")
    }
    fun logFarmMachineReturnToShed(machineId: Int, shedTileId: Int) {
        log(LogLevel.IMPORTANT, "Farm Machine: Machine $machineId is finished and returns to the shed at $shedTileId.")
    }
    fun logFarmMachineFailedToReturnToShed(machineId: Int) {
        log(LogLevel.IMPORTANT, "Farm Machine: Machine $machineId is finished but failed to return.")
    }
    fun logFarmMachineUnloadedHarvest(machineId: Int, amount: Int, plantType: String) {
        log(LogLevel.IMPORTANT, "Farm Machine: Machine $machineId unloads $amount g of $plantType harvest in the shed.")
    }
    fun logFarmActionEnded(farmId: Int) {
        log(LogLevel.IMPORTANT, "Farm: Farm $farmId finished its actions.")
    }
    fun logIncidentTriggered(incidentId: Int, incidentName: String, affectedTiles: List<Int>) {
        log(LogLevel.IMPORTANT, "Incident: Incident $incidentId of type $incidentName happened and affected tiles ${affectedTiles.joinToString(", ")}.")
    }
    fun logRequiredActionsNotPerformed(tileId: Int, missing: Set<String>) {
        log(LogLevel.DEBUG, "Harvest Estimate: Required actions on tile $tileId were not performed: ${missing.joinToString(", ")}.")
    }
    fun logHarvestEstimateChanged(tileId: Int, plantType: String, newEstimate: Int) {
        log(LogLevel.INFO, "Harvest Estimate: Harvest estimate on tile $tileId changed to $newEstimate g of $plantType.")
    }
    fun logSimulationStatisticsStart() {
        log(LogLevel.IMPORTANT, "Simulation Info: Simulation statistics are calculated.")
    }
    fun logSimulationStatisticsFarmHarvestTotal(farmId: Int, total: Int) {
        log(LogLevel.IMPORTANT, "Simulation Statistics: Farm $farmId collected $total g of harvest.")
    }
    fun logSimulationStatisticsFarmHarvestByPlant(plantType: String, total: Int) {
        log(LogLevel.IMPORTANT, "Simulation Statistics: Total amount of $plantType harvested: $total g.")
    }
    fun logSimulationStatisticsTotalRemainingHarvestEstimate(total: Int) {
        log(LogLevel.IMPORTANT, "Simulation Statistics: Total harvest estimate still in fields and plantations: $total g.")
    }
}
