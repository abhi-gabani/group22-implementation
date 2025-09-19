package de.unisaarland.cs.se.selab.parser

import com.github.erosb.jsonsKema.FormatValidationPolicy
import com.github.erosb.jsonsKema.IJsonObject
import com.github.erosb.jsonsKema.IJsonValue
import com.github.erosb.jsonsKema.JsonParser
import com.github.erosb.jsonsKema.SchemaLoader
import com.github.erosb.jsonsKema.Validator
import com.github.erosb.jsonsKema.ValidatorConfig
import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.simulation.SowingPlan
import de.unisaarland.cs.se.selab.tile.BFS
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantType
import java.nio.file.Files
import java.nio.file.Paths

class FarmParser(
    private val path: String
) {
    private fun parseMachines(json: IJsonValue, environment: Environment) : List<Machine> {
        val jsonArray = json.requireArray()
        val machines = mutableListOf<Machine>()
        for (jsonValue in jsonArray.elements) {
            val machine = parseMachine(jsonValue, environment)
            machines.add(machine)
        }
        return machines
    }

    private fun parseMachine(json: IJsonValue, environment: Environment) : Machine {
        // "id", "name", "actions", "plants", "duration", "location"
        val jsonObject = json.requireObject()
        val id = jsonObject.get("id")!!.requireInt()
        val name = jsonObject.get("name")!!.requireString()
        val actions = jsonObject.get("actions")!!.requireArray()
        val plants = jsonObject.get("plants")!!.requireArray()
        val duration = jsonObject.get("duration")!!.requireInt()
        val location = jsonObject.get("location")!!.requireInt()
        val actionTypes = actions.elements.map { it.requireString() }.map { actionStr ->
            when (actionStr.value) {
                "SOWING" -> ActionType.SOWING
                "HARVESTING" -> ActionType.HARVESTING
                "IRRIGATING" -> ActionType.IRRIGATING
                "MOWING" -> ActionType.MOWING
                "CUTTING" -> ActionType.CUTTING
                "WEEDING" -> ActionType.WEEDING
                else -> throw IllegalArgumentException("Unknown action type: ${actionStr.value}")
            }
        }.toSet()
        val plantTypes = plants.elements.map { it.requireString() }.map { plantStr ->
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
        }.toSet()
        val tile = environment.getTileById(location)
            ?: throw IllegalArgumentException("Machine location with id $location does not exist")
        return Machine(id, actionTypes, plantTypes, duration, tile)
    }

    private fun parseSowingPlans(json: IJsonValue, environment: Environment) : List<SowingPlan> {
        val jsonArray = json.requireArray()
        val sowingPlans = mutableListOf<SowingPlan>()
        for (jsonValue in jsonArray.elements) {
            val sowingPlan = parseSowingPlan(jsonValue, environment)
            sowingPlans.add(sowingPlan)
        }
        return sowingPlans
    }

    private fun parseSowingPlan(json: IJsonValue, environment: Environment) : SowingPlan {
        /*
        "anyOf": [
        { "required": ["id", "tick", "plant", "fields"] },
        { "required": ["id", "tick", "plant", "location", "radius"] }
      ]
         */
        val jsonObject = json.requireObject()
        val id = jsonObject.get("id")!!.requireInt()
        val tick = jsonObject.get("tick")!!.requireInt()
        val plant = jsonObject.get("plant")!!.requireString()
        val fields = jsonObject.get("fields")?.requireArray()
        val location = jsonObject.get("location")?.requireObject()
        val radius = jsonObject.get("radius")?.requireInt()
        val plantType = when (plant.value) {
            "POTATO" -> PlantType.POTATO
            "WHEAT" -> PlantType.WHEAT
            "OAT" -> PlantType.OAT
            "PUMPKIN" -> PlantType.PUMPKIN
            else -> throw IllegalArgumentException("Unknown plant type: ${plant.value}")
        }
        if (fields != null) {
            val fieldTiles = fields.elements.map { it.requireInt() }.map { environment.getTileById(it) }.filterIsInstance<FieldTile>().toMutableList()
            return SowingPlan(id, tick, plantType, fieldTiles)
        } else if (location != null && radius != null) {
            val x = location.get("x")!!.requireInt()
            val y = location.get("y")!!.requireInt()
            val tiles = BFS.tilesInRadius(environment.getTileByCoordinate(Coordinate(x, y))!!, radius).filterIsInstance<FieldTile>().toMutableList()
            return SowingPlan(id, tick, plantType, tiles)
        } else {
            throw IllegalArgumentException("Sowing plan $id must have either fields or location and radius")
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
        /*
        "id",
        "name",
        "farmsteads",
        "fields",
        "plantations",
        "machines",
        "sowingPlans"
         */
        val jsonObject = json.requireObject()
        val id = jsonObject.get("id")!!.requireInt()
        val name = jsonObject.get("name")!!.requireString()
        val farmsteads = jsonObject.get("farmsteads")!!.requireArray()
        val fields = jsonObject.get("fields")!!.requireArray()
        val plantations = jsonObject.get("plantations")!!.requireArray()
        val machines = jsonObject.get("machines")!!.requireArray()
        val sowingPlans = jsonObject.get("sowingPlans")!!.requireArray()
        val farm = Farm(id, name.value)
        farmsteads.elements.map { it.requireInt() }.map { environment.getTileById(it) }.forEach {
            if(it == null) throw IllegalArgumentException("Farmstead tile with id ${it} does not exist")
            farm.registerOwnedTile(it)
        }
        fields.elements.map { it.requireInt() }.map { environment.getTileById(it) }.forEach {
            if (it == null) throw IllegalArgumentException("Field tile with id ${it} does not exist")
            farm.registerOwnedTile(it)
        }
        plantations.elements.map { it.requireInt() }.map { environment.getTileById(it) }.forEach {
            if (it == null) throw IllegalArgumentException("Plantation tile with id ${it} does not exist")
            farm.registerOwnedTile(it)
        }
        parseMachines(machines, environment).forEach { farm.registerOwnedMachine(it) }
        parseSowingPlans(sowingPlans, environment).forEach { farm.addSowingPlan(it) }
        return farm
    }

    fun parse(environment: Environment) {
        // load schema text
        val schemaText = Files.readString(
            Paths.get(ClassLoader.getSystemResource("schema/farms.schema").toURI())
        )
        val schemaJsonValue = JsonParser(schemaText).parse()
        val schema = SchemaLoader(schemaJsonValue).load()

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
        }

        val farms = parseFarms(instanceJsonValue.requireObject().get("farms")!!, environment)
        for (f in farms) {
            environment.addFarm(f)
        }
    }
}