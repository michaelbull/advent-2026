package com.github.michaelbull.advent2026.day10

import com.github.michaelbull.advent2026.Puzzle

object Day10 : Puzzle<Sequence<Region>, Long>(day = 10) {

    override fun parse(lines: Sequence<String>): Sequence<Region> {
        return lines.toRegions()
    }

    override fun solutions() = listOf(
        ::part1,
        ::part2,
    )

    fun part1(input: Sequence<Region>): Long {
        return input
            .map(Region::fewestInstructions)
            .product()
    }

    fun part2(input: Sequence<Region>): Long {
        return input
            .map(Region::fewestBroadcasts)
            .product()
    }

    private fun Sequence<Int>.product(): Long {
        return fold(1L) { product, value -> product * value }
    }
}
