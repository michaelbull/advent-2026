package com.github.michaelbull.advent2026.day01

import com.github.michaelbull.advent2026.Puzzle
import com.github.michaelbull.advent2026.math.leastCommon
import com.github.michaelbull.advent2026.math.mostCommon

object Day01 : Puzzle<Sequence<Int>, Int>(day = 1) {

    private const val TYPE_COUNT = 3

    override fun parse(lines: Sequence<String>): Sequence<Int> {
        return lines.map(String::toInt)
    }

    override fun solutions() = listOf(
        ::part1,
        ::part2,
    )

    fun part1(input: Sequence<Int>): Int {
        return input
            .mostCommon(TYPE_COUNT)
            .product()
    }

    fun part2(input: Sequence<Int>): Int {
        return input
            .leastCommon(TYPE_COUNT)
            .product()
    }

    private fun List<Int>.product(): Int {
        return reduce(Int::times)
    }
}
