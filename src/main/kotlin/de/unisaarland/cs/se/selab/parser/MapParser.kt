package de.unisaarland.cs.se.selab.parser

import com.github.erosb.jsonsKema.FormatValidationPolicy
import com.github.erosb.jsonsKema.IJsonString
import com.github.erosb.jsonsKema.IJsonValue
import com.github.erosb.jsonsKema.JsonParser
import com.github.erosb.jsonsKema.SchemaLoader
import com.github.erosb.jsonsKema.Validator
import com.github.erosb.jsonsKema.ValidatorConfig
import de.unisaarland.cs.se.selab.MagicGobbler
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

val DELTAS_OCTAGON = listOf(
    Pair(0, KURWA) to Direction.DEG_0,
    Pair(1, -1) to Direction.DEG_45,
    Pair(2, 0) to Direction.DEG_90,
    Pair(1, 1) to Direction.DEG_135,
    Pair(0, 2) to Direction.DEG_180,
    Pair(-1, 1) to Direction.DEG_225,
    Pair(KURWA, 0) to Direction.DEG_270,
    Pair(-1, -1) to Direction.DEG_315
)

val DELTAS_SQUARE = listOf(
    Pair(-1, -1) to Direction.DEG_315,
    Pair(-1, 1) to Direction.DEG_225,
    Pair(1, -1) to Direction.DEG_45,
    Pair(1, 1) to Direction.DEG_135
)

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
        val id = requireNotNull(jsonObject.get("id")).requireInt()
        val coordinates = requireNotNull(jsonObject.get("coordinates")).requireObject()
        val x = requireNotNull(coordinates.get("x")).requireInt()
        val y = requireNotNull(coordinates.get("y")).requireInt()
        val category = requireNotNull(requireNotNull(jsonObject.get("category"))).requireString()
        val farm = jsonObject.get("farm")?.requireInt()
        val airflow = jsonObject.get("airflow")?.requireBoolean()
        val direction = jsonObject.get("direction")?.requireString()
        val capacity = jsonObject.get("capacity")?.requireInt()
        val plant = jsonObject.get("plant")?.requireString()
        val possiblePlants =
            jsonObject.get("possiblePlants")?.requireArray()?.elements?.map { it.requireString() }.orEmpty()
        val shed = jsonObject.get("shed")?.requireBoolean()

        val flow = airflow?.value?.let {
            when (direction?.value) {
                "0" -> Direction.DEG_0
                "45" -> Direction.DEG_45
                "90" -> Direction.DEG_90
                "135" -> Direction.DEG_135
                "180" -> Direction.DEG_180
                "225" -> Direction.DEG_225
                "270" -> Direction.DEG_270
                "315" -> Direction.DEG_315
                null -> null
                else -> throw IllegalArgumentException("Unknown direction.")
            }
        }

        // if both x,y are even then it's octagon, if both are odd it's rhombus
        val shape = if (x % 2 == 0 && y % 2 == 0) {
            TileShape.OCTAGON
        } else if (x % 2 != 0 && y % 2 != 0) {
            TileShape.SQUARE
        } else {
            error("Bad Tile.")
        }

        if (direction != null && shape == TileShape.SQUARE) {
            // Only 4 directons allowed: 45, 135, 225, 315
            require(direction.value in listOf("45", "135", "225", "315")) {
                "Square tiles can only have directions 45, 135, 225, or 315."
            }
        }

        val basicProperties = BasicTileProperties(id, Coordinate(x, y), shape)

        // switch on category
        val tile = initializeTile(
            category,
            id,
            basicProperties,
            farm ?: -1,
            flow,
            capacity ?: 0,
            plant,
            possiblePlants,
            shed?.value == true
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
        val allowedPlants = possiblePlants.mapNotNull {
            when (it.value) {
                "POTATO" -> PlantType.POTATO
                "WHEAT" -> PlantType.WHEAT
                "OAT" -> PlantType.OAT
                "PUMPKIN" -> PlantType.PUMPKIN
                else -> null
            }
        }.toSet()

        return allowedPlants.takeIf { it.isNotEmpty() }
    }

    private fun initializeTile(
        category: IJsonString,
        id: Int,
        basicProperties: BasicTileProperties,
        farm: Int,
        flow: Direction?,
        capacity: Int,
        plant: IJsonString?,
        possiblePlants: List<IJsonString>,
        shed: Boolean
    ): Tile {
        val farmOwnedFields = listOf("PLANTATION", "FIELD", "FARMSTEAD")
        if (category.value in farmOwnedFields) {
            require(!tileIdToFarmId.contains(id))
            tileIdToFarmId[id] = farm
        }

        val tile = when (category.value) {
            "VILLAGE" -> {
                BasicTile(basicProperties, BasicTileType.VILLAGE, shed, null)
            }

            "ROAD" -> {
                BasicTile(basicProperties, BasicTileType.ROAD, shed, flow)
            }

            "PLANTATION" -> {
                val plantationPlant =
                    parsePlantationPlant(plant) ?: throw IllegalArgumentException("Unknown plant type.")

                PlantationTile(basicProperties, plantationPlant, flow, capacity)
            }

            "MEADOW" -> {
                BasicTile(basicProperties, BasicTileType.MEADOW, shed, flow)
            }

            "FOREST" -> {
                BasicTile(basicProperties, BasicTileType.FOREST, shed, flow)
            }

            "FIELD" -> {
                val allowed = parseAllowedPlants(possiblePlants)
                    ?: throw IllegalArgumentException("Field tile must allow at least one plant type")

                FieldTile(basicProperties, allowed, flow, capacity)
            }

            "FARMSTEAD" -> {
                BasicTile(basicProperties, BasicTileType.FARMSTEAD, shed, flow)
            }

            else -> {
                throw IllegalArgumentException("Unknown category: $category")
            }
        }

        return tile
    }

    /**a*/
    fun fixUpFarms(environment: Environment): Boolean {
        // Ensure that all farms specified in tileIdToFarmId exist in environment.
        val farmIds = tileIdToFarmId.values.toSet()
        for (farmId in farmIds) {
            if (!environment.farms.map { it.id }.contains(farmId)) {
                return false
            }
        }
        // Invert the mapping: assure that each key in tileIdToFarmId belongs to a
        // tile in farm s.t. farm.id is value of tileIdToFarmId[tile.id].
        for (farm in environment.farms) {
            val ownedTiles = farm.ownedTiles.map { it.id }.toSet()
            val expectedTiles = tileIdToFarmId.filter { it.value == farm.id }.keys
            if (!ownedTiles.containsAll(expectedTiles) || !expectedTiles.containsAll(ownedTiles)) {
                return false
            }
        }
        return true
    }

    private fun fillInTiles(tiles: List<Tile>, environment: Environment) {
        for (tile in tiles) {
            environment.addTile(tile)
        }
        for (tile in tiles) {
            val source = if (tile.basicProperties.shape == TileShape.SQUARE) {
                DELTAS_SQUARE
            } else {
                DELTAS_OCTAGON
            }
            for ((delta, direction) in source) {
                val neighborCoord =
                    Coordinate(tile.coordinate.x + delta.first, tile.coordinate.y + delta.second)
                val neighborTile = environment.getTileByCoordinate(neighborCoord)
                if (neighborTile != null) {
                    tile.neighbours[direction] = neighborTile
                }
            }
        }
    }

    /**a*/
    fun parse(environment: Environment): Boolean {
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
            return false
        }

        try {
            val tiles = parseTiles(requireNotNull(instanceJsonValue.requireObject().get("tiles")))
            return runChecksAndFill(tiles, environment)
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

    private fun runChecksAndFill(tiles: List<Tile>, environment: Environment): Boolean {
        if (!MapStuffChecker.preCheck(tiles, environment)) {
            Logger.getInstance().logFileInvalid(path)
            return false
        }
        fillInTiles(tiles, environment)
        if (MapStuffChecker.checkStuff(environment, tileIdToFarmId)) {
            Logger.getInstance().logFileParsedAndValidated(path)
            return true
        } else {
            Logger.getInstance().logFileInvalid(path)
            return false
        }
    }
}
