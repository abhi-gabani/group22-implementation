package de.unisaarland.cs.se.selab.logger

/**
 *  log functions set 1, after dividing og Logger class
 */
open class Logger1 : Logger2() {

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
     * Logs the calculation of simulation statistics.
     */
    fun logSimulationStatisticsFarmHarvestByPlant(plantType: String, total: Int) {
        log(LogLevel.IMPORTANT, "Simulation Statistics: Total amount of $plantType harvested: $total g.")
    }

    /**
     * Logs the calculation of simulation statistics.
     */
    fun logSimulationStatisticsTotalRemainingHarvestEstimate(total: Int) {
        log(
            LogLevel.IMPORTANT,
            "Simulation Statistics: Total harvest estimate still in fields and plantations: $total g."
        )
    }
}
