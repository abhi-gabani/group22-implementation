package net.iczelia.tile

import net.iczelia.entity.ActionType

class Grape(): PlantationPlant(PlantType.GRAPE) {
    override fun applyPollinationBonus(tick: Tick) {}


}