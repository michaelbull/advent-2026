package com.github.michaelbull.advent2026.day06

import com.github.michaelbull.advent2026.math.Vector2

data class Alignment(
    val origin: Anchor,
    val first: Anchor,
    val second: Anchor,
) {

    fun align(position: Vector2): Vector2 {
        val localToFirst = first.local - origin.local
        val localToSecond = second.local - origin.local
        val localOffset = position - origin.local

        val determinant = (localToFirst cross localToSecond).toInt()
        val firstWeight = (localOffset cross localToSecond).toInt()
        val secondWeight = (localToFirst cross localOffset).toInt()

        val targetToFirst = first.target - origin.target
        val targetToSecond = second.target - origin.target

        val weighted = (targetToFirst * firstWeight) + (targetToSecond * secondWeight)
        val targetOffset = weighted / determinant

        return origin.target + targetOffset
    }
}
