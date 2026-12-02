package com.github.michaelbull.advent2026.math.grid

import com.github.michaelbull.advent2026.math.Vector2
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class IntGridTest {

    @Test
    fun `get returns value at position`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertEquals(6, grid[Vector2(2, 1)])
    }

    @Test
    fun `get returns value at coordinates`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertEquals(2, grid[1, 0])
    }

    @Test
    fun `get throws below x bounds`() {
        val grid = """
            123
            456
        """.toIntGrid()

        val exception = assertFailsWith<IllegalArgumentException> {
            grid[Vector2(-1, 0)]
        }

        assertEquals("x must be in 0..2, but was -1", exception.message)
    }

    @Test
    fun `get throws above x bounds`() {
        val grid = """
            123
            456
        """.toIntGrid()

        val exception = assertFailsWith<IllegalArgumentException> {
            grid[Vector2(3, 0)]
        }

        assertEquals("x must be in 0..2, but was 3", exception.message)
    }

    @Test
    fun `get throws below y bounds`() {
        val grid = """
            123
            456
        """.toIntGrid()

        val exception = assertFailsWith<IllegalArgumentException> {
            grid[Vector2(0, -1)]
        }

        assertEquals("y must be in 0..1, but was -1", exception.message)
    }

    @Test
    fun `get throws above y bounds`() {
        val grid = """
            123
            456
        """.toIntGrid()

        val exception = assertFailsWith<IllegalArgumentException> {
            grid[Vector2(0, 2)]
        }

        assertEquals("y must be in 0..1, but was 2", exception.message)
    }

    @Test
    fun `set updates value at position`() {
        val grid = """
            123
            456
        """.toIntGrid()

        grid[Vector2(0, 0)] = 9

        assertEquals(9, grid[Vector2(0, 0)])
    }

    @Test
    fun `set updates value at coordinates`() {
        val grid = """
            123
            456
        """.toIntGrid()

        grid[0, 1] = 9

        assertEquals(9, grid[0, 1])
    }

    @Test
    fun `contains returns true within bounds`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertTrue(Vector2(2, 1) in grid)
    }

    @Test
    fun `contains returns false outside bounds`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertFalse(Vector2(3, 1) in grid)
    }

    @Test
    fun `getOrDefault returns value within bounds`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertEquals(2, grid.getOrDefault(Vector2(1, 0), 9))
    }

    @Test
    fun `getOrDefault returns default outside bounds`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertEquals(9, grid.getOrDefault(Vector2(3, 0), 9))
    }

    @Test
    fun `getOrDefault with coordinates returns default outside bounds`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertEquals(9, grid.getOrDefault(0, -1, 9))
    }

    @Test
    fun `getOrElse returns value within bounds`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertEquals(2, grid.getOrElse(Vector2(1, 0)) { 9 })
    }

    @Test
    fun `getOrElse returns default outside bounds`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertEquals(9, grid.getOrElse(Vector2(3, 0)) { 9 })
    }

    @Test
    fun `getOrElse with coordinates returns default outside bounds`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertEquals(9, grid.getOrElse(0, -1) { 9 })
    }

    @Test
    fun `copy returns equal grid`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertEquals(grid, grid.copy())
    }

    @Test
    fun `copy with larger width fills new positions with default value`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertEquals(0, grid.copy(width = 4)[Vector2(3, 0)])
    }

    @Test
    fun `copy with given default value fills new positions with it`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertEquals(9, grid.copy(height = 3, defaultValue = 9)[Vector2(0, 2)])
    }

    @Test
    fun `positions iterates row by row`() {
        val grid = """
            123
            456
        """.toIntGrid()

        val expected = listOf(
            Vector2(0, 0),
            Vector2(1, 0),
            Vector2(2, 0),
            Vector2(0, 1),
            Vector2(1, 1),
            Vector2(2, 1),
        )

        assertEquals(expected, grid.positions().toList())
    }

    @Test
    fun `values iterates row by row`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertEquals(listOf(1, 2, 3, 4, 5, 6), grid.values().toList())
    }

    @Test
    fun `iterator iterates positions row by row`() {
        val grid = """
            123
            456
        """.toIntGrid()

        val expected = listOf(
            Vector2(0, 0),
            Vector2(1, 0),
            Vector2(2, 0),
            Vector2(0, 1),
            Vector2(1, 1),
            Vector2(2, 1),
        )

        assertEquals(expected, grid.map(Pair<Vector2, Int>::first))
    }

    @Test
    fun `iterator pairs each position with its value`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertEquals(listOf(1, 2, 3, 4, 5, 6), grid.map(Pair<Vector2, Int>::second))
    }

    @Test
    fun `equals returns true for grids with same values`() {
        val grid = """
            123
            456
        """.toIntGrid()

        val other = """
            123
            456
        """.toIntGrid()

        assertEquals(grid, other)
    }

    @Test
    fun `equals returns false for grids with same values in different dimensions`() {
        val grid = """
            123
            456
        """.toIntGrid()

        val transposed = """
            12
            34
            56
        """.toIntGrid()

        assertNotEquals(grid, transposed)
    }

    @Test
    fun `hashCode is same for equal grids`() {
        val grid = """
            123
            456
        """.toIntGrid()

        val other = """
            123
            456
        """.toIntGrid()

        assertEquals(grid.hashCode(), other.hashCode())
    }

    @Test
    fun `toString renders one line per row`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertEquals("123\n456", grid.toString())
    }

    @Test
    fun `constructor throws for non-positive width`() {
        val exception = assertFailsWith<IllegalArgumentException> {
            IntGrid(width = 0, height = 1)
        }

        assertEquals("width must be positive, but was 0", exception.message)
    }

    @Test
    fun `constructor throws for non-positive height`() {
        val exception = assertFailsWith<IllegalArgumentException> {
            IntGrid(width = 1, height = 0)
        }

        assertEquals("height must be positive, but was 0", exception.message)
    }

    @Test
    fun `toIntGrid takes width from line length`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertEquals(3, grid.width)
    }

    @Test
    fun `toIntGrid takes height from line count`() {
        val grid = """
            123
            456
        """.toIntGrid()

        assertEquals(2, grid.height)
    }
}
