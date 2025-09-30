package de.unisaarland.cs.se.selab.parser

import com.github.erosb.jsonsKema.FormatValidationPolicy
import com.github.erosb.jsonsKema.IJsonValue
import com.github.erosb.jsonsKema.JsonParser
import com.github.erosb.jsonsKema.SchemaLoader
import com.github.erosb.jsonsKema.Validator
import com.github.erosb.jsonsKema.ValidatorConfig
import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.LogLevel
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.simulation.SowingPlan
import de.unisaarland.cs.se.selab.tile.BFS
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.PlantationTile
import java.io.StringWriter
import java.nio.file.Files
import java.nio.file.Paths

const val ID_STRING = "id"

/**
 * Parses the farms JSON file according to schema.
 * Creates new machines and farms, subsequently putting them in the environment.
 * Validation is also performed.
 *
 * The following checks are performed:
 * - that all machines globally have unique names;
 * - that all farms globally have unique names
 * - that all the necessary keys for each type of the JSON entry are present. this was a thing since run 1.
 * - action types and plant names must match a set of strings
 * - machine actions and plant types can not be empty
 * - machine must be initially on a tile with shed
 * - sowing plans must name plant types matched against a set of strings
 * - must either define fields OR location and radius
 * - if it has fields specified, at least one field tile must be in the list, they have to be unique,
 *   and at least one field must have it so that we can sow the given plant type by the sowing plan on it
 * - if it has location and radius specified, there must be at least one field tile in the radius where we
 *   can sow that plant type.
 * - farm farmsteads, fields and plantations must be listed only once per each category and the tile type must
 *   match the category it has been put into.
 * - each machine must start at a tile we own
 * - all farms specified in the map.json exist in environment
 * - map.json and farms,json must be mutually coherent
 * - a farm must own at least one farmstead and at least one field OR plantation tile
 * - a tile can not be owned by two farms
 * - all IDs are unique.
 */
