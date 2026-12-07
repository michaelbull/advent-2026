package com.github.michaelbull.advent2026.day06

import com.github.michaelbull.advent2026.Puzzle
import com.github.michaelbull.advent2026.math.Vector2

object Day06 : Puzzle<Lighting, Any>(day = 6) {

    override fun parse(lines: Sequence<String>): Lighting {
        return lines.toLighting()
    }

    override fun solutions() = listOf(
        ::part1,
        ::part2,
    )

    fun part1(input: Lighting): Int {
        return input.middle()
    }

    fun part2(input: Lighting): Vector2 {
        val anchors = mapOf(
            1 to Vector2(x = 47, y = 30),
            2 to Vector2(x = 29, y = 59),
            3 to Vector2(x = 56, y = 35),
        )

        return input.position(2026, anchors)
    }
}
