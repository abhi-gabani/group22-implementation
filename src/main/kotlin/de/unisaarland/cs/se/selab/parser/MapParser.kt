package de.unisaarland.cs.se.selab.parser

import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.Tile

import org.json.JSONObject
import com.github.erosb.jsonsKema.*
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.tile.Almond
import de.unisaarland.cs.se.selab.tile.Apple
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileProperties
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Cherry
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.Direction
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.Grape
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Potato
import de.unisaarland.cs.se.selab.tile.TileShape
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
        val possiblePlants = jsonObject.get("possiblePlants")?.requireArray()?.
                                elements?.map { it.requireString() } ?: listOf()
        val shed = jsonObject.get("shed")?.requireBoolean()
        var flow: Direction? = null
        if (airflow != null && airflow.value) {
            flow = when (direction!!.value) {
                "0" -> Direction.DEG_0
                "45" -> Direction.DEG_45
                "90" -> Direction.DEG_90
                "135" -> Direction.DEG_135
                "180" -> Direction.DEG_180
                "225" -> Direction.DEG_225
                "270" -> Direction.DEG_270
                "315" -> Direction.DEG_315
                else -> throw IllegalArgumentException("Unknown direction: $direction")
            }
        }
        // if both x,y are even then it's octagon, if both are odd it's rhombus
        val shape = if (x % 2 == 0 && y % 2 == 0) {
            TileShape.OCTAGON
        } else {
            TileShape.SQUARE
        }
        val basicProperties = BasicTileProperties(id, Coordinate(x, y), shape)
        // switch on category
        if (category.value == "VILLAGE") {
            return BasicTile(basicProperties, BasicTileType.VILLAGE, shed!!.value, null)
        } else if (category.value == "ROAD") {
            return BasicTile(basicProperties, BasicTileType.ROAD, shed!!.value, flow)
        } else if (category.value == "PLANTATION") {
            if (farm != null) {
                tileIdToFarmId[id] = farm
            }
            val p = when(plant!!.value) {
                "ALMOND" -> Almond()
                "APPLE" -> Apple()
                "CHERRY" -> Cherry()
                "GRAPE" -> Grape()
                else -> throw IllegalArgumentException("Unknown plant type: $plant")
            }

            return PlantationTile(basicProperties, p, flow, capacity!!)
        } else if (category.value == "MEADOW") {
            return BasicTile(basicProperties, BasicTileType.MEADOW, shed!!.value, flow)
        } else if (category.value == "FOREST") {
            return BasicTile(basicProperties, BasicTileType.FOREST, shed!!.value, flow)
        } else if (category.value == "FIELD") {
            if (farm != null) {
                tileIdToFarmId[id] = farm
            }
            val possiblePlants = possiblePlants.map {
                when (it.value) {
                    "POTATO" -> PlantType.POTATO
                    "WHEAT" -> PlantType.WHEAT
                    "OAT" -> PlantType.OAT
                    "PUMPKIN" -> PlantType.PUMPKIN
                    else -> throw IllegalArgumentException("Unknown plant type: $it")
                }
            }.toSet()
            return FieldTile(basicProperties, possiblePlants, flow, capacity!!)
        } else if (category.value == "FARMSTEAD") {
            if (farm != null) {
                tileIdToFarmId[id] = farm
            }
            return BasicTile(basicProperties, BasicTileType.FARMSTEAD, shed!!.value, flow)
        } else {
            throw IllegalArgumentException("Unknown category: $category")
        }
    }

    fun fixUpFarms(environment: Environment): Unit {
        // for each farm: set tiles
        for (f in environment.farms) {
            val farmTiles = tileIdToFarmId.filter { it.value == f.id }.map { it.key }
            for (tileId in farmTiles) {
                val tile = environment.getTileById(tileId)
                if (tile != null) {
                    f.registerOwnedTile(tile)
                }
            }
        }
    }

    fun parse(environment: Environment) {
        val schema = SchemaLoader.forURL("classpath://schema/map.schema").load()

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
            return;
        }

        try {
            val tiles = parseTiles(instanceJsonValue.requireObject().get("tiles")!!, environment)
            for (tile in tiles) {
                environment.addTile(tile)
            }
            for (tile in tiles) {
                // Set neighbours of each tile. For each tile, if it is square then it has 4 neighbours: -1,-1, -1,1, 1,-1, 1,1
                // directions are 45, 135, 225, 315
                if (tile.shape == TileShape.SQUARE) {
                    val deltas = listOf(
                        Pair(-1, -1) to Direction.DEG_225,
                        Pair(-1, 1) to Direction.DEG_135,
                        Pair(1, -1) to Direction.DEG_315,
                        Pair(1, 1) to Direction.DEG_45
                    )
                    for ((delta, direction) in deltas) {
                        val neighborCoord =
                            Coordinate(tile.coordinate.x + delta.first, tile.coordinate.y + delta.second)
                        val neighborTile = environment.getTileByCoordinate(neighborCoord)
                        if (neighborTile != null) {
                            tile.neighbours[direction] = neighborTile
                        }
                    }
                } else {
                    // Ditto... for octagon, coordinates are (0,-2), (1,1), (2,0), (1,-1), (0,2), (-1,1), (-2,0), (-1,-1)
                    // directions are 0, 45, 90, 135, 180, 225, 270, 315
                    val deltas = listOf(
                        Pair(0, -2) to Direction.DEG_0,
                        Pair(1, -1) to Direction.DEG_45,
                        Pair(2, 0) to Direction.DEG_90,
                        Pair(1, 1) to Direction.DEG_135,
                        Pair(0, 2) to Direction.DEG_180,
                        Pair(-1, 1) to Direction.DEG_225,
                        Pair(-2, 0) to Direction.DEG_270,
                        Pair(-1, -1) to Direction.DEG_315
                    )
                    for ((delta, direction) in deltas) {
                        val neighborCoord =
                            Coordinate(tile.coordinate.x + delta.first, tile.coordinate.y + delta.second)
                        val neighborTile = environment.getTileByCoordinate(neighborCoord)
                        if (neighborTile != null) {
                            tile.neighbours[direction] = neighborTile
                        }
                    }
                }
            }
            Logger.getInstance().logFileParsedAndValidated(path)
        } catch (e: Exception) {
            Logger.getInstance().logFileInvalid(path)
        }
    }
}