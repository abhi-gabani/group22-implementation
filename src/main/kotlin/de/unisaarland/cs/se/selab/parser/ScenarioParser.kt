package de.unisaarland.cs.se.selab.parser

import com.github.erosb.jsonsKema.FormatValidationPolicy
import com.github.erosb.jsonsKema.IJsonValue
import com.github.erosb.jsonsKema.JsonParser
import com.github.erosb.jsonsKema.SchemaLoader
import com.github.erosb.jsonsKema.Validator
import com.github.erosb.jsonsKema.ValidatorConfig
import de.unisaarland.cs.se.selab.MagicGobbler
import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.incident.AnimalAttackIncident
import de.unisaarland.cs.se.selab.incident.BasicIncidentProperties
import de.unisaarland.cs.se.selab.incident.BeeHappyIncident
import de.unisaarland.cs.se.selab.incident.BrokenMachineIncident
import de.unisaarland.cs.se.selab.incident.CityExpansionIncident
import de.unisaarland.cs.se.selab.incident.CloudFormationIncident
import de.unisaarland.cs.se.selab.incident.DroughtIncident
import de.unisaarland.cs.se.selab.incident.Incident
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.tile.BFS
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantationTile
import java.nio.file.Files
import java.nio.file.Paths

/**
 * Parses the scenario JSON file. Validates it against the schema and performs additional checks.
 */
