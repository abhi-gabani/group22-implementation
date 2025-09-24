package general

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.tile.Apple
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileProperties
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.Direction
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile
import de.unisaarland.cs.se.selab.tile.TileShape
import de.unisaarland.cs.se.selab.tile.Wheat
import kotlin.test.Test

const val EXPECTED_APPLE_HARVEST = 1700000

/** tests machine obv */
class TestMachine {
    /** creates farm with a set of owned tiles and a machine */
    fun createFarm(
        machine: Machine,
        tiles: Set<Tile>
    ): Farm {
        val farm = Farm(1)
        farm.registerOwnedMachine(machine)

        for (tile in tiles) farm.registerOwnedTile(tile)

        return farm
    }

    /** creates a machine that can perform sowing on wheat and is placed on the shed tile */
    fun createMachine(shedTile: Tile, actions: Set<ActionType>, plants: Set<PlantType>): Machine {
        val machine = Machine(1, actions, plants, 7, shedTile)
        machine.latestShed = shedTile

        return machine
    }

    /** creates a shed tile and multiple field tiles including a target tile */
    fun createMap1(): Triple<Tile, Tile, List<Tile>> {
        // create shed tile
        val shedTileProperties = BasicTileProperties(
            2,
            Coordinate(-1, -1),
            TileShape.SQUARE
        )

        val shedTile = Tile(
            shedTileProperties,
            null,
            null,
            null,
            true
        )

        // create field tiles
        val targetTileProperties = BasicTileProperties(
            1,
            Coordinate(0, 0),
            TileShape.OCTAGON
        )

        val targetTile = FieldTile(
            targetTileProperties,
            setOf(PlantType.WHEAT),
            null,
            1000,
        )

        val secondFieldTileProperties = BasicTileProperties(
            3,
            Coordinate(2, 0),
            TileShape.OCTAGON
        )

        val secondFieldTile = FieldTile(
            secondFieldTileProperties,
            setOf(PlantType.WHEAT),
            null,
            1000,
        )

        // link all tiles together
        shedTile.setNeighbours(
            mapOf(
                Pair(Direction.DEG_135, targetTile)
            )
        )

        targetTile.setNeighbours(
            mapOf(
                Pair(Direction.DEG_315, shedTile)
            )
        )

        targetTile.setNeighbours(
            mapOf(
                Pair(Direction.DEG_90, secondFieldTile)
            )
        )

        secondFieldTile.setNeighbours(
            mapOf(
                Pair(Direction.DEG_270, targetTile)
            )
        )

        return Triple(shedTile, targetTile, listOf(targetTile, secondFieldTile))
    }

    /** creates a shed tile and a plantation tile which is the target tile */
    fun createMap2(): Triple<Tile, Tile, List<Tile>> {
        // create shed tile
        val shedTileProperties = BasicTileProperties(
            0,
            Coordinate(-1, -1),
            TileShape.SQUARE
        )

        val shedTile = BasicTile(
            shedTileProperties,
            BasicTileType.FARMSTEAD,
            true,
            null,
        )

        // create plantation tile
        val plantationTileProperties = BasicTileProperties(
            1,
            Coordinate(2, 0),
            TileShape.OCTAGON
        )

        val plantationTile = PlantationTile(
            plantationTileProperties,
            Apple(),
            null,
            1000,
        )

        // link all tiles together
        shedTile.setNeighbours(
            mapOf(Pair(Direction.DEG_135, plantationTile))
        )

        plantationTile.setNeighbours(
            mapOf(Pair(Direction.DEG_315, shedTile))
        )

        return Triple(shedTile, plantationTile, listOf(plantationTile))
    }

    /** creates a shed tile, a village tile, plantation tile and a new shed tile */
    fun createMap3(): Triple<Pair<Tile, Tile>, Tile, List<Tile>> {
        // create shed tile
        val shedTileProperties = BasicTileProperties(
            0,
            Coordinate(-1, -1),
            TileShape.SQUARE
        )

        val shedTile = BasicTile(
            shedTileProperties,
            BasicTileType.FARMSTEAD,
            true,
            null,
        )
        // create village tile the machine cannot traverse back w/ harvest
        val villageTileProperties = BasicTileProperties(
            1,
            Coordinate(2, 0),
            TileShape.OCTAGON
        )

        val villageTile = BasicTile(
            villageTileProperties,
            BasicTileType.VILLAGE,
            false,
            null,
        )

        // create plantation tile which is the target tile as well
        val plantationTileProperties = BasicTileProperties(
            2,
            Coordinate(4, 0),
            TileShape.OCTAGON
        )

        val plantationTile = PlantationTile(
            plantationTileProperties,
            Apple(),
            null,
            1000,
        )

        // creates fallback shed tile
        val fallbackShedProperties = BasicTileProperties(
            3,
            Coordinate(5, -1),
            TileShape.SQUARE
        )

        val fallbackShed = BasicTile(
            fallbackShedProperties,
            BasicTileType.FARMSTEAD,
            true,
            null,
        )

        // link all tiles together
        shedTile.setNeighbours(
            mapOf(Pair(Direction.DEG_135, villageTile))
        )

        villageTile.setNeighbours(
            mapOf(Pair(Direction.DEG_270, shedTile), Pair(Direction.DEG_90, plantationTile))
        )

        plantationTile.setNeighbours(
            mapOf(Pair(Direction.DEG_270, villageTile), Pair(Direction.DEG_45, fallbackShed))
        )

        fallbackShed.setNeighbours(
            mapOf(Pair(Direction.DEG_225, plantationTile))
        )

        return Triple(Pair(shedTile, fallbackShed), plantationTile, listOf(plantationTile))
    }

