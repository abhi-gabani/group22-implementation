package general

import de.unisaarland.cs.se.selab.entity.Cloud
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.FieldTile
import org.junit.jupiter.api.BeforeEach
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.lang.reflect.Field
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class TestCloud {
    lateinit var cloud: Cloud
    lateinit var tile1: FieldTile
    lateinit var tile2: FieldTile
    lateinit var village: BasicTile
    lateinit var e: Environment

    @BeforeEach
    fun setup() {
        tile1 = mock()
        tile2 = mock()
        cloud = Cloud(tile1, duration = -1, 7000, 1, 0)
        cloud.location = tile1
        village = mock()
        e = mock()
    }

    @Test
    fun `test cloud rain no dissipate`() {
        whenever(tile1.capacity).thenReturn(1000)
        whenever(tile1.moisture).thenReturn(600)
        whenever(e.clouds).thenReturn(mutableListOf(cloud))
        cloud.rain(e)
        assertEquals(cloud.amount, 6600)
    }

    @Test
    fun `test cloud rain dissipate`() {
        whenever(tile1.capacity).thenReturn(10000)
        whenever(tile1.moisture).thenReturn(0)
        whenever(e.clouds).thenReturn(mutableListOf(cloud))
        cloud.rain(e)
        assertEquals(cloud.amount, 0)
        assertTrue(cloud.isDissipated)
    }

    @Test
    fun `test cloud merge`() {
        val e = Environment()
        whenever(tile1.id).thenReturn(1)
        val otherCloud = Cloud(tile1, 5, 1000, 2, 3)
        e.clouds.add(cloud)
        e.clouds.add(otherCloud)
        cloud.tryMerge(e)
        val newCloud = e.clouds.first()
        assertEquals(newCloud.location, tile1)
        assertEquals(newCloud.amount, 8000)
        assertEquals(newCloud.duration, 5)
    }
}
