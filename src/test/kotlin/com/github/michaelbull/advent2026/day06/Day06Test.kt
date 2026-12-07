package com.github.michaelbull.advent2026.day06

import com.github.michaelbull.advent2026.day06.Day06.part1
import com.github.michaelbull.advent2026.day06.Day06.part2
import com.github.michaelbull.advent2026.math.Vector2
import kotlin.test.Test
import kotlin.test.assertEquals

class Day06Test {

    @Test
    fun `example 1`() {
        val input = """
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
        """

        assertEquals(6, Day06.solve(::part1, input))
    }

    @Test
    fun `example 2`() {
        val input = """
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
        """

        val anchors = mapOf(
            1 to Vector2(x = 11, y = 20),
            2 to Vector2(x = 10, y = 22),
            3 to Vector2(x = 12, y = 20),
        )

        assertEquals(Vector2(x = 12, y = 22), Day06.parse(input).position(7, anchors))
    }

    @Test
    fun `answer 1`() {
        assertEquals(596, Day06.solve(::part1))
    }

    @Test
    fun `answer 2`() {
        assertEquals(Vector2(x = 46, y = 58), Day06.solve(::part2))
    }
}
