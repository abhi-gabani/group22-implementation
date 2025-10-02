package general

import de.unisaarland.cs.se.selab.actions.CuttingAction
import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.tile.Apple
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile
import org.junit.jupiter.api.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import java.io.PrintWriter
import java.io.StringWriter
import kotlin.test.assertTrue

class TestCutting {
    @Test
    fun `test cutting action`() {
        val sw = StringWriter()
        val pw = PrintWriter(sw, true)
        Logger.getInstance().output = pw

        val machine = mock<Machine>()
        val tile = mock<Tile>()
        val plant = mock<Apple>()
        val tick = Tick(1, 1, 21)

        whenever(tile.plant).thenReturn(plant)
        whenever(machine.id).thenReturn(1)
        whenever(machine.usageDuration).thenReturn(5)

        CuttingAction.execute(machine, tile, tick)

        verify(plant).cuttingApplied(tick)

        val logOutput = sw.toString()
        assertTrue(
            logOutput.contains(
                "Farm Action: Machine 1 performs CUTTING on tile 0 for 5 days."
            )
        )
    }
}
