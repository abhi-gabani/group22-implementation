package de.unisaarland.cs.se.selab.tile

enum class Month(val firstTick: Int, val secondTick: Int, val sunlightHours: Int) {
    JANUARY(1, 2, 98),
    FEBRUARY(3, 4, 112),
    MARCH(5, 6, 126),
    APRIL(7, 8, 140),
    MAY(9, 10, 168),
    JUNE(11, 12, 168),
    JULY(13, 14, 168),
    AUGUST(15, 16, 154),
    SEPTEMBER(17, 18, 126),
    OCTOBER(19, 20, 112),
    NOVEMBER(21, 22, 98),
    DECEMBER(23, 24, 84);

    companion object {
        fun fromTick(t: Tick): Month {
            return entries.first { t.currentYearTick == it.firstTick || t.currentYearTick == it.secondTick }
        }
    }
}