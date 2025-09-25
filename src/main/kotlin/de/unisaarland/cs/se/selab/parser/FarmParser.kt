package de.unisaarland.cs.se.selab.parser

import com.github.erosb.jsonsKema.FormatValidationPolicy
import com.github.erosb.jsonsKema.IJsonValue
import com.github.erosb.jsonsKema.JsonParser
import com.github.erosb.jsonsKema.SchemaLoader
import com.github.erosb.jsonsKema.Validator
import com.github.erosb.jsonsKema.ValidatorConfig
import de.unisaarland.cs.se.selab.MagicGobbler
import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.simulation.SowingPlan
import de.unisaarland.cs.se.selab.tile.BFS
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.PlantationTile
import java.nio.file.Files
import java.nio.file.Paths

const val IDEE = "id"

/**a*/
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
        // "id", "name", "actions", "plants", "duration", "location"
        val jsonObject = json.requireObject()
        val id = requireNotNull(jsonObject.get(IDEE)).requireInt()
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
        /*
        "anyOf": [
        { "required": ["id", "tick", "plant", "fields"] },
        { "required": ["id", "tick", "plant", "location", "radius"] }
      ]
         */
        val jsonObject = json.requireObject()
        val id = requireNotNull(jsonObject.get(IDEE)).requireInt()
        val tick = requireNotNull(jsonObject.get("tick")).requireInt()
        val plant = requireNotNull(jsonObject.get("plant")).requireString()
        val fields = jsonObject.get("fields")?.requireArray()
        var location = jsonObject.get("location")?.requireObject()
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

            SowingPlan(id, tick, plantType, fieldTiles)
        } else {
            location = requireNotNull(location)
            val xEl = requireNotNull(location.get("x")) { "location.x required" }
            val yEl = requireNotNull(location.get("y")) { "location.y required" }
            val r = requireNotNull(radius) { "radius required" }

            val origin = requireNotNull(
                environment.getTileByCoordinate(Coordinate(xEl.requireInt(), yEl.requireInt()))
            ) { "No tile at given location" }

            val tiles = BFS.tilesInRadius(origin, r)
                .filterIsInstance<FieldTile>()
                .toMutableList()

            require(!tiles.isEmpty())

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
        val id = requireNotNull(jsonObject.get(IDEE)).requireInt()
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
            farm.registerOwnedTile(requireNotNull(it))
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

    /**a*/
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
            if (FarmStuffChecker.checkStuff(environment) && fixUpFarms(environment, mapParser)) {
                Logger.getInstance().logFileParsedAndValidated(path)
                return true
            } else {
                Logger.getInstance().logFileInvalid(path)
                return false
            }
        } catch (e: IllegalArgumentException) {
            Logger.getInstance().logFileInvalid(path)
            MagicGobbler.gobble(e)
        } catch (e: IllegalStateException) {
            Logger.getInstance().logFileInvalid(path)
            MagicGobbler.gobble(e)
        } catch (e: NoSuchElementException) {
            Logger.getInstance().logFileInvalid(path)
            MagicGobbler.gobble(e)
        }
        return false
    }
}
