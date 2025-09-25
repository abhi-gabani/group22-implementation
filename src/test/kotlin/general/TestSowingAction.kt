package general

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.actions.SowingAction
import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.tile.Plant
import de.unisaarland.cs.se.selab.tile.PlantType
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile
import de.unisaarland.cs.se.selab.tile.Wheat
import org.junit.jupiter.api.Test
import org.mockito.ArgumentCaptor
import org.mockito.Mockito.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import java.io.PrintWriter
import java.io.StringWriter
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class TestSowingAction {
    @Test
    fun `test sowing action`() {
        val sw = StringWriter()
        val pw = PrintWriter(sw, true)
        Logger.getInstance().output = pw

        val machine = mock(Machine::class.java)
        val tile = mock(Tile::class.java)
        val tick = mock(Tick::class.java)

        whenever(tick.currentTick).thenReturn(123)
        whenever(machine.id).thenReturn(1)
        whenever(machine.usageDuration).thenReturn(5)

        SowingAction.execute(machine, PlantType.WHEAT, tile, tick, 1)

        val plantCaptor = ArgumentCaptor.forClass(Plant::class.java)
        verify(tile).plant = plantCaptor.capture()

        val capturedPlant = plantCaptor.value
        assertTrue(capturedPlant is Wheat)
        assertEquals(tick.currentTick, capturedPlant.lastActionTick[ActionType.SOWING])

        val logOutput = sw.toString()
        assertTrue(
            logOutput.contains(
                "Farm Action: Machine 1 performs SOWING on tile 0 for 5 days."
            )
        )
    }
}
