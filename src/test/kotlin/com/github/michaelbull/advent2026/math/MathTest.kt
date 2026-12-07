package com.github.michaelbull.advent2026.math

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class MathTest {

    @Test
    fun `safeMidpoint returns midpoint of small values`() {
        assertEquals(5, safeMidpoint(2, 8))
    }

    @Test
    fun `safeMidpoint rounds down`() {
        assertEquals(2, safeMidpoint(2, 3))
    }

    @Test
    fun `safeMidpoint does not overflow for large values`() {
        assertEquals(Int.MAX_VALUE - 1, safeMidpoint(Int.MAX_VALUE - 2, Int.MAX_VALUE))
    }

    @Test
    fun `greatestCommonDivisor returns largest shared divisor`() {
        assertEquals(6L, greatestCommonDivisor(48L, 18L))
    }

    @Test
    fun `greatestCommonDivisor of coprime values is one`() {
        assertEquals(1L, greatestCommonDivisor(17L, 5L))
    }

    @Test
    fun `greatestCommonDivisor with zero returns other value`() {
        assertEquals(7L, greatestCommonDivisor(7L, 0L))
    }

    @Test
    fun `greatestCommonDivisor of iterable reduces all values`() {
        assertEquals(4L, listOf(8L, 12L, 20L).greatestCommonDivisor())
    }

    @Test
    fun `greatestCommonDivisor of sequence reduces all values`() {
        assertEquals(4L, sequenceOf(8L, 12L, 20L).greatestCommonDivisor())
    }

    @Test
    fun `leastCommonMultiple returns smallest shared multiple`() {
        assertEquals(36L, leastCommonMultiple(12L, 18L))
    }

    @Test
    fun `leastCommonMultiple of negative value is positive`() {
        assertEquals(12L, leastCommonMultiple(-4L, 6L))
    }

    @Test
    fun `leastCommonMultiple does not overflow when result is in range`() {
        assertEquals(6_000_000_000_000L, leastCommonMultiple(3_000_000_000_000L, 2_000_000_000_000L))
    }

    @Test
    fun `leastCommonMultiple of iterable reduces all values`() {
        assertEquals(60L, listOf(4L, 6L, 10L).leastCommonMultiple())
    }

    @Test
    fun `leastCommonMultiple of sequence reduces all values`() {
        assertEquals(60L, sequenceOf(4L, 6L, 10L).leastCommonMultiple())
    }

    @Test
    fun `triangular of zero is zero`() {
        assertEquals(0, triangular(0))
    }

    @Test
    fun `triangular sums one to n`() {
        assertEquals(15, triangular(5))
    }

    @Test
    fun `triangular of long sums one to n`() {
        assertEquals(5_000_050_000L, triangular(100_000L))
    }

    @Test
    fun `pow multiplies the number by itself exponent times`() {
        assertEquals(1_000L, 10L.pow(3))
    }

    @Test
    fun `pow of zero exponent is one`() {
        assertEquals(1L, 10L.pow(0))
    }

    @Test
    fun `pow throws for negative exponent`() {
        assertFailsWith<IllegalArgumentException> {
            10L.pow(-1)
        }
    }
}
