package de.unisaarland.cs.se.selab.simulation

import de.unisaarland.cs.se.selab.MagicGobbler
import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.Month
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.PlantationPlant
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile

const val REDUCTION_WITH_PLANT = 100
const val REDUCTION_WITHOUT_PLANT = 70
const val SUNLIGHT_REDUCTION = 50

const val NOV = 21

/** Class Simulator is responsible for implementing the Simulation before, making sure we perform
 *  all the action one after the other */
class Simulator(private var environment: Environment, private val startTick: Tick) {
    /**
     * reset sunlight for all the tiles depending on the month
     * by calling resetSunlight in tiles
     */
    fun resetSunLightAllTiles() {
        val allTiles = environment.getAllTiles()
        val currentTick = environment.tick
        val month = Month.fromTick(currentTick)
        for (tile in allTiles) {
            tile.resetSunlight(month)
        }
    }

    /**
     * reduce the soil moisture by 70 if no plant and 100 otherwise
     */
    fun reduceSoilMoisture() {
        /** variables to store the number of Field and plantation Tiles with Moisture below Threshold. */
        var fieldBelowThreshold = 0
        var plantationBelowThreshold = 0

        val allTiles = environment.getAllTiles()
        for (tile in allTiles) {
            val plant = tile.plant
            if (plant == null) {
                tile.reduceMoisture(REDUCTION_WITHOUT_PLANT)
                continue
            }
            tile.reduceMoisture(REDUCTION_WITH_PLANT)
            // Logic to count the number of Field and Plantation Tiles where the moisture is below Threshold
            if (requireNotNull(tile.plant).moistureRequired > requireNotNull(tile.moisture)) {
                if (tile is PlantationTile) plantationBelowThreshold += 1 else fieldBelowThreshold += 1
            }
        }
        // Logging the number of Tiles below required Moisture
        Logger.getInstance().logSoilMoistureBelowThreshold(fieldBelowThreshold, plantationBelowThreshold)
    }

    /**
     * tick all the clouds
     * reduce the sunlight of the tiles with staying clouds
     */
    private fun moveClouds() {
        // to avoid concurrent modification exception
        var maxId = Cloud.maxId
        var cloudsClone = environment.clouds.toList().sortedBy { it.id }
        do {
            for (cloud in cloudsClone) {
                if (!environment.clouds.contains(cloud)) continue
                cloud.tick(environment)
            }
            cloudsClone = environment.clouds.filter { it.id > maxId }
            maxId = Cloud.maxId
        } while (cloudsClone.isNotEmpty())

        finalReduceSunlight()
    }

    /**
     * decrease the sunlight on the tiles that the clouds are staying by 50
     */
    private fun finalReduceSunlight() {
        // storing the Tile in ascending Order for the logging together with its CloudId
        val tileList: ArrayList<Pair<Tile, Int>> = ArrayList()
        for (cloud in environment.clouds) {
            tileList.add(Pair(cloud.location, cloud.id))
        }
        tileList.sortedBy { it.first.id }

        // looping over every tile and logging the change in Sunlight.
        for ((tile, id) in tileList) {
            if (tile !is BasicTile) {
                // for the tiles that clouds are staying reduce the sunlight by 50
                tile.reduceSunlight(SUNLIGHT_REDUCTION)
                // logging the sunlight on the tile where are the clouds are after their movement.
                Logger.getInstance().logCloudPosition(id, tile.id, requireNotNull(tile.sunlight))
            }
        }
    }

    /**
     * tick all farms
     */
    private fun tickFarms() {
        val farms = environment.farms
        for (farm in farms) {
            farm.tick(environment)
        }
    }

    /**
     * tick on incidents with the order of their ids
     */
    private fun applyIncidents() {
        val simulationTick = environment.tick.simulationTick
        // get all the incidents with tick <= currentSimulationTick
        val availableIncidents = environment.incidents.filter { it.tick <= simulationTick }
        // sort the incidents by id
        val sortedAvailableIncidents = availableIncidents.sortedBy { it.id }
        // tick on each incident
        for (inc in sortedAvailableIncidents) {
            inc.tick(environment)
        }
    }

    /**
     * call updateHarvestEstimate on each tile and update the estimated harvest
     * (if the estimated harvest is not null already)
     */
    private fun updateHarvestEstimates() {
        val plantableTiles = environment.getAllPlantableTiles()
        val sortedPlantableTiles = plantableTiles.sortedBy { it.id }
        for (plantableTile in sortedPlantableTiles) {
            val plant = plantableTile.plant
            // if the plant exists and the harvest estimate is not null
            if (plant != null && plant.harvestPerTile != 0.toLong()) {
                plant.updateHarvestEstimate(plantableTile, environment.tick)
            }
        }
    }

    /** Method is responsible for running one Tick in the Simulation */
    fun tick() {
        resetSunLightAllTiles()
        reduceSoilMoisture()
        moveClouds()
        finalReduceSunlight()
        tickFarms()
        applyIncidents()
        updateHarvestEstimates()
        environment.nextTick()
    }

    /**
     * simulate for maxNumber of ticks and also if yearTick == 21 reset all the plantation plants
     * (page 30, line 29)
     * @param maxTicks: number of ticks to be simulated
     * @return
     */
    fun run(maxTicks: Int) {
        val log = Logger.getInstance()
        log.logSimulationStart(startTick.currentYearTick)
        environment.tick = startTick

        if (startTick.currentYearTick >= NOV){
            resetingPlantations()
        }

        for (k in 0 until maxTicks) {
            log.logTickStart(environment.tick)
            if (environment.tick.currentYearTick == Month.NOVEMBER.firstTick) {
                resetingPlantations()
            }
            tick()
            MagicGobbler.gobble(k)
        }
        log.logSimulationEnd(maxTicks)
        log.logSimulationStatisticsStart()

        val farms = environment.farms.sortedBy { it.id }
        for (farm in farms) {
            var result = 0
            for (key in farm.recordedHarvest.keys) {
                result += farm.recordedHarvest.getOrDefault(key, 0)
            }
            log.logSimulationStatisticsFarmHarvestTotal(farm.id, result)
        }

        val allPlants = mutableListOf(
            PlantType.POTATO,
            PlantType.WHEAT,
            PlantType.OAT,
            PlantType.PUMPKIN,
            PlantType.APPLE,
            PlantType.GRAPE,
            PlantType.ALMOND,
            PlantType.CHERRY
        )

        for (plant in allPlants) {
            var result = 0
            for (farm in farms) {
                result += farm.recordedHarvest.getOrDefault(plant, 0)
            }
            log.logSimulationStatisticsFarmHarvestByPlant(plant.toString(), result)
        }

        var total = 0
        for (tile in environment.getAllPlantableTiles()) {
            total += (tile.plant?.harvestPerTile ?: 0).toInt()
        }
        log.logSimulationStatisticsTotalRemainingHarvestEstimate(total)
    }

    /**
     * reset dates and everything for plantations and prepare for the new year
     */
    fun resetingPlantations(){
        val tiles = environment.getAllTiles()
        // get all the plantation tiles and type cast to PlantationTile
        val plantationTiles = tiles.filter(fun(x: Tile): Boolean {
            return x is PlantationTile
        }).map(fun(x: Tile): PlantationTile {
            return x as PlantationTile
        })
        for (tile in plantationTiles) {
            // call reset on each plant in the plantation Tile
            val plant = tile.plant as? PlantationPlant
            plant?.nextYearReset()
        }
    }
}
