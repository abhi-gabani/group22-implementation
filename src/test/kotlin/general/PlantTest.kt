package general

import de.unisaarland.cs.se.selab.tile.Almond
import de.unisaarland.cs.se.selab.tile.BasicTile
import de.unisaarland.cs.se.selab.tile.BasicTileProperties
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.PlantationTile
import de.unisaarland.cs.se.selab.tile.Tick
import de.unisaarland.cs.se.selab.tile.Tile
import de.unisaarland.cs.se.selab.tile.TileShape
import kotlin.test.Test
import de.unisaarland.cs.se.selab.tile.Month



const val NOVEMBER = 22


class PlantTest {
    @Test
    fun test1() {
        val tick = Tick(1, 22, 22)
        val almond = Almond()
        val tile = PlantationTile(BasicTileProperties(0, Coordinate(0,0), TileShape.OCTAGON),2000, almond)
        tile.resetSunlight(Month.NOVEMBER)
        tile.moisture = 2000
        almond.cuttingApplied(tick)
        almond.updateHarvestEstimate(tile, tick)
        assert(almond.harvestPerTile == 800000.toLong())
    }

}