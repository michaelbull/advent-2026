package com.github.michaelbull.advent2026

import com.github.michaelbull.advent2026.day01.Day01
import com.github.michaelbull.advent2026.day02.Day02
import com.github.michaelbull.advent2026.day03.Day03
import com.github.michaelbull.advent2026.day04.Day04
import com.github.michaelbull.advent2026.day05.Day05
import com.github.michaelbull.advent2026.day06.Day06
import com.github.michaelbull.advent2026.day07.Day07
import com.github.michaelbull.advent2026.day08.Day08
import com.github.michaelbull.advent2026.day09.Day09
import com.github.michaelbull.advent2026.day10.Day10
import com.github.michaelbull.advent2026.day11.Day11
import com.github.michaelbull.advent2026.day12.Day12
import kotlin.time.measureTimedValue

fun main() {
    val puzzles = listOf(
        Day01,
        Day02,
        Day03,
        Day04,
        Day05,
        Day06,
        Day07,
        Day08,
        Day09,
        Day10,
        Day11,
        Day12,
    )

    for (puzzle in puzzles) {
        puzzle.solve()
    }
}

private fun <T : Any, V : Any> Puzzle<T, V>.solve() {
    println("")
    println("Day $day:")

    for ((val index, val solution = value) in solutions().withIndex()) {
        (val answer = value, val duration) = measureTimedValue { solve(solution) }
        println("  part ${index + 1}:")
        println("    duration: $duration")
        println("    answer:   $answer")
    }
}