class FarmParser(
    private val path: String
) {
    private val machineNamesSeen = mutableSetOf<String>()
    private val farmNamesSeen = mutableSetOf<String>()

    private fun parseMachines(json: IJsonValue, environment: Environment): List<Machine> {
        val jsonArray = json.requireArray()
        val machines = mutableListOf<Machine>()
        for (jsonValue in jsonArray.elements) {
            val machine = parseMachine(jsonValue, environment)
            machines.add(machine)
        }
        return machines
    }

    private fun parseMachine(json: IJsonValue, environment: Environment): Machine {
        val jsonObject = json.requireObject()
        val id = requireNotNull(jsonObject.get(ID_STRING)).requireInt()
        val name = requireNotNull(jsonObject.get("name")).requireString().value
        require(!machineNamesSeen.contains(name)) { "Machine name $name is not unique" }
        machineNamesSeen.add(name)
        val actions = requireNotNull(jsonObject.get("actions")).requireArray()
        val plants = requireNotNull(jsonObject.get("plants")).requireArray()
        val duration = requireNotNull(jsonObject.get("duration")).requireInt()
        val location = requireNotNull(jsonObject.get("location")).requireInt()
        val actionTypes = toSetUniquely(
            actions.elements.map { it.requireString() }.map { actionStr ->
                when (actionStr.value) {
                    "SOWING" -> ActionType.SOWING
                    "HARVESTING" -> ActionType.HARVESTING
                    "IRRIGATING" -> ActionType.IRRIGATING
                    "MOWING" -> ActionType.MOWING
                    "CUTTING" -> ActionType.CUTTING
                    "WEEDING" -> ActionType.WEEDING
                    else -> throw IllegalArgumentException("Unknown action type: ${actionStr.value}")
                }
            }
        )
        val plantTypes = toSetUniquely(
            plants.elements.map { it.requireString() }.map { plantStr ->
                when (plantStr.value) {
                    "POTATO" -> PlantType.POTATO
                    "WHEAT" -> PlantType.WHEAT
                    "OAT" -> PlantType.OAT
                    "PUMPKIN" -> PlantType.PUMPKIN
                    "ALMOND" -> PlantType.ALMOND
                    "APPLE" -> PlantType.APPLE
                    "CHERRY" -> PlantType.CHERRY
                    "GRAPE" -> PlantType.GRAPE
                    else -> throw IllegalArgumentException("Unknown plant type: ${plantStr.value}")
                }
            }
        )
        require(!actionTypes.isEmpty())
        require(!plantTypes.isEmpty())
        val tile = environment.getTileById(location)
            ?: throw IllegalArgumentException("Machine location with id $location does not exist")
        // Ensure that tile has a shed:
        require(tile.hasShed) { "Machine location with id $location ia not in a shed" }
        return Machine(id, actionTypes, plantTypes, duration, tile)
    }

    private fun<T> toSetUniquely(a: List<T>): Set<T> {
        val set = a.toSet()
        require(set.size == a.size)
        return set
    }
    private fun parseSowingPlans(json: IJsonValue, environment: Environment): List<SowingPlan> {
        val jsonArray = json.requireArray()
        val sowingPlans = mutableListOf<SowingPlan>()
        for (jsonValue in jsonArray.elements) {
            val sowingPlan = parseSowingPlan(jsonValue, environment)
            sowingPlans.add(sowingPlan)
        }
        return sowingPlans
    }

    private fun parseSowingPlan(json: IJsonValue, environment: Environment): SowingPlan {
        val jsonObject = json.requireObject()
        val id = requireNotNull(jsonObject.get(ID_STRING)).requireInt()
        val tick = requireNotNull(jsonObject.get("tick")).requireInt()
        val plant = requireNotNull(jsonObject.get("plant")).requireString()
        val fields = jsonObject.get("fields")?.requireArray()
        val location = jsonObject.get("location")?.requireInt()
        val radius = jsonObject.get("radius")?.requireInt()
        val plantType = run {
            require(PlantType.entries.any { it.name == plant.value }) {
                "Unknown plant type: ${plant.value}"
            }
            PlantType.valueOf(plant.value)
        }

        val hasFields = fields != null
        val hasArea = location != null && radius != null
        require(hasFields.xor(hasArea)) {
            "Sowing plan $id must have either fields or location and radius"
        }

        return if (hasFields) {
            val fieldTiles = fields.elements
                .map { it.requireInt() }
                .map { environment.getTileById(it) }
                .filterIsInstance<FieldTile>()
                .toMutableList()

            require(!fieldTiles.isEmpty())
            require(fieldTiles.size == fields.elements.size) {
                "Some tiles in fields are not FieldTiles"
            }
            require(fieldTiles.any { it.possiblePlants.contains(plantType) })

            SowingPlan(id, tick, plantType, fieldTiles)
        } else {
            val origin = requireNotNull(environment.getTileById(requireNotNull(location)))
            val r = requireNotNull(radius) { "radius required" }

            val tiles = BFS.tilesInRadius(origin, r)
                .filterIsInstance<FieldTile>()
                .toMutableList()

            require(!tiles.isEmpty())
            require(tiles.any { it.possiblePlants.contains(plantType) })

            SowingPlan(id, tick, plantType, tiles)
        }
    }

    private fun parseFarms(json: IJsonValue, environment: Environment): List<Farm> {
        val jsonArray = json.requireArray()
        val farms = mutableListOf<Farm>()
        for (jsonValue in jsonArray.elements) {
            val farm = parseFarm(jsonValue.requireObject(), environment)
            farms.add(farm)
        }
        return farms
    }

    private fun parseFarm(json: IJsonValue, environment: Environment): Farm {
        val jsonObject = json.requireObject()
        val id = requireNotNull(jsonObject.get(ID_STRING)).requireInt()
        val name = requireNotNull(jsonObject.get("name")).requireString().value
        require(!farmNamesSeen.contains(name)) { "Farm name $name is not unique" }
        farmNamesSeen.add(name)
        val farmsteads = requireNotNull(jsonObject.get("farmsteads")).requireArray()
        val fields = requireNotNull(jsonObject.get("fields")).requireArray()
        val plantations = requireNotNull(jsonObject.get("plantations")).requireArray()
        val machines = requireNotNull(jsonObject.get("machines")).requireArray()
        val sowingPlans = requireNotNull(jsonObject.get("sowingPlans")).requireArray()
        val farm = Farm(id)
        val seenTiles = mutableSetOf<Int>()
        farmsteads.elements.map { it.requireInt() }.map { environment.getTileById(it) }.forEach {
            val tile = requireNotNull(it)
            require(!seenTiles.contains(tile.id))
            seenTiles.add(tile.id)
            require(tile is BasicTile && tile.type == BasicTileType.FARMSTEAD)
            farm.registerOwnedTile(tile)
        }
        fields.elements.map { it.requireInt() }.map { environment.getTileById(it) }.forEach {
            val tile = requireNotNull(it)
            require(!seenTiles.contains(tile.id))
            seenTiles.add(tile.id)
            require(tile is FieldTile)
            farm.registerOwnedTile(tile)
        }
        plantations.elements.map { it.requireInt() }.map { environment.getTileById(it) }.forEach {
            val tile = requireNotNull(it)
            require(!seenTiles.contains(tile.id))
            seenTiles.add(tile.id)
            require(tile is PlantationTile)
            farm.registerOwnedTile(tile)
        }
        parseMachines(machines, environment).forEach { farm.registerOwnedMachine(it) }
        parseSowingPlans(sowingPlans, environment).forEach { farm.addSowingPlan(it) }
        // for each machine ensure that it rests on a tile that we own
        for (m in farm.ownedMachines) {
            require(farm.ownedTiles.contains(m.location))
        }
        // farm owns at least one machine:
        require(farm.ownedMachines.isNotEmpty()) { "Farm $id must own at least one machine" }
        return farm
    }

    private fun fixUpFarms(environment: Environment, mapParser: MapParser): Boolean {
        // Ensure that all farms specified in tileIdToFarmId exist in environment.
        val farmIds = mapParser.tileIdToFarmId.values.toSet()
        for (farmId in farmIds) {
            if (!environment.farms.map { it.id }.contains(farmId)) {
                return false
            }
        }
        // Invert the mapping: assure that each key in tileIdToFarmId belongs to a
        // tile in farm s.t. farm.id is value of tileIdToFarmId[tile.id].
        for (farm in environment.farms) {
            val ownedTiles = farm.ownedTiles.map { it.id }.toSet()
            val expectedTiles = mapParser.tileIdToFarmId.filter { it.value == farm.id }.keys
            if (!ownedTiles.containsAll(expectedTiles) || !expectedTiles.containsAll(ownedTiles)) {
                return false
            }
        }
        return true
    }

    /**
     * Parse the farms JSON file given the map parser state and the environment in which
     * the resulting objects are desired to be created.
     */
    fun parse(environment: Environment, mapParser: MapParser): Boolean {
        // load schema text
        val schema = SchemaLoader.forURL("classpath://schema/farms.schema").load()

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
            val farms = parseFarms(requireNotNull(instanceJsonValue.requireObject().get("farms")), environment)
            require(!farms.isEmpty())
            for (f in farms) {
                environment.addFarm(f)
            }
            if (FarmStuffChecker.performExtendedValidation(environment) && fixUpFarms(environment, mapParser)) {
                Logger.getInstance().logFileParsedAndValidated(path)
                return true
            } else {
                Logger.getInstance().logFileInvalid(path)
                return false
            }
        } catch (_: IllegalArgumentException) {
            Logger.getInstance().logFileInvalid(path)
            StringWriter().also {
                val pw = java.io.PrintWriter(it)
                pw.println("Stack trace:")
                pw.println()
                it.flush()
                Logger.getInstance().log(LogLevel.DEBUG, it.toString())
            }
        } catch (_: IllegalStateException) {
            Logger.getInstance().logFileInvalid(path)
            StringWriter().also {
                val pw = java.io.PrintWriter(it)
                pw.println("Stack trace:")
                pw.println()
                it.flush()
                Logger.getInstance().log(LogLevel.DEBUG, it.toString())
            }
        } catch (_: NoSuchElementException) {
            Logger.getInstance().logFileInvalid(path)
            StringWriter().also {
                val pw = java.io.PrintWriter(it)
                pw.println("Stack trace:")
                pw.println()
                it.flush()
                Logger.getInstance().log(LogLevel.DEBUG, it.toString())
            }
        }
        return false
    }
}
