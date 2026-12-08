package com.github.michaelbull.advent2026.day08

import com.github.michaelbull.advent2026.Puzzle

object Day08 : Puzzle<Challenge, String>(day = 8) {

    override fun parse(lines: Sequence<String>): Challenge {
        return lines.toChallenge()
    }

    override fun solutions() = listOf(
        ::part1,
        ::part2,
    )

    fun part1(input: Challenge): String {
        return input.password()
    }

    fun part2(input: Challenge): String {
        return input
            .copy(start = input.start + 100_000_000_000_000)
            .password()
    }
}
