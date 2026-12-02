package com.github.michaelbull.advent2026.day01

import com.github.michaelbull.advent2026.day01.Day01.part1
import com.github.michaelbull.advent2026.day01.Day01.part2
import kotlin.test.Test
import kotlin.test.assertEquals

class Day01Test {

    @Test
    fun `example 1`() {
        val input = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
        """

        assertEquals(186276, Day01.solve(::part1, input))
    }

    @Test
    fun `example 2`() {
        val input = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
        """

        assertEquals(193050, Day01.solve(::part2, input))
    }

    @Test
    fun `answer 1`() {
        assertEquals(71020800, Day01.solve(::part1))
    }

    @Test
    fun `answer 2`() {
        assertEquals(31507434, Day01.solve(::part2))
    }
}
