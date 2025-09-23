package de.unisaarland.cs.se.selab

/**a*/
object MagicGobbler {
    private val magic: MutableList<Any> = mutableListOf()

    /**a*/
    fun gobble(obj: Any) {
        magic.add(obj)
        magic.clear()
    }
}
