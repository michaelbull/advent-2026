package com.github.michaelbull.advent2026.day08

import com.github.michaelbull.advent2026.day08.Day08.part1
import com.github.michaelbull.advent2026.day08.Day08.part2
import kotlin.test.Test
import kotlin.test.assertEquals

class Day08Test {

    @Test
    fun `example 1`() {
        val input = """
            Seed: abcde
            Password start: 60
            Password length: 8
        """

        assertEquals("dceacbed", Day08.solve(::part1, input))
    }

    @Test
    fun `example 2`() {
        val input = """
            Seed: abcde
            Password start: 60
            Password length: 8
        """

        assertEquals("edebcaac", Day08.solve(::part2, input))
    }

    @Test
    fun `answer 1`() {
        assertEquals("dqgcpfcbfqgcbvdq", Day08.solve(::part1))
    }

    @Test
    fun `answer 2`() {
        assertEquals("pfvdqgbcpfvdqqfb", Day08.solve(::part2))
    }
}
