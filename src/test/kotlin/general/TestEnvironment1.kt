package general

import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.Tick
import kotlin.test.Test
import kotlin.test.assertEquals

class TestEnvironment {
    @Test
    fun testnextTick() {
        val e = Environment()
        e.nextTick()
        assertEquals(Tick(1, 1, 1), e.tick, "basic function faulty")
    }

    @Test
    fun testnextTick2() {
        val e = Environment()
        e.tick = Tick(2, 3, 24)
        e.nextTick()
        assertEquals(Tick(3, 4, 1), e.tick, "Problem changing yearTick 24 -> 1")
    }-m
}
