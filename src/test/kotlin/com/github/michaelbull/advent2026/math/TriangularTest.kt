package com.github.michaelbull.advent2026.math

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class TriangularTest {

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
    fun `triangularRoot of a triangular number is its root`() {
        assertEquals(5L, triangularRoot(15L))
    }

    @Test
    fun `triangularRoot rounds down between triangular numbers`() {
        assertEquals(5L, triangularRoot(20L))
    }

    @Test
    fun `triangularRoot of zero is zero`() {
        assertEquals(0L, triangularRoot(0L))
    }

    @Test
    fun `triangularRoot is exact beyond double precision`() {
        assertEquals(100_000_000L, triangularRoot(triangular(100_000_000L)))
    }

    @Test
    fun `triangularRoot throws for negative n`() {
        assertFailsWith<IllegalArgumentException> {
            triangularRoot(-1L)
        }
    }
}
