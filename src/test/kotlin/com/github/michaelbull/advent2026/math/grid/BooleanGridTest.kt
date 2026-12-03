package com.github.michaelbull.advent2026.math.grid

import com.github.michaelbull.advent2026.math.Vector2
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class BooleanGridTest {

    @Test
    fun `get returns value at position`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertEquals(false, grid[Vector2(2, 1)])
    }

    @Test
    fun `get returns value at coordinates`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertEquals(true, grid[1, 0])
    }

    @Test
    fun `get throws below x bounds`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        val exception = assertFailsWith<IllegalArgumentException> {
            grid[Vector2(-1, 0)]
        }

        assertEquals("x must be in 0..2, but was -1", exception.message)
    }

    @Test
    fun `get throws above x bounds`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        val exception = assertFailsWith<IllegalArgumentException> {
            grid[Vector2(3, 0)]
        }

        assertEquals("x must be in 0..2, but was 3", exception.message)
    }

    @Test
    fun `get throws below y bounds`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        val exception = assertFailsWith<IllegalArgumentException> {
            grid[Vector2(0, -1)]
        }

        assertEquals("y must be in 0..1, but was -1", exception.message)
    }

    @Test
    fun `get throws above y bounds`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        val exception = assertFailsWith<IllegalArgumentException> {
            grid[Vector2(0, 2)]
        }

        assertEquals("y must be in 0..1, but was 2", exception.message)
    }

    @Test
    fun `set updates value at position`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        grid[Vector2(0, 0)] = true

        assertEquals(true, grid[Vector2(0, 0)])
    }

    @Test
    fun `set updates value at coordinates`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        grid[0, 1] = true

        assertEquals(true, grid[0, 1])
    }

    @Test
    fun `contains returns true within bounds`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertTrue(Vector2(2, 1) in grid)
    }

    @Test
    fun `contains returns false outside bounds`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertFalse(Vector2(3, 1) in grid)
    }

    @Test
    fun `getOrDefault returns value within bounds`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertEquals(true, grid.getOrDefault(Vector2(1, 0), false))
    }

    @Test
    fun `getOrDefault returns default outside bounds`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertEquals(true, grid.getOrDefault(Vector2(3, 0), true))
    }

    @Test
    fun `getOrDefault with coordinates returns default outside bounds`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertEquals(true, grid.getOrDefault(0, -1, true))
    }

    @Test
    fun `getOrElse returns value within bounds`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertEquals(true, grid.getOrElse(Vector2(1, 0)) { false })
    }

    @Test
    fun `getOrElse returns default outside bounds`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertEquals(true, grid.getOrElse(Vector2(3, 0)) { true })
    }

    @Test
    fun `getOrElse with coordinates returns default outside bounds`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertEquals(true, grid.getOrElse(0, -1) { true })
    }

    @Test
    fun `copy returns equal grid`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertEquals(grid, grid.copy())
    }

    @Test
    fun `copy with larger width fills new positions with default value`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertEquals(false, grid.copy(width = 4)[Vector2(3, 0)])
    }

    @Test
    fun `copy with given default value fills new positions with it`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertEquals(true, grid.copy(height = 3, defaultValue = true)[Vector2(0, 2)])
    }

    @Test
    fun `truePositions iterates true positions row by row`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == y || (x == 2 && y == 1)
        }

        val expected = listOf(
            Vector2(0, 0),
            Vector2(1, 1),
            Vector2(2, 1),
        )

        assertEquals(expected, grid.truePositions().toList())
    }

    @Test
    fun `falsePositions iterates false positions row by row`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x != y && !(x == 2 && y == 1)
        }

        val expected = listOf(
            Vector2(0, 0),
            Vector2(1, 1),
            Vector2(2, 1),
        )

        assertEquals(expected, grid.falsePositions().toList())
    }

    @Test
    fun `truePositions is empty when all values are false`() {
        val grid = BooleanGrid(width = 3, height = 2)

        assertEquals(emptyList(), grid.truePositions().toList())
    }

    @Test
    fun `falsePositions is empty when all values are true`() {
        val grid = BooleanGrid(width = 3, height = 2) { true }

        assertEquals(emptyList(), grid.falsePositions().toList())
    }

    @Test
    fun `positions iterates row by row`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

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
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertEquals(listOf(false, true, false, false, false, false), grid.values().toList())
    }

    @Test
    fun `iterator iterates positions row by row`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        val expected = listOf(
            Vector2(0, 0),
            Vector2(1, 0),
            Vector2(2, 0),
            Vector2(0, 1),
            Vector2(1, 1),
            Vector2(2, 1),
        )

        assertEquals(expected, grid.map(Pair<Vector2, Boolean>::first))
    }

    @Test
    fun `iterator pairs each position with its value`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertEquals(listOf(false, true, false, false, false, false), grid.map(Pair<Vector2, Boolean>::second))
    }

    @Test
    fun `equals returns true for grids with same values`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        val other = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertEquals(grid, other)
    }

    @Test
    fun `equals returns false for grids with same values in different dimensions`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        val transposed = BooleanGrid(width = 2, height = 3) { (x, y) ->
            x == 1 && y == 0
        }

        assertNotEquals(grid, transposed)
    }

    @Test
    fun `hashCode is same for equal grids`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        val other = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertEquals(grid.hashCode(), other.hashCode())
    }

    @Test
    fun `toString renders one line per row`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == 1 && y == 0
        }

        assertEquals(".#.\n...", grid.toString())
    }

    @Test
    fun `toBooleanGrid reads true char as true`() {
        val grid = """
            oxo
            ooo
        """.toBooleanGrid('x')

        assertTrue(grid[1, 0])
    }

    @Test
    fun `toBooleanGrid reads other chars as false`() {
        val grid = """
            oxo
            ooo
        """.toBooleanGrid('x')

        assertFalse(grid[0, 0])
    }

    @Test
    fun `toBooleanGrid reads matching chars as true`() {
        val grid = """
            oxy
            ooo
        """.toBooleanGrid { it == 'x' || it == 'y' }

        assertTrue(grid[2, 0])
    }

    @Test
    fun `toBooleanGrid reads non-matching chars as false`() {
        val grid = """
            oxy
            ooo
        """.toBooleanGrid { it == 'x' || it == 'y' }

        assertFalse(grid[0, 0])
    }

    @Test
    fun `toBooleanGrid reverses toString`() {
        val grid = BooleanGrid(width = 3, height = 2) { (x, y) ->
            x == y
        }

        assertEquals(grid, grid.toString().toBooleanGrid('#'))
    }

    @Test
    fun `constructor throws for non-positive width`() {
        val exception = assertFailsWith<IllegalArgumentException> {
            BooleanGrid(width = 0, height = 1)
        }

        assertEquals("width must be positive, but was 0", exception.message)
    }

    @Test
    fun `constructor throws for non-positive height`() {
        val exception = assertFailsWith<IllegalArgumentException> {
            BooleanGrid(width = 1, height = 0)
        }

        assertEquals("height must be positive, but was 0", exception.message)
    }
}
