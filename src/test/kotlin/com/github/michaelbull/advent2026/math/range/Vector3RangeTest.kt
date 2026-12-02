package com.github.michaelbull.advent2026.math.range

import com.github.michaelbull.advent2026.math.Vector3
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class Vector3RangeTest {

    @Test
    fun `contains returns true for first position`() {
        val range = Vector3(0, 0, 0)..Vector3(100, 100, 100)
        assertTrue(Vector3(0, 0, 0) in range)
    }

    @Test
    fun `contains returns true for last position`() {
        val range = Vector3(0, 0, 0)..Vector3(100, 100, 100)
        assertTrue(Vector3(100, 100, 100) in range)
    }

    @Test
    fun `contains returns true for interior position`() {
        val range = Vector3(0, 0, 0)..Vector3(100, 100, 100)
        assertTrue(Vector3(50, 50, 50) in range)
    }

    @Test
    fun `contains returns false below x bounds`() {
        val range = Vector3(0, 0, 0)..Vector3(100, 100, 100)
        assertFalse(Vector3(-1, 0, 0) in range)
    }

    @Test
    fun `contains returns false above x bounds`() {
        val range = Vector3(0, 0, 0)..Vector3(100, 100, 100)
        assertFalse(Vector3(101, 0, 0) in range)
    }

    @Test
    fun `contains returns false below y bounds`() {
        val range = Vector3(0, 0, 0)..Vector3(100, 100, 100)
        assertFalse(Vector3(0, -1, 0) in range)
    }

    @Test
    fun `contains returns false above y bounds`() {
        val range = Vector3(0, 0, 0)..Vector3(100, 100, 100)
        assertFalse(Vector3(0, 101, 0) in range)
    }

    @Test
    fun `contains returns false below z bounds`() {
        val range = Vector3(0, 0, 0)..Vector3(100, 100, 100)
        assertFalse(Vector3(0, 0, -1) in range)
    }

    @Test
    fun `contains returns false above z bounds`() {
        val range = Vector3(0, 0, 0)..Vector3(100, 100, 100)
        assertFalse(Vector3(0, 0, 101) in range)
    }

    @Test
    fun `isEmpty returns true when start x is after end x`() {
        val range = Vector3(1, 0, 0)..Vector3(0, 0, 0)
        assertTrue(range.isEmpty())
    }

    @Test
    fun `isEmpty returns true when start y is after end y`() {
        val range = Vector3(0, 1, 0)..Vector3(0, 0, 0)
        assertTrue(range.isEmpty())
    }

    @Test
    fun `isEmpty returns true when start z is after end z`() {
        val range = Vector3(0, 0, 1)..Vector3(0, 0, 0)
        assertTrue(range.isEmpty())
    }

    @Test
    fun `isEmpty returns true when start is after end in all axes`() {
        val range = Vector3(1, 1, 1)..Vector3(0, 0, 0)
        assertTrue(range.isEmpty())
    }

    @Test
    fun `isEmpty returns false for single position`() {
        val range = Vector3(0, 0, 0)..Vector3(0, 0, 0)
        assertFalse(range.isEmpty())
    }

    @Test
    fun `isEmpty returns false when only x spans multiple positions`() {
        val range = Vector3(0, 0, 0)..Vector3(5, 0, 0)
        assertFalse(range.isEmpty())
    }

    @Test
    fun `isEmpty returns false when only y spans multiple positions`() {
        val range = Vector3(0, 0, 0)..Vector3(0, 5, 0)
        assertFalse(range.isEmpty())
    }

    @Test
    fun `isEmpty returns false when only z spans multiple positions`() {
        val range = Vector3(0, 0, 0)..Vector3(0, 0, 5)
        assertFalse(range.isEmpty())
    }

    @Test
    fun `isEmpty returns false when x and y span multiple positions`() {
        val range = Vector3(0, 0, 0)..Vector3(5, 5, 0)
        assertFalse(range.isEmpty())
    }

    @Test
    fun `isEmpty returns false when x and z span multiple positions`() {
        val range = Vector3(0, 0, 0)..Vector3(5, 0, 5)
        assertFalse(range.isEmpty())
    }

    @Test
    fun `isEmpty returns false when y and z span multiple positions`() {
        val range = Vector3(0, 0, 0)..Vector3(0, 5, 5)
        assertFalse(range.isEmpty())
    }

    @Test
    fun `isEmpty returns false when all axes span multiple positions`() {
        val range = Vector3(0, 0, 0)..Vector3(5, 5, 5)
        assertFalse(range.isEmpty())
    }

    @Test
    fun `equals returns true for different empty ranges`() {
        assertEquals<Vector3Range>(Vector3(1, 0, 0)..Vector3(0, 0, 0), Vector3(5, 5, 5)..Vector3(0, 3, 1))
    }

    @Test
    fun `equals returns true for empty range and EMPTY`() {
        assertEquals(Vector3(1, 0, 0)..Vector3(0, 0, 0), Vector3Range.EMPTY)
    }

    @Test
    fun `hashCode is same for different empty ranges`() {
        assertEquals((Vector3(1, 0, 0)..Vector3(0, 0, 0)).hashCode(), (Vector3(5, 5, 5)..Vector3(0, 3, 1)).hashCode())
    }

    @Test
    fun `toString renders first and last`() {
        assertEquals("[0, 0, 0]..[2, 3, 4]", (Vector3(0, 0, 0)..Vector3(2, 3, 4)).toString())
    }
}
