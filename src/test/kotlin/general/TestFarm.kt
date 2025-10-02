package general

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.simulation.SowingPlan
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.Tile
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.Mockito.mock

/** Unit tests for the farm */
class TestFarm {
    private lateinit var farm: Farm

    @BeforeEach
    fun setUp() {
        farm = Farm(1)
    }

    @Test
    fun `test register and unregister owned machine`() {
        val machine = mock(Machine::class.java)
        farm.registerOwnedMachine(machine)

        // asser t that only one machine was added and its the mocked one
        // as well as that after unregistering the farm does not contain any machine anymore
        assertEquals(1, farm.ownedMachines.size)
        assertEquals(machine, farm.ownedMachines[0])

        farm.unregisterOwnedMachine(machine)
        assertEquals(0, farm.ownedMachines.size)
    }

    @Test
    fun `test register owned tile`() {
        val tile = mock(Tile::class.java)
        farm.registerOwnedTile(tile)

        // assert that exactly the given tile was added
        assertEquals(1, farm.ownedTiles.size)
        assertEquals(tile, farm.ownedTiles[0])
    }

    @Test
    fun `test add sowing plan`() {
        val sowingPlan = mock(SowingPlan::class.java)
        farm.addSowingPlan(sowingPlan)

        // same for sowing plan
        assertEquals(1, farm.consideredSowingPlans.size)
        assertEquals(sowingPlan, farm.consideredSowingPlans[0])
    }

    @Test
    fun `test update recorded harvest`() {
        farm.updateRecordedHarvest(PlantType.WHEAT, 100)
        // assert that updating the farms harvest works
        assertEquals(100, farm.recordedHarvest[PlantType.WHEAT])
        farm.updateRecordedHarvest(PlantType.WHEAT, 50)
        assertEquals(150, farm.recordedHarvest[PlantType.WHEAT])
    }
}
