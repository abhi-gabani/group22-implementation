package general

import de.unisaarland.cs.se.selab.actions.IrrigatingAction
import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.tile.Tile
import org.junit.jupiter.api.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import java.io.PrintWriter
import java.io.StringWriter
import kotlin.test.assertTrue

class TestIrrigationAction {

    @Test
    fun `test irrigating action increases moisture and logs`() {
        // Capture Logger output
        val sw = StringWriter()
        val pw = PrintWriter(sw, true)
        Logger.getInstance().output = pw

        // Mocks
        val machine = mock<Machine>()
        val tile = mock<Tile>()

        // Stubbing
        whenever(machine.id).thenReturn(7)
        whenever(machine.usageDuration).thenReturn(3)
        whenever(tile.id).thenReturn(9)
        whenever(tile.capacity).thenReturn(120)
        whenever(tile.moisture).thenReturn(30)

        // calling the execute method of the action irrigation
        IrrigatingAction.execute(machine, tile)

        // Assert tile moisture increase: diff = 120 - 30 = 90
        verify(tile).increaseMoisture(90)

        // Assert log message
        val logOutput = sw.toString()
        assertTrue(
            logOutput.contains("Farm Action: Machine 7 performs IRRIGATING on tile 9 for 3 days."),
            "Expected irrigating log not found. Got:\n$logOutput"
        )
    }
}
