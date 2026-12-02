package com.github.michaelbull.advent2026.math

import kotlin.test.Test
import kotlin.test.assertEquals

class DirectionTest {

    @Test
    fun `translate moves vector by translation`() {
        assertEquals(Vector2(3, 5), Direction.NORTH_EAST.translate(Vector2(2, 4)))
    }

    @Test
    fun `translateIn moves vector in direction`() {
        assertEquals(Vector2(2, 3), Vector2(2, 4).translateIn(Direction.SOUTH))
    }

    @Test
    fun `cardinals and intercardinals together make every direction`() {
        assertEquals(Direction.entries.toSet(), Direction.CARDINALS + Direction.INTERCARDINALS)
    }

    @Test
    fun `orthogonals returns the four cardinal neighbors`() {
        val expected = listOf(
            Vector2(0, 1),
            Vector2(1, 0),
            Vector2(0, -1),
            Vector2(-1, 0),
        )

        assertEquals(expected, Vector2(0, 0).orthogonals())
    }

    @Test
    fun `diagonals returns the four intercardinal neighbors`() {
        val expected = listOf(
            Vector2(1, 1),
            Vector2(1, -1),
            Vector2(-1, -1),
            Vector2(-1, 1),
        )

        assertEquals(expected, Vector2(0, 0).diagonals())
    }

    @Test
    fun `neighbors returns orthogonals then diagonals`() {
        val origin = Vector2(0, 0)
        assertEquals(origin.orthogonals() + origin.diagonals(), origin.neighbors())
    }
}
