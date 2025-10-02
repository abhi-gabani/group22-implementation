package general

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.tile.Apple
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.Oat
import de.unisaarland.cs.se.selab.tile.Plant
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile
import de.unisaarland.cs.se.selab.tile.Wheat
import org.junit.jupiter.api.BeforeEach
import org.mockito.kotlin.any
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.spy
import org.mockito.kotlin.whenever
import kotlin.test.Test
import kotlin.test.assertEquals

class TestFarm {

    private lateinit var farm: Farm
    private lateinit var tile1: FieldTile
    private lateinit var tile2: FieldTile
    private lateinit var tile3: FieldTile
    private lateinit var tile4: PlantationTile
    private lateinit var plant1: Plant
    private lateinit var plant2: Plant
    private lateinit var plant4: Plant
    private lateinit var tick: Tick

    @BeforeEach
    fun setup() {
        tick = Tick(0, 1, 1)
        farm = Farm(0)
        tile1 = mock()
        tile2 = mock()
        tile3 = mock()
        tile4 = mock()
        plant1 = spy(Wheat())
        plant2 = spy(Oat())
        plant4 = spy(Apple())

        whenever(tile1.plant).thenReturn(plant1)
        whenever(tile2.plant).thenReturn(plant2)
        whenever(tile3.plant).thenReturn(null)
        whenever(tile4.plant).thenReturn(plant4)

        farm.registerOwnedTile(tile1)
        farm.registerOwnedTile(tile2)
        farm.registerOwnedTile(tile3)
        farm.registerOwnedTile(tile4)
    }

    @Test
    fun `test get action field tiles`() {
        doReturn(true).`when`(plant1).isActionRequired(any(), any(), any())
        doReturn(true).`when`(plant2).isActionRequired(any(), any(), any())
        doReturn(true).`when`(plant4).isActionRequired(any(), any(), any())
        val allTiles = mutableListOf(tile1, tile2, tile3, tile4)
        val res = farm.getActionFieldTiles(ActionType.HARVESTING, tick, allTiles)
        assertEquals(listOf(tile1, tile2), res.toList())
    }
}