class ScenarioParser(
    private val path: String
) {
    /**
     * Parse the clouds into a list of Cloud objects.
     * Ensure that no two clouds reside on the same tile and share the same ID.
     */
    fun parseClouds(json: IJsonValue, e: Environment): List<Cloud> {
        val jsonArray = json.requireArray()
        val clouds = mutableListOf<Cloud>()
        for (jsonValue in jsonArray.elements) {
            val cloud = parseCloud(jsonValue, e)
            clouds.add(cloud)
        }
        // no two clouds on the same tile:
        val locations = clouds.map { it.location.id }.toSet()
        require(locations.size == clouds.size)
        // no two clouds with same id:
        val ids = clouds.map { it.id }.toSet()
        require(ids.size == clouds.size)
        return clouds
    }

    /**a*/
    fun parseIncidents(json: IJsonValue, e: Environment): List<Incident> {
        val jsonArray = json.requireArray()
        val incidents = mutableListOf<Incident>()
        for (jsonValue in jsonArray.elements) {
            val incident = parseIncident(jsonValue, e)
            incidents.add(incident)
        }
        // ensure that no incident has duplicate id
        val ids = incidents.map { it.id }.toSet()
        require(ids.size == incidents.size)
        return incidents
    }

    /**
     * Parse a cloud.
     * No validation except forbidding cloud spawning on VILLAGE tiles is
     * performed here.
     */
    fun parseCloud(json: IJsonValue, e: Environment): Cloud {
        // id location duration amount
        val jsonObject = json.requireObject()
        val id = requireNotNull(jsonObject.get("id")).requireInt()
        val location = requireNotNull(jsonObject.get("location")).requireInt()
        val duration = requireNotNull(jsonObject.get("duration")).requireInt()
        val amount = requireNotNull(jsonObject.get("amount")).requireInt()
        // tile is not a village:
        val tile = requireNotNull(e.getTileById(location))
        require(!(tile is BasicTile && tile.type == BasicTileType.VILLAGE))
        return Cloud(tile, duration, amount, id, 0)
    }

    private fun checkPreconditions(e: Environment, props: BasicIncidentProperties, type: String) {
        // if bee happy, ensur ethere is at least one meadow in radius
        if (type == BeeHappyIncident.NAME) {
            val tilesInRange = BFS.incidentTilesInRadius(e, requireNotNull(props.location), props.radius ?: 0)
            if (tilesInRange.none { it is BasicTile && it.type == BasicTileType.MEADOW }) {
                error("BeeHappyIncident requires at least one meadow in radius")
            }
        }
        // animal attack must forest
        if (type == AnimalAttackIncident.NAME) {
            val tilesInRange = BFS.incidentTilesInRadius(e, requireNotNull(props.location), props.radius ?: 0)
            if (tilesInRange.none { it is BasicTile && it.type == BasicTileType.FOREST }) {
                error("AnimalAttackIncident requires at least one forest in radius")
            }
        }
        checkPreconditions2(e, props, type)
    }

    private fun checkPreconditions2(e: Environment, props: BasicIncidentProperties, type: String) {
        // cloud formation: at least one tile must be non-village
        if (type == CloudFormationIncident.NAME) {
            val tilesInRange = BFS.incidentTilesInRadius(e, requireNotNull(props.location), props.radius ?: 0)
            if (tilesInRange.all { it is BasicTile && it.type == BasicTileType.VILLAGE }) {
                error("CloudFormationIncident requires at least one non-village tile in radius")
            }
        }
        // drought: at least one must be field or plantation
        if (type == DroughtIncident.NAME) {
            val tilesInRange = BFS.incidentTilesInRadius(e, requireNotNull(props.location), props.radius ?: 0)
            if (tilesInRange.none { it is FieldTile || it is PlantationTile }) {
                error("DroughtIncident requires at least one plant tile in radius")
            }
        }
        MagicGobbler.gobble(e)
    }

    /**
     * Parse an incident from the JSON file. Ensure that the machine broken incident refers
     * to a machine that exists in some farm. Further checks other, miscellaneous preconditions
     * that should have been verified by the schema instead.
     */
    fun parseIncident(json: IJsonValue, e: Environment): Incident {
        val jsonObject = json.requireObject()
        val id = requireNotNull(jsonObject.get("id")).requireInt()
        val type = requireNotNull(jsonObject.get("type")).requireString()
        val tick = requireNotNull(jsonObject.get("tick")).requireInt()
        val duration = jsonObject.get("duration")?.requireInt() ?: 0
        val location = jsonObject.get("location")?.requireInt()?.let { e.getTileById(it) }
        val radius = jsonObject.get("radius")?.requireInt()
        val effect = jsonObject.get("effect")?.requireInt()
        val amount = jsonObject.get("amount")?.requireInt()
        val machineId = jsonObject.get("machineId")?.requireInt()
        // find machine with this id in a farm in e.farms
        var machineRef: Machine? = null
        var farmRef: Farm? = null
        if (machineId != null) {
            for (f in e.farms) {
                val m = f.ownedMachines.find { it.id == machineId }
                if (m != null) {
                    machineRef = m
                    farmRef = f
                    break
                }
            }
        }
        val props = BasicIncidentProperties(id, duration, tick, location, radius)
        checkPreconditions(e, props, type.value)
        return when (type.value) {
            AnimalAttackIncident.NAME -> {
                AnimalAttackIncident(props)
            }
            BeeHappyIncident.NAME -> {
                require(requireNotNull(effect) > 0)
                BeeHappyIncident(props, requireNotNull(effect).toFloat())
            }
            BrokenMachineIncident.NAME -> {
                require(duration == -1 || duration > 0)
                BrokenMachineIncident(
                    props,
                    requireNotNull(machineRef),
                    requireNotNull(farmRef)
                )
            }
            CityExpansionIncident.NAME -> {
                CityExpansionIncident(props)
            }
            DroughtIncident.NAME -> {
                DroughtIncident(props)
            }
            CloudFormationIncident.NAME -> {
                require(duration == -1 || duration > 0)
                require(requireNotNull(radius) >= 0)
                require(requireNotNull(amount) > 0)
                CloudFormationIncident(props, requireNotNull(amount))
            }
            else -> {
                throw IllegalArgumentException("Unknown incident type: ${type.value}")
            }
        }
    }

    private fun validateCityExpansions(e: Environment) {
        // filter e.incidents for city expansions, sort by tick.
        // then: ensure that around the new tile there is a village tile or a neighbour is on the list.
        // add the new village tile to a list of new village tiles.
        // repeat.

        // need to also check for cloudcreation after tile transmogrified, etc other conditions
        val cityExpansions = e.incidents
            .filterIsInstance<CityExpansionIncident>()
            .sortedWith(compareBy({ it.tick }, { it.id }))
        val newVillageTiles = mutableSetOf<Int>()
        for (ce in cityExpansions) {
            val tile = requireNotNull(ce.p.location)
            require(tile is FieldTile || (tile is BasicTile && tile.type == BasicTileType.ROAD))
            val hasVillageNeighbour = tile.neighbours.values.any {
                it is BasicTile && it.type == BasicTileType.VILLAGE
            } || newVillageTiles.any { newTile ->
                tile.neighbours.values.any { it.id == newTile }
            }
            require(hasVillageNeighbour)
            val hasForestNeighbour = tile.neighbours.values.any {
                it is BasicTile && it.type == BasicTileType.FOREST
            }
            require(!hasForestNeighbour)
            require(!newVillageTiles.contains(tile.id))
            newVillageTiles.add(tile.id)
        }
        for (f in e.farms) {
            validateCESowingPlans(f, newVillageTiles)
        }
    }

    private fun validateCESowingPlans(
        farm: Farm,
        ints: MutableSet<Int>
    ) {
        for (plan in farm.consideredSowingPlans) {
            val tiles = plan.fieldTiles.filter { it.id !in ints }
            require(!tiles.isEmpty())
        }
    }

    /**
     * Parse the schema file.
     */
    fun parse(e: Environment): Boolean {
        // load schema text
        val schema = SchemaLoader.forURL("classpath://schema/scenario.schema").load()

        // load instance JSON
        val instanceText = Files.readString(
            Paths.get(path)
        )
        val instanceJsonValue = JsonParser(instanceText).parse()

        // create validator
        val validator = Validator.create(schema, ValidatorConfig(FormatValidationPolicy.ALWAYS))

        // validate
        val result = validator.validate(instanceJsonValue)
        if (result != null) {
            Logger.getInstance().logFileInvalid(path)
            return false
        }

        try {
            val clouds = parseClouds(requireNotNull(instanceJsonValue.requireObject().get("clouds")), e)
            e.clouds.addAll(clouds)
            val incidents = parseIncidents(requireNotNull(instanceJsonValue.requireObject().get("incidents")), e)
            e.incidents.addAll(incidents)
            validateCityExpansions(e)
            ScenarioStuffChecker.validateCloudFormations(e)
            ScenarioStuffChecker.validateInitialClouds(e)
            Logger.getInstance().logFileParsedAndValidated(path)
            return true
        } catch (_: IllegalArgumentException) {
            Logger.getInstance().logFileInvalid(path)
        } catch (_: IllegalStateException) {
            Logger.getInstance().logFileInvalid(path)
        } catch (_: NoSuchElementException) {
            Logger.getInstance().logFileInvalid(path)
        }
        return false
    }
}
