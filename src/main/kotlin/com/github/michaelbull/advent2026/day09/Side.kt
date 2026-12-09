package com.github.michaelbull.advent2026.day09

import com.github.michaelbull.advent2026.math.Vector2
import java.util.EnumSet

enum class Side(val offset: Vector2) {
    TOP(Vector2(x = 0, y = -1)),
    RIGHT(Vector2(x = 1, y = 0)),
    BOTTOM(Vector2(x = 0, y = 1)),
    LEFT(Vector2(x = -1, y = 0));

    val opposite: Side
        get() = entries[(ordinal + 2) % entries.size]

    companion object {
        fun none(): MutableSet<Side> {
            return EnumSet.noneOf(Side::class.java)
        }
    }
}
