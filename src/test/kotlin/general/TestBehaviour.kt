package general

import de.unisaarland.cs.se.selab.entity.Machine
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.simulation.Farm
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileType
import de.unisaarland.cs.se.selab.tile.Tick
import org.junit.jupiter.api.BeforeEach
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import kotlin.test.Test

class TestBehaviour {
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
        `when`(tile.type).thenReturn(BasicTileType.ROAD)
        `when`(env.tick).thenReturn(tick)
    }

    @Test
    fun testTwoShed() {
        assert(true)
    }
}
