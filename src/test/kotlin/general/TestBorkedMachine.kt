package general

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.incident.BasicIncidentProperties
import de.unisaarland.cs.se.selab.incident.BrokenMachineIncident
import de.unisaarland.cs.se.selab.logger.Logger
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Tick
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.never
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`
import java.io.PrintWriter
import java.io.StringWriter
import kotlin.test.assertTrue

class TestBorkedMachine {
    private lateinit var machine: Machine
    private lateinit var farm: Farm
    private lateinit var env: Environment
    private lateinit var tile: BasicTile
    private lateinit var tick: Tick

    @BeforeEach
    fun setup() {
        machine = mock(Machine::class.java)
        farm = mock(Farm::class.java)
        env = mock(Environment::class.java)
        tile = mock(BasicTile::class.java)
        tick = mock(Tick::class.java)

        `when`(machine.location).thenReturn(tile)
        `when`(tile.id).thenReturn(42)
        `when`(tile.type).thenReturn(BasicTileType.FARMSTEAD)
        `when`(env.tick).thenReturn(tick)
    }

    @Test
    fun `machine removed and incident logged at start`() {
        val p = BasicIncidentProperties(id = 1, tick = 5, duration = 3, location = null, radius = null)
        val incident = BrokenMachineIncident(p, machine, farm)

        `when`(tick.simulationTick).thenReturn(5)

        val sw = StringWriter()
        val pw = PrintWriter(sw, true)
        Logger.getInstance().output = pw

        incident.tick(env)

        verify(farm).unregisterOwnedMachine(machine)

        val logOutput = sw.toString()
        assertTrue(logOutput.contains("BROKEN_MACHINE"))
        assertTrue(logOutput.contains("1"))
        assertTrue(logOutput.contains("42"))
    }

    @Test
    fun `machine re-registered and incident removed after duration`() {
        val p = BasicIncidentProperties(id = 2, tick = 5, duration = 3, location = null, radius = null)
        val incident = BrokenMachineIncident(p, machine, farm)

        `when`(tick.simulationTick).thenReturn(8)

        incident.tick(env)

        verify(farm).registerOwnedMachine(machine)
        verify(env).removeIncident(incident)
    }

    @Test
    fun `incident removed immediately when duration is minus one`() {
        val p = BasicIncidentProperties(id = 3, tick = 5, duration = -1, location = null, radius = null)
        val incident = BrokenMachineIncident(p, machine, farm)

        `when`(tick.simulationTick).thenReturn(5)

        incident.tick(env)

        verify(env).removeIncident(incident)
        verify(farm).unregisterOwnedMachine(machine)
    }

    @Test
    fun `incident removed if tile is village at end`() {
        val p = BasicIncidentProperties(id = 4, tick = 5, duration = 2, location = null, radius = null)
        val incident = BrokenMachineIncident(p, machine, farm)

        `when`(tick.simulationTick).thenReturn(7)
        `when`(tile.type).thenReturn(BasicTileType.VILLAGE)

        incident.tick(env)

        verify(env).removeIncident(incident)
        verify(farm, never()).registerOwnedMachine(machine)
    }
}
