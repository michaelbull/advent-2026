package com.github.michaelbull.advent2026.day02

import com.github.michaelbull.advent2026.Puzzle

object Day02 : Puzzle<List<Color>, Int>(day = 2) {

    private val START = Color.RED

    override fun parse(lines: Sequence<String>): List<Color> {
        return lines
            .single()
            .map(Char::toColor)
    }

    override fun solutions() = listOf(
        ::part1,
        ::part2,
    )

    fun part1(input: List<Color>): Int {
        return input
            .asSequence()
            .distanceFrom(START)
    }

    fun part2(input: List<Color>): Int {
        return input
            .furthestRouteFrom(START)
            .distanceFrom(START)
    }
}
