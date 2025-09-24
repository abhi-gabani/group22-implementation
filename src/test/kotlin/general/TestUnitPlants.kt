package general
//
// import de.unisaarland.cs.se.selab.simulation.Environment
// import de.unisaarland.cs.se.selab.tile.Grape
// import de.unisaarland.cs.se.selab.tile.PlantationTile
// import de.unisaarland.cs.se.selab.tile.Tick
// import org.junit.jupiter.api.BeforeEach
// import org.mockito.Mockito.mock
// import org.mockito.kotlin.whenever
// import kotlin.test.Test
//
// class TestUnitPlants {
//    private lateinit var mockEnvironment: Environment
//    private lateinit var mockTile1: PlantationTile
//    private lateinit var tick: Tick
//
//    @BeforeEach
//    fun setup() {
//       mockEnvironment = mock()
//       mockTile1 = mock()
//      tick = mock()
//
//        whenever(mockEnvironment.getAllTiles()).thenReturn(listOf(mockTile1))
//      whenever(tick.currentTick).thenReturn(1)
//       whenever(tick.currentYearTick).thenReturn(1)
//      whenever(mockEnvironment.tick).thenReturn(tick)
//       whenever(mockTile1.plant).thenReturn(Grape())
//       whenever(mockTile1.moisture).thenReturn(50)
//        whenever(mockTile1.plant?.harvestPerTile).thenReturn(1000000)
//    }
//
//   @Test
//    fun animal_attack_damage() {
//       whenever(mockTile1.plant?.lastAnimalAttack).thenReturn(tick)
//       mockTile1.plant?.applyAnimalAttackDamage(tick)
//    }
// }
