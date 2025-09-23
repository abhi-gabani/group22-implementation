package de.unisaarland.cs.se.selab.tile

const val JANSUNLIGHT = 98
const val FEBSUNLIGHT = 112
const val MARSUNLIGHT = 126
const val APRSUNLIGHT = 140
const val MAYSUNLIGHT = 168
const val JUNSUNLIGHT = 168
const val JULSUNLIGHT = 168
const val AUGSUNLIGHT = 154
const val SEPSUNLIGHT = 126
const val OCTSUNLIGHT = 112
const val NOVSUNLIGHT = 98
const val DECSUNLIGHT = 84

const val JAN1 = 1
const val JAN2 = 2
const val FEB1 = 3
const val FEB2 = 4
const val MAR1 = 5
const val MAR2 = 6
const val APR1 = 7
const val APR2 = 8
const val MAY1 = 9
const val MAY2 = 10
const val JUN1 = 11
const val JUN2 = 12
const val JUL1 = 13
const val JUL2 = 14
const val AUG1 = 15
const val AUG2 = 16
const val SEP1 = 17
const val SEP2 = 18
const val OCT1 = 19
const val OCT2 = 20
const val NOV1 = 21
const val NOV2 = 22
const val DEC1 = 23
const val DEC2 = 24

/**a*/
enum class Month(val firstTick: Int, val secondTick: Int, val sunlightHours: Int) {
    JANUARY(JAN1, JAN2, JANSUNLIGHT),
    FEBRUARY(FEB1, FEB2, FEBSUNLIGHT),
    MARCH(MAR1, MAR2, MARSUNLIGHT),
    APRIL(APR1, APR2, APRSUNLIGHT),
    MAY(MAY1, MAY2, MAYSUNLIGHT),
    JUNE(JUN1, JUN2, JUNSUNLIGHT),
    JULY(JUL1, JUL2, JULSUNLIGHT),
    AUGUST(AUG1, AUG2, AUGSUNLIGHT),
    SEPTEMBER(SEP1, SEP2, SEPSUNLIGHT),
    OCTOBER(OCT1, OCT2, OCTSUNLIGHT),
    NOVEMBER(NOV1, NOV2, NOVSUNLIGHT),
    DECEMBER(DEC1, DEC2, DECSUNLIGHT);

    /**
     * static function to get the Month by passing a tick
     */
    companion object {
        /**a*/
        fun fromTick(t: Tick): Month {
            return entries.first { t.currentYearTick == it.firstTick || t.currentYearTick == it.secondTick }
        }
    }
}
