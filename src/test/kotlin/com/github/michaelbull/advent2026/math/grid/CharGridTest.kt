package com.github.michaelbull.advent2026.math.grid

import com.github.michaelbull.advent2026.math.Vector2
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class CharGridTest {

    @Test
    fun `get returns value at position`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertEquals('f', grid[Vector2(2, 1)])
    }

    @Test
    fun `get returns value at coordinates`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertEquals('b', grid[1, 0])
    }

    @Test
    fun `get throws below x bounds`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        val exception = assertFailsWith<IllegalArgumentException> {
            grid[Vector2(-1, 0)]
        }

        assertEquals("x must be in 0..2, but was -1", exception.message)
    }

    @Test
    fun `get throws above x bounds`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        val exception = assertFailsWith<IllegalArgumentException> {
            grid[Vector2(3, 0)]
        }

        assertEquals("x must be in 0..2, but was 3", exception.message)
    }

    @Test
    fun `get throws below y bounds`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        val exception = assertFailsWith<IllegalArgumentException> {
            grid[Vector2(0, -1)]
        }

        assertEquals("y must be in 0..1, but was -1", exception.message)
    }

    @Test
    fun `get throws above y bounds`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        val exception = assertFailsWith<IllegalArgumentException> {
            grid[Vector2(0, 2)]
        }

        assertEquals("y must be in 0..1, but was 2", exception.message)
    }

    @Test
    fun `set updates value at position`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        grid[Vector2(0, 0)] = 'z'

        assertEquals('z', grid[Vector2(0, 0)])
    }

    @Test
    fun `set updates value at coordinates`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        grid[0, 1] = 'z'

        assertEquals('z', grid[0, 1])
    }

    @Test
    fun `contains returns true within bounds`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertTrue(Vector2(2, 1) in grid)
    }

    @Test
    fun `contains returns false outside bounds`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertFalse(Vector2(3, 1) in grid)
    }

    @Test
    fun `getOrDefault returns value within bounds`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertEquals('b', grid.getOrDefault(Vector2(1, 0), 'z'))
    }

    @Test
    fun `getOrDefault returns default outside bounds`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertEquals('z', grid.getOrDefault(Vector2(3, 0), 'z'))
    }

    @Test
    fun `getOrDefault with coordinates returns default outside bounds`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertEquals('z', grid.getOrDefault(0, -1, 'z'))
    }

    @Test
    fun `getOrElse returns value within bounds`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertEquals('b', grid.getOrElse(Vector2(1, 0)) { 'z' })
    }

    @Test
    fun `getOrElse returns default outside bounds`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertEquals('z', grid.getOrElse(Vector2(3, 0)) { 'z' })
    }

    @Test
    fun `getOrElse with coordinates returns default outside bounds`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertEquals('z', grid.getOrElse(0, -1) { 'z' })
    }

    @Test
    fun `copy returns equal grid`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertEquals(grid, grid.copy())
    }

    @Test
    fun `copy with larger width fills new positions with default value`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertEquals(Char.MIN_VALUE, grid.copy(width = 4)[Vector2(3, 0)])
    }

    @Test
    fun `copy with given default value fills new positions with it`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertEquals('z', grid.copy(height = 3, defaultValue = 'z')[Vector2(0, 2)])
    }

    @Test
    fun `positions iterates row by row`() {
        val grid = """
            abc
            def
        """.toCharGrid()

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
            abc
            def
        """.toCharGrid()

        assertEquals(listOf('a', 'b', 'c', 'd', 'e', 'f'), grid.values().toList())
    }

    @Test
    fun `iterator iterates positions row by row`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        val expected = listOf(
            Vector2(0, 0),
            Vector2(1, 0),
            Vector2(2, 0),
            Vector2(0, 1),
            Vector2(1, 1),
            Vector2(2, 1),
        )

        assertEquals(expected, grid.map(Pair<Vector2, Char>::first))
    }

    @Test
    fun `iterator pairs each position with its value`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertEquals(listOf('a', 'b', 'c', 'd', 'e', 'f'), grid.map(Pair<Vector2, Char>::second))
    }

    @Test
    fun `equals returns true for grids with same values`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        val other = """
            abc
            def
        """.toCharGrid()

        assertEquals(grid, other)
    }

    @Test
    fun `equals returns false for grids with same values in different dimensions`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        val transposed = """
            ab
            cd
            ef
        """.toCharGrid()

        assertNotEquals(grid, transposed)
    }

    @Test
    fun `hashCode is same for equal grids`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        val other = """
            abc
            def
        """.toCharGrid()

        assertEquals(grid.hashCode(), other.hashCode())
    }

    @Test
    fun `toString renders one line per row`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertEquals("abc\ndef", grid.toString())
    }

    @Test
    fun `constructor throws for non-positive width`() {
        val exception = assertFailsWith<IllegalArgumentException> {
            CharGrid(width = 0, height = 1)
        }

        assertEquals("width must be positive, but was 0", exception.message)
    }

    @Test
    fun `constructor throws for non-positive height`() {
        val exception = assertFailsWith<IllegalArgumentException> {
            CharGrid(width = 1, height = 0)
        }

        assertEquals("height must be positive, but was 0", exception.message)
    }

    @Test
    fun `toCharGrid takes width from line length`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertEquals(3, grid.width)
    }

    @Test
    fun `toCharGrid takes height from line count`() {
        val grid = """
            abc
            def
        """.toCharGrid()

        assertEquals(2, grid.height)
    }
}
