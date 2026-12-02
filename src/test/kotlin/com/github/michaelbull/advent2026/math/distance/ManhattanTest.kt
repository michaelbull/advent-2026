package com.github.michaelbull.advent2026.math.distance

import com.github.michaelbull.advent2026.math.Vector2
import com.github.michaelbull.advent2026.math.Vector3
import kotlin.test.Test
import kotlin.test.assertEquals

class ManhattanTest {

    @Test
    fun `manhattanDistance between two-dimensional positions`() {
        assertEquals(7, manhattanDistance(Vector2(1, 1), Vector2(4, 5)))
    }

    @Test
    fun `manhattanDistance of two-dimensional vector is distance from origin`() {
        assertEquals(7, Vector2(-3, -4).manhattanDistance())
    }

    @Test
    fun `manhattanDistanceTo is symmetric`() {
        assertEquals(Vector2(4, 5) manhattanDistanceTo Vector2(1, 1), Vector2(1, 1) manhattanDistanceTo Vector2(4, 5))
    }

    @Test
    fun `manhattanDistance between three-dimensional positions`() {
        assertEquals(11, manhattanDistance(Vector3(1, 1, 1), Vector3(3, 4, 7)))
    }

    @Test
    fun `manhattanDistance of three-dimensional vector is distance from origin`() {
        assertEquals(11, Vector3(-2, -3, -6).manhattanDistance())
    }

    @Test
    fun `manhattanDistanceTo of three-dimensional positions is symmetric`() {
        assertEquals(Vector3(3, 4, 7) manhattanDistanceTo Vector3(1, 1, 1), Vector3(1, 1, 1) manhattanDistanceTo Vector3(3, 4, 7))
    }
}
