package com.github.michaelbull.advent2026.day03

import com.github.michaelbull.advent2026.day03.Day03.part1
import com.github.michaelbull.advent2026.day03.Day03.part2
import kotlin.test.Test
import kotlin.test.assertEquals

class Day03Test {

    @Test
    fun `example 1`() {
        val input = """
            #...#
            .....
            .....
            .....
            #...#
        """

        assertEquals(1, Day03.solve(::part1, input))
    }

    @Test
    fun `example 2`() {
        val input = """
            .#..#
            .....
            .....
            .#..#
            .....
        """

        assertEquals(1, Day03.solve(::part1, input))
    }

    @Test
    fun `example 3`() {
        val input = """
            .....
            .....
            .##..
            .##..
            .....
        """

        assertEquals(1, Day03.solve(::part1, input))
    }

    @Test
    fun `example 4`() {
        val input = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """

        assertEquals(1, Day03.solve(::part1, input))
    }

    @Test
    fun `example 5`() {
        val input = """
            #..#
            .##.
            .##.
            #..#
        """

        assertEquals(2, Day03.solve(::part1, input))
    }

    @Test
    fun `example 6`() {
        val input = """
            #...#
            .....
            ..#.#
            .....
            #.#.#
        """

        assertEquals(2, Day03.solve(::part1, input))
    }

    @Test
    fun `example 7`() {
        val input = """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
        """

        assertEquals(2, Day03.solve(::part1, input))
    }

    @Test
    fun `example 8`() {
        val input = """
            .##..
            .##.#
            .....
            #.##.
            ..##.
        """

        assertEquals(2, Day03.solve(::part1, input))
    }

    @Test
    fun `example 9`() {
        val input = """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
        """

        assertEquals(5, Day03.solve(::part1, input))
    }

    @Test
    fun `example 10`() {
        val input = """
            #####
            #####
            #####
            #####
            #####
        """

        assertEquals(30, Day03.solve(::part1, input))
    }

    @Test
    fun `example 11`() {
        val input = """
            #...#
            .....
            .....
            .....
            #...#
        """

        assertEquals(1, Day03.solve(::part2, input))
    }

    @Test
    fun `example 12`() {
        val input = """
            .#...
            ....#
            .....
            #....
            ...#.
        """

        assertEquals(1, Day03.solve(::part2, input))
    }

    @Test
    fun `example 13`() {
        val input = """
            ..#..
            .....
            #...#
            .....
            ..#..
        """

        assertEquals(1, Day03.solve(::part2, input))
    }

    @Test
    fun `example 14`() {
        val input = """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
        """

        assertEquals(1, Day03.solve(::part2, input))
    }

    @Test
    fun `example 15`() {
        val input = """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
        """

        assertEquals(6, Day03.solve(::part2, input))
    }

    @Test
    fun `example 16`() {
        val input = """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
        """

        assertEquals(6, Day03.solve(::part2, input))
    }

    @Test
    fun `example 17`() {
        val input = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """

        assertEquals(5, Day03.solve(::part2, input))
    }

    @Test
    fun `example 18`() {
        val input = """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
        """

        assertEquals(196, Day03.solve(::part2, input))
    }

    @Test
    fun `answer 1`() {
        assertEquals(355, Day03.solve(::part1))
    }

    @Test
    fun `answer 2`() {
        assertEquals(1573, Day03.solve(::part2))
    }
}
