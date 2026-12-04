package com.github.michaelbull.advent2026.day04

import com.github.michaelbull.advent2026.day04.Day04.part1
import com.github.michaelbull.advent2026.day04.Day04.part2
import kotlin.test.Test
import kotlin.test.assertEquals

class Day04Test {

    @Test
    fun `example 1`() {
        assertEquals(3, Day04.solve(::part1, "rgbrgbrgbr"))
    }

    @Test
    fun `example 2`() {
        assertEquals(2, Day04.solve(::part1, "?rv"))
    }

    @Test
    fun `example 3`() {
        assertEquals(5, Day04.solve(::part1, "o??v???y"))
    }

    @Test
    fun `example 4`() {
        assertEquals(4, Day04.solve(::part1, "??bg?v??"))
    }

    @Test
    fun `example 5`() {
        assertEquals(1, Day04.solve(::part1, "??b?????"))
    }

    @Test
    fun `example 6`() {
        assertEquals(1, Day04.solve(::part1, "???"))
    }

    @Test
    fun `example 7`() {
        val input = """
            rgbrgbrgbr
            ?rv
            o??v???y
            ??bg?v??
            ??b?????
            ???
        """

        assertEquals(16, Day04.solve(::part1, input))
    }

    @Test
    fun `example 8`() {
        val input = """
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r
        """

        assertEquals(16, Day04.solve(::part2, input))
    }

    @Test
    fun `answer 1`() {
        assertEquals(8148, Day04.solve(::part1))
    }

    @Test
    fun `answer 2`() {
        assertEquals(1705, Day04.solve(::part2))
    }
}
