package de.unisaarland.cs.se.selab.tile

/**
 * field tile logic
 */
class FieldTile(
    b: BasicTileProperties,
    val possiblePlants: Set<PlantType>,
    flow: Direction?,
    capacity: Int
) : Tile(
    b,
    airflow = flow,
    capacity = capacity,
    null,

    hasShed = false
) {
    var fallowUntilTick: Tick = Tick(0, 0, 0)

    /**
     * adding 4 ticks to all the fields of tick
     */
    fun settingFallowUntilTick(tick: Tick) {
        val tickChanged = Tick(
            tick.simulationTick + FALLOWTICKS,
            tick.currentTick + FALLOWTICKS,
            (tick.currentYearTick + FALLOWTICKS) % YEAR
        )
        fallowUntilTick = tickChanged
    }

    /**
     * return true if the field is fallow enough and no plant there
     */
    fun canSow(tick: Tick): Boolean {
        return fallowUntilTick.simulationTick <= tick.simulationTick && plant == null
    }

//    fun setFallowUntilTick(tick: Tick, value: Int): Unit {
//        fallowUntilTick = Tick(
//            tick.currentTick + FOUR_TICK,
//            tick.simulationTick + FOUR_TICK,
//            if (tick.currentYearTick == LAST_TICK)
//                FOUR_TICK
//            else
//                tick.currentYearTick + FOUR_TICK
//        )
//    }
}
