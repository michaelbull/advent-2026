package com.github.michaelbull.advent2026.day09

import com.github.michaelbull.advent2026.Puzzle

object Day09 : Puzzle<Mainboard, Long>(day = 9) {

    override fun parse(lines: Sequence<String>): Mainboard {
        return lines.toMainboard()
    }

    override fun solutions() = listOf(
        ::part1,
        ::part2,
    )

    fun part1(input: Mainboard): Long {
        return input.deduce().printTime()
    }

    fun part2(input: Mainboard): Long {
        return input.repair().printTime()
    }
}
