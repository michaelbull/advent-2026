package com.github.michaelbull.advent2026.day03

import com.github.michaelbull.advent2026.Puzzle
import com.github.michaelbull.advent2026.math.Vector2

object Day03 : Puzzle<Forest, Int>(day = 3) {

    override fun parse(lines: Sequence<String>): Forest {
        return lines.toForest()
    }

    override fun solutions() = listOf(
        ::part1,
        ::part2,
    )

    fun part1(input: Forest): Int {
        return input.countSquares(Vector2::isAxisAlignedEdge)
    }

    fun part2(input: Forest): Int {
        return input.countSquares(Vector2::isAnyAngleEdge)
    }
}
