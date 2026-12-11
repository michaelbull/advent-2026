package com.github.michaelbull.advent2026.day11

import com.github.michaelbull.advent2026.day11.Day11.part1
import com.github.michaelbull.advent2026.day11.Day11.part2
import kotlin.test.Test
import kotlin.test.assertEquals

class Day11Test {

    @Test
    fun `example 1`() {
        val input = """
            acc = acc + 48 if acc < 460
            acc = 1538 - acc
            acc = 2109 - acc if acc > 1055
            acc = acc + 513
            acc = acc + -8 if acc > 1554
            acc = 3937 - acc
            acc = 4773 - acc if acc > 2385
            acc = acc + 1 if acc > 2380
            acc = 4765 - acc if acc < 2382
            acc = acc + -1 if acc < 2384
            acc = 4769 - acc if acc < 2385
            acc = acc + -359
        """

        assertEquals(3545, Day11.solve(::part1, input))
    }

    @Test
    fun `example 2`() {
        val input = """
            acc = acc + 48 if acc < 460
            acc = 1538 - acc
            acc = 2109 - acc if acc > 1055
            acc = acc + 513
            acc = acc + -8 if acc > 1554
            acc = 3937 - acc
            acc = 4773 - acc if acc > 2385
            acc = acc + 1 if acc > 2380
            acc = 4765 - acc if acc < 2382
            acc = acc + -1 if acc < 2384
            acc = 4769 - acc if acc < 2385
            acc = acc + -359
        """

        assertEquals(40, Day11.solve(::part2, input))
    }

    @Test
    fun `answer 1`() {
        assertEquals(146879098, Day11.solve(::part1))
    }

    @Test
    fun `answer 2`() {
        assertEquals(142334843696220, Day11.solve(::part2))
    }
}
