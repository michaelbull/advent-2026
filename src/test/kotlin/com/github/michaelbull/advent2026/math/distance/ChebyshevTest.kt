package com.github.michaelbull.advent2026.math.distance

import com.github.michaelbull.advent2026.math.Vector2
import com.github.michaelbull.advent2026.math.Vector3
import kotlin.test.Test
import kotlin.test.assertEquals

class ChebyshevTest {

    @Test
    fun `chebyshevDistance between two-dimensional positions`() {
        assertEquals(4, chebyshevDistance(Vector2(1, 1), Vector2(4, 5)))
    }

    @Test
    fun `chebyshevDistance of two-dimensional vector is distance from origin`() {
        assertEquals(4, Vector2(-3, -4).chebyshevDistance())
    }

    @Test
    fun `chebyshevDistanceTo is symmetric`() {
        assertEquals(Vector2(4, 5) chebyshevDistanceTo Vector2(1, 1), Vector2(1, 1) chebyshevDistanceTo Vector2(4, 5))
    }

    @Test
    fun `chebyshevDistance between three-dimensional positions`() {
        assertEquals(6, chebyshevDistance(Vector3(1, 1, 1), Vector3(3, 4, 7)))
    }

    @Test
    fun `chebyshevDistance of three-dimensional vector is distance from origin`() {
        assertEquals(6, Vector3(-2, -3, -6).chebyshevDistance())
    }

    @Test
    fun `chebyshevDistanceTo of three-dimensional positions is symmetric`() {
        assertEquals(Vector3(3, 4, 7) chebyshevDistanceTo Vector3(1, 1, 1), Vector3(1, 1, 1) chebyshevDistanceTo Vector3(3, 4, 7))
    }
}
