package com.github.michaelbull.advent2026.day05

import com.github.michaelbull.advent2026.day05.Day05.part1
import com.github.michaelbull.advent2026.day05.Day05.part2
import kotlin.test.Test
import kotlin.test.assertEquals

class Day05Test {

    @Test
    fun `example 1`() {
        assertEquals(4268, Day05.solve(::part1, "[9] [*9] [/2] [1->9] [oct] [bksp]"))
    }

    @Test
    fun `example 2`() {
        assertEquals(35332647, Day05.solve(::part2, "[9] [*9] [/2] [1->9] [oct] [bksp]"))
    }

    @Test
    fun `answer 1`() {
        assertEquals(22644, Day05.solve(::part1))
    }

    @Test
    fun `answer 2`() {
        assertEquals(39659180, Day05.solve(::part2))
    }
}
