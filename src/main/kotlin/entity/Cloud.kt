package net.iczelia.entity

import net.iczelia.simulation.Environment
import net.iczelia.tile.Tile
import javax.xml.stream.Location
import kotlin.time.Duration

class Cloud (val id: Int?,
             var location: Tile,
             var duration: Int,
             var amount: Int,
){
    companion object{
        private val maxId: Int = 0
    }
    var isDissipated: Boolean = false

    // TODO: Not all the methods are written

    fun tick(e: Environment){}      //TODO

}