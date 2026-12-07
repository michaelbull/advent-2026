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
            instructions = instructionsAfter(target),
        )
    }

    private fun instructionsAfter(target: Color): Map<Color, Int> {
        val count = instructions.getValue(target)

        return if (count == 1) {
            instructions - target
        } else {
            instructions + (target to count - 1)
        }
    }
}
