package com.github.michaelbull.advent2026.day07

import com.github.michaelbull.advent2026.math.Vector2
import com.github.michaelbull.advent2026.math.rational.Rational
import com.github.michaelbull.advent2026.math.rational.gaussJordanElimination
import com.github.michaelbull.advent2026.math.rational.rationalMatrixOf
import com.github.michaelbull.advent2026.math.rational.toRational

fun Sequence<String>.toDocument(): Document {
    return Document(map(String::toInstruction).toList())
}

@JvmInline
value class Document(
    private val instructions: List<Instruction>,
) {

    fun positionOf(location: Location): Vector2 {
        val connected = connectedTo(
            frontier = setOf(location),
            locations = setOf(location),
        )

        val equations = instructions.filter { instruction ->
            instruction.terms.keys.any(connected::contains)
        }

        val locations = connected.toList()
        val xColumn = locations.size
        val yColumn = xColumn + 1

        val matrix = rationalMatrixOf(rows = equations.size, columns = yColumn + 1) { row, column ->
            equations[row].entryAt(locations, column)
        }

        val pivots = matrix.gaussJordanElimination(constantColumns = 2).toList()
        val column = locations.indexOf(location)
        val row = pivots.indexOf(column)

        return if (row != -1 && matrix[row].isSolvedFor(column, xColumn)) {
            Vector2(
                x = matrix[row][xColumn].toInt(),
                y = matrix[row][yColumn].toInt(),
            )
        } else {
            throw IllegalArgumentException("position of $location is not determined")
        }
    }

    private tailrec fun connectedTo(frontier: Set<Location>, locations: Set<Location>): Set<Location> {
        return if (frontier.isEmpty()) {
            locations
        } else {
            val next = buildSet {
                for (instruction in instructions) {
                    val terms = instruction.terms.keys

                    if (terms.any(frontier::contains)) {
                        addAll(terms - locations)
                    }
                }
            }

            connectedTo(
                frontier = next,
                locations = locations + next,
            )
        }
    }

    private fun Instruction.entryAt(locations: List<Location>, column: Int): Rational {
        val xColumn = locations.size
        val yColumn = xColumn + 1

        return when (column) {
            xColumn -> constant.x.toRational()
            yColumn -> constant.y.toRational()
            else -> terms.getOrDefault(locations[column], 0).toRational()
        }
    }

    private fun Array<Rational>.isSolvedFor(column: Int, constantColumn: Int): Boolean {
        return (0..<constantColumn).all { other ->
            other == column || this[other].isZero()
        }
    }
}
