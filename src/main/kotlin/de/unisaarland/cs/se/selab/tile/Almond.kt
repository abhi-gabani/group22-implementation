package net.iczelia.tile

import net.iczelia.actions.ActionType

class Almond(): PlantationPlant(PlantType.ALMOND) {
    override fun applyHarvestDelayDamage(tick: Tick) {
        TODO("Not yet implemented")
    }

    override fun isActionRequired(action: ActionType, tick: Tick): Boolean {
        TODO("Not yet implemented")
    }

    override fun isActionDelayed(action: ActionType, tick: Tick) {
        TODO("Not yet implemented")
    }

    override fun reset(tick: Tick) {
        TODO("Not yet implemented")
    }
}