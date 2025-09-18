package de.unisaarland.cs.se.selab.parser

import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.Tile

import org.json.JSONObject
import com.github.erosb.jsonsKema.*
import de.unisaarland.cs.se.selab.logger.Logger
import java.nio.file.Files
import java.nio.file.Paths

class MapParser(
    private val path: String
) {
    val tileIdToFarmId = mutableMapOf<Int, Int>()

    private fun parseTiles(json: IJsonValue, environment: Environment): List<Tile> {
        val jsonArray = json.requireArray()
        val tiles = mutableListOf<Tile>()
        for (jsonValue in jsonArray.elements) {
            val tile = parseTile(jsonValue, environment)
            tiles.add(tile)
        }
        return tiles
    }

    private fun parseTile(json: IJsonValue, environment: Environment): Tile {
        val jsonObject = json.requireObject()
        // General propreties.
        val id = jsonObject.get("id")!!.requireInt()
        val coordinates = jsonObject.get("coordinates")!!.requireObject()
        val x = coordinates.get("x")!!.requireInt()
        val y = coordinates.get("y")!!.requireInt()
        val category = jsonObject.get("category")!!.requireString()
        val farm = jsonObject.get("farm")?.requireInt()
        val airflow = jsonObject.get("airflow")?.requireBoolean()
        val direction = jsonObject.get("direction")?.requireString()
        val capacity = jsonObject.get("capacity")?.requireInt()
        val plant = jsonObject.get("plant")?.requireString()
        val possiblePlants = jsonObject.get("possiblePlants")?.requireArray()?.elements?.map { it.requireString() } ?: listOf()
        val shed = jsonObject.get("shed")?.requireBoolean()
        
    }

    fun fixUpFarms(json: JSONObject, environment: Environment): Unit {

    }

    fun parse(environment: Environment) {
        // load schema text
        val schemaText = Files.readString(
            Paths.get(ClassLoader.getSystemResource("schema/map.schema").toURI())
        )
        val schemaJsonValue = JsonParser(schemaText).parse()
        val schema = SchemaLoader(schemaJsonValue).load()

        // load instance JSON
        val instanceText = Files.readString(
            Paths.get(ClassLoader.getSystemResource("data/example.json").toURI())
        )
        val instanceJsonValue = JsonParser(instanceText).parse()

        // create validator
        val validator = Validator.create(schema, ValidatorConfig(FormatValidationPolicy.ALWAYS))

        // validate
        val result = validator.validate(instanceJsonValue)
        if (result != null) {
            Logger.getInstance().logFileInvalid(path)
        }

        parseTiles(instanceJsonValue.requireObject().get("tiles")!!, environment)
    }
}