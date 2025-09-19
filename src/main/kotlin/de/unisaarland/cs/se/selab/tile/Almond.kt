package de.unisaarland.cs.se.selab.tile

import de.unisaarland.cs.se.selab.actions.ActionType

class Almond() : PlantationPlant(PlantType.ALMOND) {
    override fun applyHarvestDelayDamage(tick: Tick): Boolean {
        TODO("Not yet implemented")
    }

    override fun isActionRequired(action: ActionType, parentTile: Tile, tick: Tick): Boolean {
        TODO("Not yet implemented")
    }

    override fun reset(tick: Tick) {
        TODO("Not yet implemented")
    }
}