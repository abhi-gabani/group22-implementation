package de.unisaarland.cs.se.selab.logger

/**
 * log functions set 2, after dividing og Logger class
 */
open class Logger2: Logger3() {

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
}