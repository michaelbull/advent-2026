package com.github.michaelbull.advent2026.math

import kotlin.test.Test
import kotlin.test.assertEquals

class Vector3Test {

    @Test
    fun `toVector3 converts triple`() {
        assertEquals(Vector3(1, 2, 3), Triple(1, 2, 3).toVector3())
    }

    @Test
    fun `unaryPlus returns same vector`() {
        assertEquals(Vector3(1, 2, 3), +Vector3(1, 2, 3))
    }

    @Test
    fun `unaryMinus negates each component`() {
        assertEquals(Vector3(-1, -2, -3), -Vector3(1, 2, 3))
    }

    @Test
    fun `plus adds scalar to each component`() {
        assertEquals(Vector3(25, 17, 5), Vector3(18, 10, -2) + 7)
    }

    @Test
    fun `plus adds components`() {
        assertEquals(Vector3(10, 15, 20), Vector3(4, 10, 12) + Vector3(6, 5, 8))
    }

    @Test
    fun `minus subtracts scalar from each component`() {
        assertEquals(Vector3(44, 54, 34), Vector3(50, 60, 40) - 6)
    }

    @Test
    fun `minus subtracts components`() {
        assertEquals(Vector3(12, 50, 36), Vector3(20, 100, 50) - Vector3(8, 50, 14))
    }

    @Test
    fun `times multiplies each component by scalar`() {
        assertEquals(Vector3(12, 24, 36), Vector3(4, 8, 12) * 3)
    }

    @Test
    fun `times multiplies components`() {
        assertEquals(Vector3(144, 10, 40), Vector3(12, 2, 8) * Vector3(12, 5, 5))
    }

    @Test
    fun `div divides each component by scalar`() {
        assertEquals(Vector3(10, 5, 33), Vector3(30, 15, 99) / 3)
    }

    @Test
    fun `div divides components`() {
        assertEquals(Vector3(12, 2, 6), Vector3(144, 10, 36) / Vector3(12, 5, 6))
    }

    @Test
    fun `rem takes remainder of each component by scalar`() {
        assertEquals(Vector3(1, 2, 0), Vector3(7, 8, 9) % 3)
    }

    @Test
    fun `rem takes remainder of components`() {
        assertEquals(Vector3(1, 0, 4), Vector3(7, 8, 9) % Vector3(3, 4, 5))
    }

    @Test
    fun `rem wraps each component into range`() {
        assertEquals(Vector3(1, -1, 5), Vector3(11, -1, 15) % (Vector3(0, 0, 0)..Vector3(9, 9, 9)))
    }

    @Test
    fun `cross returns perpendicular vector`() {
        assertEquals(Vector3(-200, 85, -18), Vector3(2, 10, 25) cross Vector3(5, 16, 20))
    }

    @Test
    fun `dot returns sum of component products`() {
        assertEquals(100L, Vector3(1, 3, 8) dot Vector3(2, 6, 10))
    }

    @Test
    fun `abs takes absolute value of each component`() {
        assertEquals(Vector3(10, 15, 20), Vector3(-10, 15, -20).abs())
    }

    @Test
    fun `sign takes sign of each component`() {
        assertEquals(Vector3(-1, 1, 0), Vector3(-10, 15, 0).sign())
    }

    @Test
    fun `coerceAtLeast raises each component to minimum`() {
        assertEquals(Vector3(0, 5, 0), Vector3(-3, 5, -1).coerceAtLeast(Vector3(0, 0, 0)))
    }

    @Test
    fun `coerceAtMost lowers each component to maximum`() {
        assertEquals(Vector3(3, -5, 3), Vector3(8, -5, 4).coerceAtMost(Vector3(3, 3, 3)))
    }

    @Test
    fun `rangeTo creates inclusive range`() {
        assertEquals(Vector3(2, 3, 4), (Vector3(0, 0, 0)..Vector3(2, 3, 4)).last)
    }

    @Test
    fun `rangeUntil creates range excluding end`() {
        assertEquals(Vector3(1, 2, 3), (Vector3(0, 0, 0)..<Vector3(2, 3, 4)).last)
    }

    @Test
    fun `compareTo orders by x first`() {
        assertEquals(-1, Vector3(1, 9, 9).compareTo(Vector3(2, 0, 0)))
    }

    @Test
    fun `compareTo orders by y when x is equal`() {
        assertEquals(1, Vector3(1, 2, 0).compareTo(Vector3(1, 1, 9)))
    }

    @Test
    fun `compareTo orders by z when x and y are equal`() {
        assertEquals(-1, Vector3(1, 2, 3).compareTo(Vector3(1, 2, 4)))
    }

    @Test
    fun `compareTo returns zero for equal vectors`() {
        assertEquals(0, Vector3(1, 2, 3).compareTo(Vector3(1, 2, 3)))
    }

    @Test
    fun `toString renders components in brackets`() {
        assertEquals("[1, 2, 3]", Vector3(1, 2, 3).toString())
    }
}
