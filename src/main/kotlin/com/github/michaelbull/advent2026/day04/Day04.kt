package com.github.michaelbull.advent2026.day04

import com.github.michaelbull.advent2026.Puzzle

object Day04 : Puzzle<Sequence<Barcode>, Int>(day = 4) {

    override fun parse(lines: Sequence<String>): Sequence<Barcode> {
        return lines
    }

    override fun solutions() = listOf(
        ::part1,
        ::part2,
    )

    fun part1(input: Sequence<Barcode>): Int {
        return input.sumOf(Barcode::fewestInstructions)
    }

    fun part2(input: Sequence<Barcode>): Int {
        return input
            .joinToString(separator = "")
            .fewestInstructions()
    }
}
