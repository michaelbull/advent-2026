package com.github.michaelbull.advent2026.day07

import com.github.michaelbull.advent2026.day07.Day07.part1
import com.github.michaelbull.advent2026.day07.Day07.part2
import com.github.michaelbull.advent2026.math.Vector2
import kotlin.test.Test
import kotlin.test.assertEquals

class Day07Test {

    @Test
    fun `example 1`() {
        val input = """
            A is at 10606,13707
            B is +17,-161 from A
            C is -91,+60 from D
            E is at 10379,13888
            G is +0,-0 from H
            SHOVEL is between F and C
            F is at 9960,13817
            D is between E and B
        """

        assertEquals(Vector2(x = 10185, y = 13797), Day07.solve(::part1, input))
    }

    @Test
    fun `answer 1`() {
        assertEquals(Vector2(x = 18360, y = 14915), Day07.solve(::part1))
    }

    @Test
    fun `answer 2`() {
        assertEquals(Vector2(x = 16807, y = 12500), Day07.solve(::part2))
    }
}
