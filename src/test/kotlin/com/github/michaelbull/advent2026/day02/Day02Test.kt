package com.github.michaelbull.advent2026.day02

import com.github.michaelbull.advent2026.day02.Day02.part1
import com.github.michaelbull.advent2026.day02.Day02.part2
import kotlin.test.Test
import kotlin.test.assertEquals

class Day02Test {

    @Test
    fun `example 1`() {
        assertEquals(16, Day02.solve(::part1, "obbvb"))
    }

    @Test
    fun `example 2`() {
        assertEquals(11, Day02.solve(::part1, "roygbv"))
    }

    @Test
    fun `example 3`() {
        assertEquals(30, Day02.solve(::part1, "vbgyor"))
    }

    @Test
    fun `example 4`() {
        assertEquals(35, Day02.solve(::part1, "vvvvvv"))
    }

    @Test
    fun `example 5`() {
        assertEquals(32, Day02.solve(::part2, "rybryb"))
    }

    @Test
    fun `example 6`() {
        assertEquals(33, Day02.solve(::part2, "vrvbvg"))
    }

    @Test
    fun `example 7`() {
        assertEquals(55, Day02.solve(::part2, "groovyyoyo"))
    }

    @Test
    fun `example 8`() {
        assertEquals(103, Day02.solve(::part2, "roygbvroygbvroygbv"))
    }

    @Test
    fun `answer 1`() {
        assertEquals(3585, Day02.solve(::part1))
    }

    @Test
    fun `answer 2`() {
        assertEquals(5977, Day02.solve(::part2))
    }
}
