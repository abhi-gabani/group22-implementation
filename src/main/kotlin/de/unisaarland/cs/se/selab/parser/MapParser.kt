package de.unisaarland.cs.se.selab.parser

import de.unisaarland.cs.se.selab.simulation.Environment
import de.unisaarland.cs.se.selab.tile.Coordinate
import de.unisaarland.cs.se.selab.tile.Tile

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