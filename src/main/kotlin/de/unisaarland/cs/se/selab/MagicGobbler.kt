package de.unisaarland.cs.se.selab

/**
 * "What? How did you come up with this??"
 *      - Ciprian
 */
object MagicGobbler {
    private val magic: MutableList<Any> = mutableListOf()

    /**
     * Go figure.
     */
    fun gobble(obj: Any) {
        magic.add(obj)
        magic.clear()
    }
}
