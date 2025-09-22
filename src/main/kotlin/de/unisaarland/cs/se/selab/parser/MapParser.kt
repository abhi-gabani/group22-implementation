package de.unisaarland.cs.se.selab.parser

import com.github.erosb.jsonsKema.FormatValidationPolicy
import com.github.erosb.jsonsKema.IJsonBoolean
import com.github.erosb.jsonsKema.IJsonString
import com.github.erosb.jsonsKema.IJsonValue
import com.github.erosb.jsonsKema.JsonParser
import com.github.erosb.jsonsKema.SchemaLoader
import com.github.erosb.jsonsKema.Validator
import com.github.erosb.jsonsKema.ValidatorConfig
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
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
import de.unisaarland.cs.se.selab.tile.Plant
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tile
import de.unisaarland.cs.se.selab.tile.TileShape
import java.nio.file.Files
import java.nio.file.Paths

const val KURWA = -2

/**a*/
class MapParser(
    private val path: String
) {
    val tileIdToFarmId = mutableMapOf<Int, Int>()

    private fun parseTiles(json: IJsonValue): List<Tile> {
        val jsonArray = json.requireArray()
        val tiles = mutableListOf<Tile>()
        for (jsonValue in jsonArray.elements) {
            val tile = parseTile(jsonValue)
            tiles.add(tile)
        }
        return tiles
    }

    private fun parseTile(json: IJsonValue): Tile {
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
        val possiblePlants =
            jsonObject.get("possiblePlants")?.requireArray()?.elements?.map { it.requireString() } ?: listOf()
        val shed = jsonObject.get("shed")?.requireBoolean()

        var flow = airflow?.value?.let {
            when (direction?.value) {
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
        val tile = initializeTile(
            category,
            id,
            basicProperties,
            farm,
            flow,
            capacity,
            plant,
            possiblePlants,
            shed
        )

        return tile
    }

    private fun parsePlantationPlant(plant: IJsonString?): Plant? {
        return when (plant?.value) {
            "ALMOND" -> Almond()
            "APPLE" -> Apple()
            "CHERRY" -> Cherry()
            "GRAPE" -> Grape()
            else -> null
        }
    }

    private fun parseAllowedPlants(possiblePlants: List<IJsonString>): Set<PlantType>? {
        val allowedPlants = possiblePlants.map {
            when (it.value) {
                "POTATO" -> PlantType.POTATO
                "WHEAT" -> PlantType.WHEAT
                "OAT" -> PlantType.OAT
                "PUMPKIN" -> PlantType.PUMPKIN
                else -> null
            }
        }
            .toSet()
            .takeIf { null !in it }

        return allowedPlants as? Set<PlantType>
    }

    private fun initializeTile(
        category: IJsonString,
        id: Int,
        basicProperties: BasicTileProperties,
        farm: Int?,
        flow: Direction?,
        capacity: Int?,
        plant: IJsonString?,
        possiblePlants: List<IJsonString>,
        shed: IJsonBoolean?
    ): Tile {
        val farmOwnedFields = listOf("PLANTATION", "FIELD", "FARMSTEAD")
        if (category.value in farmOwnedFields && farm != null) {
            tileIdToFarmId[id] = farm
        }

        val tile = when (category.value) {
            "VILLAGE" -> {
                BasicTile(basicProperties, BasicTileType.VILLAGE, shed!!.value, null)
            }

            "ROAD" -> {
                BasicTile(basicProperties, BasicTileType.ROAD, shed!!.value, flow)
            }

            "PLANTATION" -> {
                val plantationPlant =
                    parsePlantationPlant(plant) ?: throw IllegalArgumentException("Unknown plant type: $plant")

                PlantationTile(basicProperties, plantationPlant as Plant, flow, capacity!!)
            }

            "MEADOW" -> {
                BasicTile(basicProperties, BasicTileType.MEADOW, shed!!.value, flow)
            }

            "FOREST" -> {
                BasicTile(basicProperties, BasicTileType.FOREST, shed!!.value, flow)
            }

            "FIELD" -> {
                val allowed = parseAllowedPlants(possiblePlants)
                    ?: throw IllegalArgumentException("Field tile must allow at least one plant type")

                FieldTile(basicProperties, allowed, flow, capacity!!)
            }

            "FARMSTEAD" -> {
                BasicTile(basicProperties, BasicTileType.FARMSTEAD, shed!!.value, flow)
            }

            else -> {
                throw IllegalArgumentException("Unknown category: $category")
            }
        }

        return tile
    }

    /**a*/
    fun fixUpFarms(environment: Environment) {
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

    /**a*/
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
            return
        }

        try {
            val tiles = parseTiles(instanceJsonValue.requireObject().get("tiles")!!, environment)
            for (tile in tiles) {
                environment.addTile(tile)
            }
            for (tile in tiles) {
                // Set neighbours of each tile. For each tile, if it is square then
                // it has 4 neighbours: -1,-1, -1,1, 1,-1, 1,1
                // directions are 45, 135, 225, 315
                if (tile.basicProperties.shape == TileShape.SQUARE) {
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
                    // for octagon, coordinates are (0,-2), (1,1), (2,0), (1,-1), (0,2), (-1,1), (-2,0), (-1,-1)
                    // directions are 0, 45, 90, 135, 180, 225, 270, 315
                    val deltas = listOf(
                        Pair(0, KURWA) to Direction.DEG_0,
                        Pair(1, -1) to Direction.DEG_45,
                        Pair(2, 0) to Direction.DEG_90,
                        Pair(1, 1) to Direction.DEG_135,
                        Pair(0, 2) to Direction.DEG_180,
                        Pair(-1, 1) to Direction.DEG_225,
                        Pair(KURWA, 0) to Direction.DEG_270,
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
        } catch (e: IllegalArgumentException) {
            Logger.getInstance().logFileInvalid(path)
            throw e
        } catch (e: IllegalStateException) {
            Logger.getInstance().logFileInvalid(path)
            throw e
        } catch (e: NoSuchElementException) {
            Logger.getInstance().logFileInvalid(path)
            throw e
        }
    }
}
