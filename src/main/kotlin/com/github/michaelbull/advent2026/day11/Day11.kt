package com.github.michaelbull.advent2026.day11

import com.github.michaelbull.advent2026.Puzzle

object Day11 : Puzzle<Sequence<Instruction>, Long>(day = 11) {

    override fun parse(lines: Sequence<String>): Sequence<Instruction> {
        return lines.map(String::toInstruction)
    }

    override fun solutions() = listOf(
        ::part1,
        ::part2,
    )

    fun part1(input: Sequence<Instruction>): Long {
        val item = 2026L

        return input.fold(item) { acc, instruction ->
            instruction.execute(acc)
        }
    }

    fun part2(input: Sequence<Instruction>): Long {
        val item = 2026L

        val instructions = input.toList()
        val bound = item + instructions.sumOf { instruction -> instruction.operation.reach }
        val start = Distribution(listOf(Segment(range = -bound..bound, inputs = 1)))

        return instructions
            .fold(start, Distribution::after)
            .inputsReaching(item)
    }
}
