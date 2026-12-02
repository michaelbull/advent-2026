package com.github.michaelbull.advent2026.day02

data class Robot(
    val position: Color,
    val instructions: Map<Color, Int>,
) {

    fun moveFurthest(): Robot? {
        return instructions.keys
            .maxByOrNull(position::distanceTo)
            ?.let(::moveTo)
    }

    private fun moveTo(target: Color): Robot {
        return Robot(
            position = target,
            instructions = instructions.decrement(target),
        )
    }
}

private fun Map<Color, Int>.decrement(color: Color): Map<Color, Int> {
    val count = getValue(color)

    return if (count == 1) {
        this - color
    } else {
        this + (color to count - 1)
    }
}
