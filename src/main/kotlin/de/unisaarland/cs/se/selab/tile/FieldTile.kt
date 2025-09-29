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
    var fallowUntilTick: Tick = Tick(-1, -1, -1)

    /**
     * adding 4 ticks to all the fields of tick
     */
    fun settingFallowUntilTick(tick: Tick) {
        val simulationTick = tick.simulationTick + FALLOWTICKS
        val currentTick = tick.currentTick + FALLOWTICKS
        val currentYearTick: Int
        if (tick.currentYearTick + FALLOWTICKS > YEAR) {
            currentYearTick = tick.currentYearTick + FALLOWTICKS - YEAR
        } else {
            currentYearTick = tick.currentYearTick + FALLOWTICKS
        }

        val tickChanged = Tick(
            simulationTick,
            currentTick,
            currentYearTick
        )
        fallowUntilTick = tickChanged
    }

    /**
     * return true if the field is fallow enough and no plant there
     */
    fun canSow(tick: Tick): Boolean {
        return fallowUntilTick.simulationTick < tick.simulationTick && plant == null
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
