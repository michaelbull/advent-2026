package com.github.michaelbull.advent2026.math

import kotlin.test.Test
import kotlin.test.assertEquals

class Vector2Test {

    @Test
    fun `toVector2 converts pair`() {
        assertEquals(Vector2(1, 2), Pair(1, 2).toVector2())
    }

    @Test
    fun `unaryPlus returns same vector`() {
        assertEquals(Vector2(1, 2), +Vector2(1, 2))
    }

    @Test
    fun `unaryMinus negates each component`() {
        assertEquals(Vector2(-1, -2), -Vector2(1, 2))
    }

    @Test
    fun `plus adds scalar to each component`() {
        assertEquals(Vector2(25, 17), Vector2(18, 10) + 7)
    }

    @Test
    fun `plus adds components`() {
        assertEquals(Vector2(10, 15), Vector2(4, 10) + Vector2(6, 5))
    }

    @Test
    fun `minus subtracts scalar from each component`() {
        assertEquals(Vector2(44, 54), Vector2(50, 60) - 6)
    }

    @Test
    fun `minus subtracts components`() {
        assertEquals(Vector2(12, 50), Vector2(20, 100) - Vector2(8, 50))
    }

    @Test
    fun `times multiplies each component by scalar`() {
        assertEquals(Vector2(12, 24), Vector2(4, 8) * 3)
    }

    @Test
    fun `times multiplies components`() {
        assertEquals(Vector2(144, 10), Vector2(12, 2) * Vector2(12, 5))
    }

    @Test
    fun `div divides each component by scalar`() {
        assertEquals(Vector2(10, 5), Vector2(30, 15) / 3)
    }

    @Test
    fun `div divides components`() {
        assertEquals(Vector2(12, 2), Vector2(144, 10) / Vector2(12, 5))
    }

    @Test
    fun `rem takes remainder of each component by scalar`() {
        assertEquals(Vector2(1, 2), Vector2(7, 8) % 3)
    }

    @Test
    fun `rem takes remainder of components`() {
        assertEquals(Vector2(1, 0), Vector2(7, 8) % Vector2(3, 4))
    }

    @Test
    fun `rem wraps each component into range`() {
        assertEquals(Vector2(1, -1), Vector2(11, -1) % (Vector2(0, 0)..Vector2(9, 9)))
    }

    @Test
    fun `cross returns z component of perpendicular vector`() {
        assertEquals(-18L, Vector2(2, 10) cross Vector2(5, 16))
    }

    @Test
    fun `dot returns sum of component products`() {
        assertEquals(20L, Vector2(1, 3) dot Vector2(2, 6))
    }

    @Test
    fun `abs takes absolute value of each component`() {
        assertEquals(Vector2(10, 15), Vector2(-10, 15).abs())
    }

    @Test
    fun `sign takes sign of each component`() {
        assertEquals(Vector2(-1, 1), Vector2(-10, 15).sign())
    }

    @Test
    fun `coerceAtLeast raises each component to minimum`() {
        assertEquals(Vector2(0, 5), Vector2(-3, 5).coerceAtLeast(Vector2(0, 0)))
    }

    @Test
    fun `coerceAtMost lowers each component to maximum`() {
        assertEquals(Vector2(3, -5), Vector2(8, -5).coerceAtMost(Vector2(3, 3)))
    }

    @Test
    fun `rangeTo creates inclusive range`() {
        assertEquals(Vector2(2, 3), (Vector2(0, 0)..Vector2(2, 3)).last)
    }

    @Test
    fun `rangeUntil creates range excluding end`() {
        assertEquals(Vector2(1, 2), (Vector2(0, 0)..<Vector2(2, 3)).last)
    }

    @Test
    fun `compareTo orders by x first`() {
        assertEquals(-1, Vector2(1, 9).compareTo(Vector2(2, 0)))
    }

    @Test
    fun `compareTo orders by y when x is equal`() {
        assertEquals(1, Vector2(1, 2).compareTo(Vector2(1, 1)))
    }

    @Test
    fun `compareTo returns zero for equal vectors`() {
        assertEquals(0, Vector2(1, 2).compareTo(Vector2(1, 2)))
    }

    @Test
    fun `toString renders components in brackets`() {
        assertEquals("[1, 2]", Vector2(1, 2).toString())
    }
}
