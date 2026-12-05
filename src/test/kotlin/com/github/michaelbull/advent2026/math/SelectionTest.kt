package com.github.michaelbull.advent2026.math

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SelectionTest {

    @Test
    fun `smallest returns the smallest elements in ascending order`() {
        assertEquals(listOf(1, 2, 3), listOf(5, 3, 9, 1, 7, 2).smallest(3, naturalOrder()))
    }

    @Test
    fun `smallest returns all elements if count exceeds size`() {
        assertEquals(listOf(1, 2), listOf(2, 1).smallest(5, naturalOrder()))
    }

    @Test
    fun `smallest returns empty list for zero count`() {
        assertEquals(emptyList(), listOf(2, 1).smallest(0, naturalOrder()))
    }

    @Test
    fun `smallest rejects negative count`() {
        assertFailsWith<IllegalArgumentException> { listOf(1).smallest(-1, naturalOrder()) }
    }

    @Test
    fun `largest returns the largest elements in ascending order`() {
        assertEquals(listOf(5, 7, 9), listOf(5, 3, 9, 1, 7, 2).largest(3, naturalOrder()))
    }

    @Test
    fun `largest returns all elements if count exceeds size`() {
        assertEquals(listOf(1, 2), listOf(2, 1).largest(5, naturalOrder()))
    }

    @Test
    fun `largest returns empty list for empty input`() {
        assertEquals(emptyList(), emptyList<Int>().largest(3, naturalOrder()))
    }
}
