package de.unisaarland.cs.se.selab

object MagicGobbler {
    private val magic: MutableList<Any> = mutableListOf()
    fun gobble(obj: Any) {
        magic.add(obj)
        magic.clear()
    }
}
