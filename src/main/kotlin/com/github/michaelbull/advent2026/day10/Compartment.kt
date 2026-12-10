package com.github.michaelbull.advent2026.day10

import com.github.michaelbull.advent2026.math.Direction
import com.github.michaelbull.advent2026.math.Vector2
import com.github.michaelbull.advent2026.math.grid.CharGrid
import com.github.michaelbull.advent2026.math.orthogonals
import com.github.michaelbull.advent2026.math.translateIn

private const val ROBOT = '@'
private const val SHELTER = 'S'
private const val CRYSTAL = '#'

fun CharGrid.toCompartment(robot: Vector2): Compartment {
    val positions = reachableFrom(
        frontier = listOf(robot),
        reached = setOf(robot),
    ).toList()

    val robots = positions.count { position ->
        this[position] == ROBOT
    }

    val shelters = positions.filter { position ->
        this[position] == SHELTER
    }

    return if (robots == 1 && shelters.size == 1) {
        val positionToCell = positions.withIndex().associate { [cell, position] ->
            position to cell
        }

        Compartment(
            moves = Direction.CARDINALS.associateWith { direction ->
                IntArray(positions.size) { cell ->
                    positionToCell[positions[cell].translateIn(direction)] ?: cell
                }
            },
            start = positionToCell.getValue(robot),
            shelter = positionToCell.getValue(shelters.single()),
        )
    } else {
        error("compartment of $robot must hold one robot and one shelter, but held $robots robots and ${shelters.size} shelters")
    }
}

private tailrec fun CharGrid.reachableFrom(frontier: List<Vector2>, reached: Set<Vector2>): Set<Vector2> {
    return if (frontier.isEmpty()) {
        reached
    } else {
        val next = frontier
            .flatMap(Vector2::orthogonals)
            .filter { neighbor -> neighbor !in reached && getOrDefault(neighbor, CRYSTAL) != CRYSTAL }
            .distinct()

        reachableFrom(
            frontier = next,
            reached = reached + next,
        )
    }
}

class Compartment(
    private val moves: Map<Direction, IntArray>,
    val start: Int,
    shelter: Int,
) {

    private val distances = distancesFrom(shelter)

    val bits = Int.SIZE_BITS - (distances.size - 1).countLeadingZeroBits()

    fun distanceFrom(cell: Int): Int {
        return distances[cell]
    }

    fun move(cell: Int, direction: Direction): Int {
        return moves.getValue(direction)[cell]
    }

    private fun distancesFrom(shelter: Int): IntArray {
        val size = moves.values.first().size

        return distancesFrom(
            frontier = listOf(shelter),
            distances = IntArray(size) { UNREACHED },
            distance = 0,
        )
    }

    private tailrec fun distancesFrom(frontier: List<Int>, distances: IntArray, distance: Int): IntArray {
        return if (frontier.isEmpty()) {
            distances
        } else {
            for (cell in frontier) {
                distances[cell] = distance
            }

            val next = frontier
                .flatMap(::neighborsOf)
                .filter { neighbor -> distances[neighbor] == UNREACHED }
                .distinct()

            distancesFrom(
                frontier = next,
                distances = distances,
                distance = distance + 1,
            )
        }
    }

    private fun neighborsOf(cell: Int): List<Int> {
        return moves.values.map { cells -> cells[cell] }
    }

    private companion object {
        private const val UNREACHED = -1
    }
}
