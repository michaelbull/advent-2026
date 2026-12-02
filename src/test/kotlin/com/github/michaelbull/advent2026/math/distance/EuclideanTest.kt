package com.github.michaelbull.advent2026.math.distance

import com.github.michaelbull.advent2026.math.Vector2
import com.github.michaelbull.advent2026.math.Vector3
import kotlin.test.Test
import kotlin.test.assertEquals

class EuclideanTest {

    @Test
    fun `euclideanDistance between two-dimensional positions`() {
        assertEquals(5, euclideanDistance(Vector2(1, 1), Vector2(4, 5)))
    }

    @Test
    fun `euclideanDistance of two-dimensional vector is distance from origin`() {
        assertEquals(5, Vector2(-3, -4).euclideanDistance())
    }

    @Test
    fun `euclideanDistanceTo is symmetric`() {
        assertEquals(Vector2(4, 5) euclideanDistanceTo Vector2(1, 1), Vector2(1, 1) euclideanDistanceTo Vector2(4, 5))
    }

    @Test
    fun `euclideanDistance between three-dimensional positions`() {
        assertEquals(7, euclideanDistance(Vector3(1, 1, 1), Vector3(3, 4, 7)))
    }

    @Test
    fun `euclideanDistance of three-dimensional vector is distance from origin`() {
        assertEquals(7, Vector3(-2, -3, -6).euclideanDistance())
    }

    @Test
    fun `euclideanDistanceTo of three-dimensional positions is symmetric`() {
        assertEquals(Vector3(3, 4, 7) euclideanDistanceTo Vector3(1, 1, 1), Vector3(1, 1, 1) euclideanDistanceTo Vector3(3, 4, 7))
    }
}
