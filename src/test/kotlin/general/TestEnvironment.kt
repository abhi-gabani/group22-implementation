package general

import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tile
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`

/** this class contains unit tests for the [Environment] class. */
class TestEnvironment {

    private lateinit var environment: Environment

    @BeforeEach
    fun setUp() {
        environment = Environment()
    }

    @Test
    fun `test get tile by coordinate`() {
        //  tests that the [Environment.getTileByCoordinate] method returns the correct tile.
        val coordinate = Coordinate(0, 0)
        val expectedTile = mock(Tile::class.java)
        environment.tiles[coordinate] = expectedTile

        val actualTile = environment.getTileByCoordinate(coordinate)

        assertEquals(expectedTile, actualTile)
    }

    @Test
    fun `test next tick`() {
        // tests that the [Environment.nextTick] method correctly increments the tick.
        val initialTick = environment.tick

        environment.nextTick()
        val nextTick = environment.tick

        assertEquals(initialTick.simulationTick + 1, nextTick.simulationTick)
        assertEquals(initialTick.currentTick + 1, nextTick.currentTick)
        assertEquals(initialTick.currentYearTick + 1, nextTick.currentYearTick)
    }

    @Test
    fun `test get tile by id`() {
        // Given
        val tile1 = mock(Tile::class.java)
        `when`(tile1.id).thenReturn(1)
        val tile2 = mock(Tile::class.java)
        `when`(tile2.id).thenReturn(2)
        environment.tiles[Coordinate(0, 0)] = tile1
        environment.tiles[Coordinate(0, 1)] = tile2

        // When
        val actualTile1 = environment.getTileById(1)
        val actualTile2 = environment.getTileById(2)

        // Then
        assertEquals(tile1, actualTile1)
        assertEquals(tile2, actualTile2)
    }

    /** tests that the [Environment.getAllTiles] method returns all the tiles in the environment.*/
    @Test
    fun `test get all tiles`() {
        val tile1 = mock(Tile::class.java)
        val tile2 = mock(Tile::class.java)
        environment.tiles[Coordinate(0, 0)] = tile1
        environment.tiles[Coordinate(0, 1)] = tile2

        val allTiles = environment.getAllTiles()

        assertEquals(2, allTiles.size)
        assert(allTiles.contains(tile1))
        assert(allTiles.contains(tile2))
    }

    @Test
    fun `test get all plantable tiles`() {
        // tests that the [Environment.getAllPlantableTiles] method returns only the plantable tiles.
        val fieldTile = mock(FieldTile::class.java)
        val plantationTile = mock(PlantationTile::class.java)
        val tile = mock(Tile::class.java)
        environment.tiles[Coordinate(0, 0)] = fieldTile
        environment.tiles[Coordinate(0, 1)] = plantationTile
        environment.tiles[Coordinate(0, 2)] = tile

        val plantableTiles = environment.getAllPlantableTiles()

        assertEquals(2, plantableTiles.size)
        assert(plantableTiles.contains(fieldTile))
        assert(plantableTiles.contains(plantationTile))
    }
}
