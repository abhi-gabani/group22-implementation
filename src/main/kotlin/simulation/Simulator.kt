
import net.iczelia.incident.Incident
import net.iczelia.simulation.Environment
import net.iczelia.tile.Month
import net.iczelia.tile.PlantationPlant
import net.iczelia.tile.Tick
import net.iczelia.tile.Tile
import sun.jvm.hotspot.HelloWorld.e

class Simulator(private var environment: Environment, private val startTick: Tick) {


    /**
     * reset sunlight for all the tiles depending on the month
     * by calling resetSunlight in tiles
     */
    private fun resetSunLightAllTiles() {
        val allTiles = environment.getAllTiles()
        val currentTick = environment.tick
        val month = Month.fromTick(currentTick)
        for (tile in allTiles){
            tile.resetSunlight(month)
        }
    }

    /**
     * reduce the soil moisture by 70 if no plant and 100 otherwise
     */
    private fun reduceSoilMoisture() {
        val allTiles = environment.getAllTiles()
        for (tile in allTiles) {
            val plant = tile.plant
            if (plant != null)
                // reduce by moisture if plant exists
                tile.reduceMoisture(100)
            else
                // reduce by 70 if no plant exists
                tile.reduceMoisture(70)
        }
    }

    /**
     * tick all the clouds
     * reduce the sunlight of the tiles with staying clouds
     */
    private fun moveClouds() {
        // to avoid concurrent modification exception
        val cloudsClone = environment.clouds.toList()
        for (cloud in cloudsClone){
            cloud.tick(environment)
        }
        finalReduceSunlight()

    }

    /**
     * decrease the sunlight on the tiles that the clouds are staying by 50
     */
    private fun finalReduceSunlight() {
        for (cloud in environment.clouds) {
            val cloudTile = cloud.location
            // for the tiles that clouds are staying reduce the sunligh by 50
            cloudTile.reduceSunlight(50)
        }
    }

    /**
     * tick all farms
     */
    private fun tickFarms() {
        val farms = environment.farms
        for (farm in farms){
            farm.tick(environment)
        }
    }

    /**
     * tick on incidents with the order of their ids
     */
    private fun applyIncidents() {
        val simulationTick = environment.tick.simulationTick
        // get all the incidents with tick <= currentSimulationTick
        val availableIncidents = environment.incidents.filter { it.tick <= simulationTick}
        // sort the incidents by id
        val sortedAvailableIncidents = availableIncidents.sortedBy { it.id }
        // tick on each incident
        for (inc in sortedAvailableIncidents){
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
            if (plant != null && plant!!.harvestPerTile != 0.toLong())
                plant?.updateHarvestEstimate(plantableTile, environment.tick)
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

    }

    /**
     * simulate for maxNumber of ticks and also if yearTick == 21 reset all the plantation plants
     * (page 30, line 29)
     * @param maxTicks: number of ticks to be simulated
     * @return
     */
    fun run(maxTicks: Int) {
        environment.tick = startTick

        repeat(maxTicks) {
            val allTiles = environment.getAllTiles()
            val tick = environment.tick
            if (tick.currentYearTick == 21) {
                for (tile in allTiles){
                    val plant = tile.plant
                    // if plant is not a plantation then plantationPlant = null
                    val plantationPlant = plant as? PlantationPlant
                    plantationPlant?.reset()
                }
            }
            tick()
        }
    }


}