package com.github.michaelbull.advent2026.math.rational

import kotlin.test.Test
import kotlin.test.assertEquals

class GaussJordanEliminationTest {

    @Test
    fun `gaussJordanElimination solves system with unique solution`() {
        val matrix = arrayOf(
            arrayOf(Rational(2), Rational(1), Rational(-1), Rational(8)),
            arrayOf(Rational(-3), Rational(-1), Rational(2), Rational(-11)),
            arrayOf(Rational(-2), Rational(1), Rational(2), Rational(-3)),
        )

        matrix.gaussJordanElimination()

        assertEquals(listOf(Rational(2), Rational(3), Rational(-1)), matrix.map(Array<Rational>::last))
    }

    @Test
    fun `gaussJordanElimination returns pivot of every column for unique solution`() {
        val matrix = arrayOf(
            arrayOf(Rational(2), Rational(1), Rational(-1), Rational(8)),
            arrayOf(Rational(-3), Rational(-1), Rational(2), Rational(-11)),
            arrayOf(Rational(-2), Rational(1), Rational(2), Rational(-3)),
        )

        assertEquals(setOf(0, 1, 2), matrix.gaussJordanElimination())
    }

    @Test
    fun `gaussJordanElimination reduces coefficients to identity for unique solution`() {
        val matrix = arrayOf(
            arrayOf(Rational(1), Rational(1), Rational(3)),
            arrayOf(Rational(1), Rational(-1), Rational(1)),
        )

        matrix.gaussJordanElimination()

        val expected = listOf(
            listOf(Rational.ONE, Rational.ZERO),
            listOf(Rational.ZERO, Rational.ONE),
        )

        assertEquals(expected, matrix.map { row -> row.dropLast(1) })
    }

    @Test
    fun `gaussJordanElimination keeps fractional solutions exact`() {
        val matrix = arrayOf(
            arrayOf(Rational(3), Rational(1)),
        )

        matrix.gaussJordanElimination()

        assertEquals(1 over 3, matrix[0][1])
    }

    @Test
    fun `gaussJordanElimination skips free column of underdetermined system`() {
        val matrix = arrayOf(
            arrayOf(Rational(1), Rational(2), Rational(1), Rational(4)),
            arrayOf(Rational(2), Rational(4), Rational(3), Rational(9)),
        )

        assertEquals(setOf(0, 2), matrix.gaussJordanElimination())
    }

    @Test
    fun `rationalMatrixOf initialises each cell from its row and column`() {
        val matrix = rationalMatrixOf(rows = 2, columns = 3) { row, column ->
            Rational((row * 10) + column)
        }

        assertEquals(Rational(12), matrix[1][2])
    }

    @Test
    fun `gaussJordanElimination solves every constant column`() {
        val matrix = arrayOf(
            arrayOf(Rational(1), Rational(1), Rational(3), Rational(5)),
            arrayOf(Rational(1), Rational(-1), Rational(1), Rational(1)),
        )

        matrix.gaussJordanElimination(constantColumns = 2)

        val expected = listOf(
            listOf(Rational(2), Rational(3)),
            listOf(Rational(1), Rational(2)),
        )

        assertEquals(expected, matrix.map { row -> row.takeLast(2) })
    }

    @Test
    fun `gaussJordanElimination does not pivot on constant columns`() {
        val matrix = arrayOf(
            arrayOf(Rational(1), Rational(2), Rational(3), Rational(1)),
            arrayOf(Rational(2), Rational(4), Rational(7), Rational(5)),
        )

        assertEquals(setOf(0), matrix.gaussJordanElimination(constantColumns = 2))
    }
}
