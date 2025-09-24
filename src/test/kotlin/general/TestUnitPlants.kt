package general

import de.unisaarland.cs.se.selab.actions.ActionType
import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.Almond
import de.unisaarland.cs.se.selab.tile.Apple
import de.unisaarland.cs.se.selab.tile.Grape
import de.unisaarland.cs.se.selab.tile.Oat
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Wheat
import org.junit.jupiter.api.BeforeEach
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.Test
import kotlin.test.assertEquals

class TestUnitPlants {
    private lateinit var mockEnvironment: Environment
    private lateinit var mockTile1: PlantationTile
    private lateinit var tick: Tick

    @BeforeEach
    fun setup() {
        mockEnvironment = mock()
        mockTile1 = mock()
        tick = mock()

        whenever(mockEnvironment.getAllTiles()).thenReturn(listOf(mockTile1))
        whenever(tick.currentTick).thenReturn(1)
        whenever(tick.currentYearTick).thenReturn(1)
        whenever(mockEnvironment.tick).thenReturn(tick)
    }

    @Test
    fun animal_attack_damage() {
        val grape = Grape()
        grape.harvestPerTile = 1000000
        grape.lastAnimalAttack = tick

        val almond = Almond()
        almond.harvestPerTile = 1000000
        almond.lastAnimalAttack = tick

        val wheat = Wheat()
        wheat.harvestPerTile = 1000000
        wheat.lastAnimalAttack = tick

        val oat = Oat()
        oat.harvestPerTile = 1000000
        oat.lastAnimalAttack = tick

        grape.applyAnimalAttackDamage(tick)
        almond.applyAnimalAttackDamage(tick)
        wheat.applyAnimalAttackDamage(tick)
        oat.applyAnimalAttackDamage(tick)

        assertEquals(500000, grape.harvestPerTile)
        assertEquals(900000, almond.harvestPerTile)
        assertEquals(500000, wheat.harvestPerTile)
        assertEquals(500000, oat.harvestPerTile)
    }

    @Test
    fun mowing_delay_plantation() {
        val apple = Apple()
        apple.mowingWeeks = listOf(1, 3, 4)
        apple.harvestPerTile = 100000
        apple.lastActionTick.clear()
        apple.lastActionTick[ActionType.MOWING] = 4

        val tick1 = mock<Tick>()
        whenever(tick1.currentTick).thenReturn(1)
        apple.applyMowingDelayDamage(tick1)
        assertEquals(apple.harvestPerTile, 90000)

        val tick2 = mock<Tick>()
        whenever(tick2.currentTick).thenReturn(2)
        apple.applyMowingDelayDamage(tick2)
        assertEquals(apple.harvestPerTile, 90000)

        val tick3 = mock<Tick>()
        whenever(tick3.currentTick).thenReturn(3)
        apple.applyMowingDelayDamage(tick3)
        assertEquals(apple.harvestPerTile, 81000)

        val tick4 = mock<Tick>()
        whenever(tick4.currentTick).thenReturn(4)
        apple.applyMowingDelayDamage(tick4)
        assertEquals(apple.harvestPerTile, 81000)
    }
}

