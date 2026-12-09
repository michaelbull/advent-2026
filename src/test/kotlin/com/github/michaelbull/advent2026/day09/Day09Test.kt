package com.github.michaelbull.advent2026.day09

import com.github.michaelbull.advent2026.day09.Day09.part1
import com.github.michaelbull.advent2026.day09.Day09.part2
import kotlin.test.Test
import kotlin.test.assertEquals

class Day09Test {

    @Test
    fun `example 1`() {
        val input = """
            ...#..
            ......
            F...F.
            L..7..
            ......
            ...#..
        """

        assertEquals(290521, Day09.solve(::part1, input))
    }

    @Test
    fun `example 2`() {
        val input = """
            F-7
            |#|
            L-J
        """

        assertEquals(50104, Day09.solve(::part1, input))
    }

    @Test
    fun `example 3`() {
        val input = """
            ..........
            .|.F..|...
            ..|....-..
            ...L.F-..J
            L...#...-.
            .....-...|
            ..7#L..|..
            |.........
            ..||..-.-.
            ..........
        """

        assertEquals(1853455, Day09.solve(::part1, input))
    }

    @Test
    fun `example 4`() {
        val input = """
            ...#..
            ......
            F...F.
            L..7..
            ......
            ...#..
        """

        assertEquals(662985, Day09.solve(::part2, input))
    }

    @Test
    fun `example 5`() {
        val input = """
            ..........
            .|.F..|...
            ..|....-..
            ...L.F-..J
            L...#...-.
            .....-...|
            ..7#L..|..
            |.........
            ..||..-.-.
            ..........
        """

        assertEquals(2663193, Day09.solve(::part2, input))
    }

    @Test
    fun `answer 1`() {
        assertEquals(7966856582, Day09.solve(::part1))
    }

    @Test
    fun `answer 2`() {
        assertEquals(8632973240, Day09.solve(::part2))
    }
}
