package general

import de.unisaarland.cs.se.selab.actions.HarvestingAction
import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.tile.FieldTile
import de.unisaarland.cs.se.selab.tile.Plant
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile
import org.junit.jupiter.api.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.never
import org.mockito.kotlin.any
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import java.io.PrintWriter
import java.io.StringWriter
import kotlin.test.assertTrue

class TestHarvestingAction {

    @Test
    fun `harvesting on FieldTile clears plant, sets fallow and logs`() {
        // Capture logger output
        val sw = StringWriter()
        val pw = PrintWriter(sw, true)
        Logger.getInstance().output = pw

        // Mocks
        val machine = mock<Machine>()
        val farm = mock<Farm>()
        val tick = mock<Tick>()
        val fieldTile = mock<FieldTile>()
        val plant = mock<Plant>()

        // Stubbing
        whenever(machine.id).thenReturn(7)
        whenever(machine.usageDuration).thenReturn(3)
        whenever(fieldTile.id).thenReturn(21)
        whenever(plant.harvestPerTile).thenReturn(42000)
        whenever(plant.plantType).thenReturn(PlantType.WHEAT)
        whenever(fieldTile.plant).thenReturn(plant)

        // calling the execute method of the Harvesting action
        HarvestingAction.execute(machine, farm, fieldTile, tick)

        // making sure we increase the harvest
        verify(machine).increaseTotalHarvest(42000)

        // farm harvest being updated
        verify(farm).updateRecordedHarvest(PlantType.WHEAT, 42000)

        // For field plant we set them to null and set the fallow tick
        verify(fieldTile).plant = null
        verify(fieldTile).settingFallowUntilTick(tick)

        // Assert: logging — action + harvested lines present
        val logOutput = sw.toString()
        assertTrue(
            logOutput.contains("Farm Action: Machine 7 performs HARVESTING on tile 21 for 3 days."),
            "Missing HARVESTING action log. Got:\n$logOutput"
        )
        // Don’t rely on exact wording of harvested line; check essentials
        assertTrue(
            logOutput.contains("WHEAT") && logOutput.contains("42"),
            "Missing or malformed harvested log (should include plant type and amount). Got:\n$logOutput"
        )
    }

    @Test
    fun `harvesting on non-FieldTile calls harvestApplied and does not clear plant`() {
        val sw = StringWriter()
        val pw = PrintWriter(sw, true)
        Logger.getInstance().output = pw

        // Mocks
        val machine = mock<Machine>()
        val farm = mock<Farm>()
        val tick = mock<Tick>()
        val tile = mock<Tile>()
        val plant = mock<Plant>()

        // Stubbing
        whenever(machine.id).thenReturn(10)
        whenever(machine.usageDuration).thenReturn(5)
        whenever(tile.id).thenReturn(99)
        whenever(plant.harvestPerTile).thenReturn(17)
        whenever(plant.plantType).thenReturn(PlantType.GRAPE)
        whenever(tile.plant).thenReturn(plant)

        // execute of the Harvesting action
        HarvestingAction.execute(machine, farm, tile, tick)

        // making sure machine and farm updated
        verify(machine).increaseTotalHarvest(17)
        verify(farm).updateRecordedHarvest(PlantType.GRAPE, 17)

        // Assert: non-FieldTile branch — call harvestApplied, do NOT clear plant or set fallow
        verify(plant).harvestApplied(tick)
        verify(tile, never()).plant = any()
        // `settingFallowUntilTick` doesn't exist on plain Tile; nothing to verify here

        // Logging assertions
        val logOutput = sw.toString()
        assertTrue(
            logOutput.contains("Farm Action: Machine 10 performs HARVESTING on tile 99 for 5 days."),
            "Missing HARVESTING action log. Got:\n$logOutput"
        )
        assertTrue(
            logOutput.contains("GRAPE") && logOutput.contains("17"),
            "Missing or malformed harvested log (should include plant type and amount). Got:\n$logOutput"
        )
    }
}
