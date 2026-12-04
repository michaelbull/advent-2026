package com.github.michaelbull.advent2026.math

import kotlin.test.Test
import kotlin.test.assertEquals

class FrequencyTest {

    @Test
    fun `leastCommon returns the least frequent elements`() {
        assertEquals(listOf('a', 'b'), "abbccc".toList().leastCommon(2))
    }

    @Test
    fun `leastCommon returns empty list for empty input`() {
        assertEquals(emptyList(), emptyList<Char>().leastCommon(3))
    }

    @Test
    fun `leastCommon returns the least frequent elements of a sequence`() {
        assertEquals(listOf('a', 'b'), "abbccc".asSequence().leastCommon(2))
    }

    @Test
    fun `mostCommon returns the most frequent elements`() {
        assertEquals(listOf('b', 'c'), "abbccc".toList().mostCommon(2))
    }

    @Test
    fun `mostCommon returns all elements if count exceeds distinct elements`() {
        assertEquals(listOf('a', 'b'), "abb".toList().mostCommon(5))
    }

    @Test
    fun `mostCommon returns the most frequent elements of a sequence`() {
        assertEquals(listOf('b', 'c'), "abbccc".asSequence().mostCommon(2))
    }
}
