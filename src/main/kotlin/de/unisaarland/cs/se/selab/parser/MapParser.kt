package de.unisaarland.cs.se.selab.parser

import com.github.erosb.jsonsKema.FormatValidationPolicy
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
        farm: Int?,
        flow: Direction?,
        capacity: Int,
        plant: IJsonString?,
        possiblePlants: List<IJsonString>,
        shed: Boolean
    ): Tile {
        val farmOwnedFields = listOf("PLANTATION", "FIELD", "FARMSTEAD")
        if (category.value in farmOwnedFields && farm != null) {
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

    private fun fillInTiles(tiles: List<Tile>, environment: Environment) {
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

    private fun checkVillageForest(environment: Environment): Boolean {
        // No village neighbours a forest
        val villages = environment.getAllTiles().filter { it is BasicTile }.filter {
            (it as BasicTile).type == BasicTileType.VILLAGE
        }
        villages.forEach { village ->
            village.neighbours.values.forEach { neighbor ->
                if (neighbor is BasicTile && neighbor.type == BasicTileType.FOREST) {
                    return false
                }
            }
        }
        return true
    }

    private fun validateFarmstead(tile: BasicTile): Boolean {
        if (tile.basicProperties.shape != TileShape.SQUARE) {
            return false
        }
        tile.neighbours.values.forEach { neighbor ->
            if (neighbor is BasicTile) {
                if (neighbor.type == BasicTileType.FARMSTEAD || neighbor.type == BasicTileType.MEADOW) {
                    return false
                }
            }
        }
        return true
    }

    private fun checkFarmsteads(environment: Environment): Boolean {
        // Tile must be square and adjoin anything but farmstead and meadow
        val farmsteads = environment.getAllTiles().filter { it is BasicTile }.filter {
            (it as BasicTile).type == BasicTileType.FARMSTEAD
        }
        farmsteads.forEach { farmstead ->
            if (!validateFarmstead(farmstead as BasicTile)) {
                return false
            }
        }
        // ensure that each farmstead is owned by only one farm
        val alreadyOwnedFarmsteads = mutableSetOf<Int>()
        environment.farms.forEach { farm ->
            val ownedFarmsteads = farm.ownedTiles.filter { it is BasicTile && it.type == BasicTileType.FARMSTEAD }
            ownedFarmsteads.forEach { farmstead ->
                if (alreadyOwnedFarmsteads.contains(farmstead.basicProperties.id)) {
                    return false
                } else {
                    alreadyOwnedFarmsteads.add(farmstead.basicProperties.id)
                }
            }
        }
        return true
    }

    private fun checkFields(environment: Environment): Boolean {
        // always octagonal
        val fields = environment.getAllTiles().filter { it is FieldTile }
        fields.forEach { field ->
            if (field.basicProperties.shape != TileShape.OCTAGON) {
                return false
            }
        }
        // and owned by exactly one farm
        val alreadyOwnedFields = mutableSetOf<Int>()
        environment.farms.forEach { farm ->
            val ownedFields = farm.ownedTiles.filter { it is FieldTile }
            ownedFields.forEach { field ->
                if (alreadyOwnedFields.contains(field.basicProperties.id)) {
                    return false
                } else {
                    alreadyOwnedFields.add(field.basicProperties.id)
                }
            }
        }
        return true
    }

    private fun checkMeadow(meadow: BasicTile): Boolean {
        if (meadow.basicProperties.shape != TileShape.SQUARE) {
            return false
        }
        meadow.neighbours.values.forEach { neighbor ->
            if (neighbor is BasicTile) {
                if (neighbor.type == BasicTileType.FARMSTEAD || neighbor.type == BasicTileType.MEADOW) {
                    return false
                }
            }
        }
        return true
    }

    private fun checkMeadows(environment: Environment): Boolean {
        // always square and Adjoining tiles can be any but FARMSTEAD
        // or MEADOW tiles.
        val meadows = environment.getAllTiles().filter { it is BasicTile }.filter {
            (it as BasicTile).type == BasicTileType.MEADOW
        }
        meadows.forEach { meadow ->
            if (!checkMeadow(meadow as BasicTile)) {
                return false
            }
        }
        return true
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
            for (tile in tiles) {
                environment.addTile(tile)
            }
            fillInTiles(tiles, environment)
            var properties = checkVillageForest(environment) && checkFarmsteads(environment)
            properties = properties && checkFields(environment) && checkMeadows(environment)
            if (properties) {
                Logger.getInstance().logFileParsedAndValidated(path)
                return true
            } else {
                Logger.getInstance().logFileInvalid(path)
                return false
            }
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
