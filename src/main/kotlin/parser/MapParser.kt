package net.iczelia.parser

import net.iczelia.simulation.Environment
import net.iczelia.tile.Coordinate
import net.iczelia.tile.Tile

class MapParser  (
    private val path: String
){
        val tileIdToFarmId = mutableMapOf<Int, Int>()

        private fun parseTiles(json: JSONObject, environment: Environment) : List<Tile> {
            TODO()
        }

        private fun parseTile(json: JSONObject, environment: Environment) : Tile {
            TODO()
        }

        fun fixUpFarms(json: JSONObject, environment: Environment) : Unit {

        }

        fun parse(environment: Environment) {

        }

}