    /** creates a shed tile, a village tile, plantation tile */
    fun createMap4(): Triple<Tile, Tile, List<Tile>> {
        // create shed tile
        val shedTileProperties = BasicTileProperties(
            0,
            Coordinate(-1, -1),
            TileShape.SQUARE
        )

        val shedTile = BasicTile(
            shedTileProperties,
            BasicTileType.FARMSTEAD,
            true,
            null,
        )

        // create village tile the machine cannot traverse back w/ harvest
        val villageTileProperties = BasicTileProperties(
            1,
            Coordinate(2, 0),
            TileShape.OCTAGON
        )

        val villageTile = BasicTile(
            villageTileProperties,
            BasicTileType.VILLAGE,
            false,
            null,
        )

        // create plantation tile which is the target tile as well
        val plantationTileProperties = BasicTileProperties(
            2,
            Coordinate(4, 0),
            TileShape.OCTAGON
        )

        val plantationTile = PlantationTile(
            plantationTileProperties,
            Apple(),
            null,
            1000,
        )

        // link all tiles together
        shedTile.setNeighbours(
            mapOf(Pair(Direction.DEG_135, villageTile))
        )

        villageTile.setNeighbours(
            mapOf(Pair(Direction.DEG_270, shedTile), Pair(Direction.DEG_90, plantationTile))
        )

        plantationTile.setNeighbours(
            mapOf(Pair(Direction.DEG_270, villageTile))
        )

        return Triple(shedTile, plantationTile, listOf(plantationTile))
    }

    /** asserts that machine single action on target */
    @Test
    fun testPerformAction() {
        val (shedTile, targetTile, fieldTiles) = createMap1()

        val machine = createMachine(shedTile, setOf(ActionType.SOWING), setOf(PlantType.WHEAT))
        val farm = createFarm(machine, (fieldTiles + shedTile).toSet())

        val tick = Tick(
            43,
            43,
            19 // currently in october
        )

        // perform action on target tile
        machine.performAction(
            Pair(ActionType.SOWING, 0),
            PlantType.WHEAT,
            Pair(targetTile, fieldTiles.toMutableList()),
            farm,
            Pair(tick, 14)
        )

        for (tile in fieldTiles) {
            val plant = tile.plant

            assert(plant != null)
            assert(plant is Wheat)
            assert(plant?.lastActionTick[ActionType.SOWING] == tick.currentTick)
        }
    }

    /** asserts that machine moves back to latest shed and unloads */
    @Test
    fun testMoveToShedAndUnload() {
        val (shedTile, targetTile, plantationTiles) = createMap2()

        val machine = createMachine(shedTile, setOf(ActionType.HARVESTING), setOf(PlantType.APPLE))
        val farm = createFarm(machine, (plantationTiles + shedTile).toSet())

        val tick = Tick(
            43,
            43,
            19 // currently in october
        )

        // perform action on target tile
        machine.performAction(
            Pair(ActionType.HARVESTING, null),
            PlantType.APPLE,
            Pair(targetTile, plantationTiles.toMutableList()),
            farm,
            Pair(tick, 14)
        )

        // assert that machine contains new harvest now
        assert(farm.recordedHarvest[PlantType.APPLE] == EXPECTED_APPLE_HARVEST)
        // make sure machine was able to move back to latest shed
        assert(machine.location == shedTile)
    }

    /** asserts that machine finds alternate path to other shed and unloads */
    @Test
    fun testFindAlternatePathToOtherShedAndUnload() {
        val (shedTiles, targetTile, plantationTiles) = createMap3()
        val (shedTile, fallbackShedTile) = shedTiles

        val machine = createMachine(shedTile, setOf(ActionType.HARVESTING), setOf(PlantType.APPLE))
        val farm = createFarm(
            machine,
            (plantationTiles + shedTile + fallbackShedTile).toSet()
        )

        val tick = Tick(
            43,
            43,
            19 // currently in october
        )

        // perform action on target tile
        machine.performAction(
            Pair(ActionType.HARVESTING, null),
            PlantType.APPLE,
            Pair(targetTile, plantationTiles.toMutableList()),
            farm,
            Pair(tick, 14)
        )

        assert(machine.location == fallbackShedTile)
        assert(farm.recordedHarvest[PlantType.APPLE] == EXPECTED_APPLE_HARVEST)
    }

    /** asserts that machine stuck and removed from simulation */
    @Test
    fun testMachineStuckAndRemovedFromSimulation() {
        val (shedTile, targetTile, plantationTiles) = createMap4()

        val machine = createMachine(shedTile, setOf(ActionType.HARVESTING), setOf(PlantType.APPLE))
        val farm = createFarm(
            machine,
            (plantationTiles + shedTile).toSet()
        )

        val tick = Tick(
            43,
            43,
            19 // currently in october
        )

        // perform action on target tile
        machine.performAction(
            Pair(ActionType.HARVESTING, null),
            PlantType.APPLE,
            Pair(targetTile, plantationTiles.toMutableList()),
            farm,
            Pair(tick, 14)
        )

        // assert that machine was removed from farm
        assert(farm.ownedMachines.isEmpty())
        // assert that machines harvest is preserved
        assert(machine.totalHarvest > 0)
    }
}
