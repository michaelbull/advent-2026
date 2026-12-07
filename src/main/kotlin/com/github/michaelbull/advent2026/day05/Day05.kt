package com.github.michaelbull.advent2026.day05

import com.github.michaelbull.advent2026.Puzzle

object Day05 : Puzzle<Microwave, Long>(day = 5) {

    override fun parse(lines: Sequence<String>): Microwave {
        return lines.toMicrowave()
    }

    override fun solutions() = listOf(
        ::part1,
        ::part2,
    )

    fun part1(input: Microwave): Long {
        return input.sumReachableWithin(3)
    }

    fun part2(input: Microwave): Long {
        return input.sumReachableOnDisplay()
    }
}
