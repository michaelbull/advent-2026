package com.github.michaelbull.advent2026.day07

import com.github.michaelbull.advent2026.Puzzle
import com.github.michaelbull.advent2026.math.Vector2

object Day07 : Puzzle<Document, Vector2>(day = 7) {

    override fun parse(lines: Sequence<String>): Document {
        return lines.toDocument()
    }

    override fun solutions() = listOf(
        ::part1,
        ::part2,
    )

    fun part1(input: Document): Vector2 {
        return input.positionOf("SHOVEL")
    }

    fun part2(input: Document): Vector2 {
        return input.positionOf("X")
    }
}
