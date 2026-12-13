package com.github.michaelbull.advent2026.day12

import com.github.michaelbull.advent2026.Puzzle
import com.github.michaelbull.advent2026.math.Direction
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking

object Day12 : Puzzle<Schematic, Long>(day = 12) {

    override fun parse(lines: Sequence<String>): Schematic {
        return lines.toSchematic()
    }

    override fun solutions() = listOf(
        ::part1,
    )

    fun part1(input: Schematic) = runBlocking(Dispatchers.Default) {
        val workshop = input['T']
        val layouts = input.expand(expansions = 8)

        workshop.deployRecursive(layouts).fewestSteps(
            from = Direction.WEST,
            to = Direction.EAST,
        )
    }
}
