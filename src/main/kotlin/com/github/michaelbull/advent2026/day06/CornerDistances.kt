package com.github.michaelbull.advent2026.day06

import com.github.michaelbull.advent2026.math.Vector2

data class CornerDistances(
    val fromOrigin: Map<Light, Int>,
    val fromAdjacent: Map<Light, Int>,
    val span: Int,
) {

    fun positionOf(light: Light): Vector2 {
        val toOrigin = fromOrigin.getValue(light)
        val toAdjacent = fromAdjacent.getValue(light)

        return Vector2(
            x = (toOrigin - toAdjacent + span) / 2,
            y = (toOrigin + toAdjacent - span) / 2,
        )
    }
}
