package general

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.actions.HarvestingAction
import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Wheat
import org.junit.jupiter.api.BeforeEach
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import org.mockito.kotlin.verify
import kotlin.test.Test

class TestHarvestingAction {

    private lateinit var machine: Machine
    private lateinit var farm: Farm
    private lateinit var tile: FieldTile
    private lateinit var tick: Tick
    private lateinit var wheat: Wheat

    @BeforeEach
    fun setup() {
        machine = mock(Machine::class.java)
        farm = mock(Farm::class.java)
        tile = mock(FieldTile::class.java)
        tick = mock(Tick::class.java)
        wheat = mock(Wheat::class.java)

        `when`(machine.id).thenReturn(1)
        `when`(farm.id).thenReturn(32)
        `when`(machine.availableActions).thenReturn(setOf(ActionType.HARVESTING))
        `when`(machine.availablePlantTypes).thenReturn(setOf(PlantType.WHEAT))
        `when`(machine.usageDuration).thenReturn(4)
        `when`(tile.id).thenReturn(2)
        `when`(tile.plant).thenReturn(wheat)
        `when`(wheat.plantType).thenReturn(PlantType.WHEAT)
        `when`(wheat.harvestPerTile).thenReturn(33_000)

        `when`(tick.currentTick).thenReturn(1)
    }

    @Test
    fun `Harvesting function basic functionality`() {
        HarvestingAction.execute(machine, farm, tile, tick)

        verify(machine).increaseTotalHarvest(33000)
        verify(farm).updateRecordedHarvest(PlantType.WHEAT, 33000)
    }
}
