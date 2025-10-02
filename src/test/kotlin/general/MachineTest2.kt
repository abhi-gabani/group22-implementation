package general

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileProperties
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.Direction
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.Plant
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Potato
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile
import de.unisaarland.cs.se.selab.tile.TileShape
import de.unisaarland.cs.se.selab.tile.Wheat
import org.mockito.Mockito.spy
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import kotlin.test.Test

class MachineTest2 {
    fun mockField(
        properties: BasicTileProperties,
        possiblePlants: Set<PlantType>,
        initialSoilMoisture: Int
    ): FieldTile {
        return spy(
            FieldTile(
                properties,
                possiblePlants,
                null,
                initialSoilMoisture
            )
        )
    }

    private fun mockPlantation(
        properties: BasicTileProperties,
        plant: Plant,
        initialSoilMoisture: Int
    ): PlantationTile {
        return spy(
            PlantationTile(
                properties,
                plant,
                null,
                initialSoilMoisture
            )
        )
    }

    private fun mockBasicTile(
        properties: BasicTileProperties,
        type: BasicTileType,
        hasShed: Boolean,
    ): BasicTile {
        return spy(
            BasicTile(
                properties,
                type,
                hasShed,
                null
            )
        )
    }

    private fun mockNeighbours(tile: Tile, neighbours: Map<Direction, Tile>) {
        doReturn(neighbours).whenever(tile).neighbours
        doReturn(neighbours.values.toList()).whenever(tile).getNeighboursAsList()
    }

    fun createMap1(): List<Tile> {
        val farmstead1 = mockBasicTile(
            BasicTileProperties(0, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.FARMSTEAD,
            true
        )

        val tile1 = mockField(
            BasicTileProperties(1, Coordinate(0, 0), TileShape.OCTAGON),
            setOf(PlantType.WHEAT),
            100
        )

        val tile2 = mockField(
            BasicTileProperties(2, Coordinate(2, 0), TileShape.OCTAGON),
            setOf(PlantType.WHEAT),
            100
        )

        val tile3 = mockField(
            BasicTileProperties(3, Coordinate(4, 0), TileShape.OCTAGON),
            setOf(PlantType.WHEAT),
            100
        )

        val farmstead2 = mockBasicTile(
            BasicTileProperties(6, Coordinate(5, -1), TileShape.SQUARE),
            BasicTileType.FARMSTEAD,
            true
        )

        // connect all tiles

        val neighboursFarmstead1 = hashMapOf<Direction, Tile>(
            Direction.DEG_135 to tile1
        )

        val neighboursTile1 = hashMapOf<Direction, Tile>(
            Direction.DEG_90 to tile2,
            Direction.DEG_315 to farmstead1
        )

        val neighboursTile2 = hashMapOf<Direction, Tile>(
            Direction.DEG_90 to tile3,
            Direction.DEG_270 to tile1
        )

        val neighboursTile3 = hashMapOf<Direction, Tile>(
            Direction.DEG_270 to tile2,
            Direction.DEG_225 to farmstead2
        )

        val neighboursFarmstead2 = hashMapOf<Direction, Tile>(
            Direction.DEG_315 to tile3
        )

        mockNeighbours(farmstead1, neighboursFarmstead1)
        mockNeighbours(tile1, neighboursTile1)
        mockNeighbours(tile2, neighboursTile2)
        mockNeighbours(tile3, neighboursTile3)
        mockNeighbours(farmstead2, neighboursFarmstead2)

        return listOf(farmstead1, tile1, tile2, tile3, farmstead2)
    }

    fun createMap2(): List<Tile> {
        val farmstead = mockBasicTile(
            BasicTileProperties(0, Coordinate(-1, -1), TileShape.SQUARE),
            BasicTileType.FARMSTEAD,
            true
        )

        val field1 = mockField(
            BasicTileProperties(1, Coordinate(0, 0), TileShape.OCTAGON),
            setOf(PlantType.WHEAT),
            100
        )

        val plantation1 = mockPlantation(
            BasicTileProperties(2, Coordinate(2, 0), TileShape.OCTAGON),
            spy(Potato()),
            100
        )

        val field2 = mockField(
            BasicTileProperties(3, Coordinate(4, 0), TileShape.OCTAGON),
            setOf(PlantType.WHEAT),
            100
        )

        val wheat = mock<Wheat>()
        whenever(wheat.plantType).thenReturn(PlantType.WHEAT)
        doReturn(wheat).`when`(field1).plant

        // connect all tiles

        val neighboursFarmstead = hashMapOf<Direction, Tile>(
            Direction.DEG_135 to field1
        )

        val neighboursField1 = hashMapOf<Direction, Tile>(
            Direction.DEG_90 to plantation1,
            Direction.DEG_315 to farmstead
        )

        val neighboursPlantation1 = hashMapOf<Direction, Tile>(
            Direction.DEG_90 to field2,
            Direction.DEG_270 to field1
        )

        val neighboursField2 = hashMapOf<Direction, Tile>(
            Direction.DEG_270 to plantation1
        )

        mockNeighbours(farmstead, neighboursFarmstead)
        mockNeighbours(field1, neighboursField1)
        mockNeighbours(plantation1, neighboursPlantation1)
        mockNeighbours(field2, neighboursField2)

        return listOf(farmstead, field1, field2, plantation1)
    }

    @Test
    fun `test performAction with simple continuous actions`() {
        // map as specified above

        val tick = Tick(1, 1, 1)
        val farm = mock<Farm>()

        val tiles = createMap1()
        val farmstead1 = tiles[0]
        val targetTile = tiles[1]

        whenever(farm.ownedTiles).thenReturn(tiles.toMutableList())

        val machine = Machine(
            0,
            setOf(ActionType.SOWING, ActionType.HARVESTING),
            setOf(PlantType.WHEAT),
            2,
            farmstead1
        )

        val farmableTiles: MutableList<Tile> = tiles.filterIsInstance<FieldTile>().toMutableList()

        machine.performAction(
            Pair(ActionType.SOWING, 123),
            PlantType.WHEAT,
            Pair(targetTile, farmableTiles),
            farm,
            Pair(tick, 14)
        )

        assert(farmableTiles.isEmpty(), { "Machine should have processed all tiles" })
        assert(machine.location == farmstead1, { "Machine should have returned to farmstead1" })
        assert(machine.totalHarvest == 0L, { "Machine should not have harvested anything" })
    }

    @Test
    fun `tests correct order of continuous actions for irrigation`() {
        val tick = Tick(1, 1, 1)
        val farm = mock<Farm>()

        val tiles = createMap2()
        val farmstead = tiles[0]
        val field1 = tiles[1]
        val field2 = tiles[2]
        val plantation1 = tiles[3]

        whenever(farm.ownedTiles).thenReturn(tiles.toMutableList())

        val machine = Machine(
            0,
            setOf(ActionType.IRRIGATING),
            setOf(PlantType.WHEAT, PlantType.POTATO),
            2,
            farmstead
        )

        val farmableTiles: MutableList<Tile> = tiles.filter { it is FieldTile || it is PlantationTile }.toMutableList()

        machine.performAction(
            Pair(ActionType.IRRIGATING, 123),
            null,
            Pair(field1, farmableTiles),
            farm,
            Pair(tick, 14)
        )

        assert(
            farmableTiles == mutableListOf(field2),
            { "Machine should have irrigated field1 and plantation1 only" }
        )
    }
}
