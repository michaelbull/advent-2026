package com.github.michaelbull.advent2026.math.range

import com.github.michaelbull.advent2026.math.Vector2
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class Vector2RangeTest {

    @Test
    fun `contains returns true for first position`() {
        val range = Vector2(0, 0)..Vector2(5, 5)
        assertTrue(Vector2(0, 0) in range)
    }

    @Test
    fun `contains returns true for last position`() {
        val range = Vector2(0, 0)..Vector2(5, 5)
        assertTrue(Vector2(5, 5) in range)
    }

    @Test
    fun `contains returns true for interior position`() {
        val range = Vector2(0, 0)..Vector2(5, 5)
        assertTrue(Vector2(3, 3) in range)
    }

    @Test
    fun `contains returns false below x bounds`() {
        val range = Vector2(0, 0)..Vector2(5, 5)
        assertFalse(Vector2(-1, 0) in range)
    }

    @Test
    fun `contains returns false above x bounds`() {
        val range = Vector2(0, 0)..Vector2(5, 5)
        assertFalse(Vector2(6, 0) in range)
    }

    @Test
    fun `contains returns false below y bounds`() {
        val range = Vector2(0, 0)..Vector2(5, 5)
        assertFalse(Vector2(0, -1) in range)
    }

    @Test
    fun `contains returns false above y bounds`() {
        val range = Vector2(0, 0)..Vector2(5, 5)
        assertFalse(Vector2(0, 6) in range)
    }

    @Test
    fun `isEmpty returns true when start x is after end x`() {
        val range = Vector2(1, 0)..Vector2(0, 0)
        assertTrue(range.isEmpty())
    }

    @Test
    fun `isEmpty returns true when start y is after end y`() {
        val range = Vector2(0, 1)..Vector2(0, 0)
        assertTrue(range.isEmpty())
    }

    @Test
    fun `isEmpty returns true when start is after end in both axes`() {
        val range = Vector2(1, 1)..Vector2(0, 0)
        assertTrue(range.isEmpty())
    }

    @Test
    fun `isEmpty returns false for single row`() {
        val range = Vector2(0, 0)..Vector2(5, 0)
        assertFalse(range.isEmpty())
    }

    @Test
    fun `isEmpty returns false for single column`() {
        val range = Vector2(0, 0)..Vector2(0, 5)
        assertFalse(range.isEmpty())
    }

    @Test
    fun `isEmpty returns false for single position`() {
        val range = Vector2(0, 0)..Vector2(0, 0)
        assertFalse(range.isEmpty())
    }

    @Test
    fun `isEmpty returns false for multiple rows and columns`() {
        val range = Vector2(0, 0)..Vector2(5, 5)
        assertFalse(range.isEmpty())
    }

    @Test
    fun `equals returns true for different empty ranges`() {
        assertEquals<Vector2Range>(Vector2(1, 0)..Vector2(0, 0), Vector2(5, 5)..Vector2(0, 3))
    }

    @Test
    fun `equals returns true for empty range and EMPTY`() {
        assertEquals(Vector2(1, 0)..Vector2(0, 0), Vector2Range.EMPTY)
    }

    @Test
    fun `hashCode is same for different empty ranges`() {
        assertEquals((Vector2(1, 0)..Vector2(0, 0)).hashCode(), (Vector2(5, 5)..Vector2(0, 3)).hashCode())
    }

    @Test
    fun `toString renders first and last`() {
        assertEquals("[0, 0]..[2, 3]", (Vector2(0, 0)..Vector2(2, 3)).toString())
    }
}
