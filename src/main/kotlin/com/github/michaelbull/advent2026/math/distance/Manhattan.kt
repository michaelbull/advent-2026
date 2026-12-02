package com.github.michaelbull.advent2026.math.distance

import com.github.michaelbull.advent2026.math.Vector2
import com.github.michaelbull.advent2026.math.Vector3
import kotlin.math.abs

/**
 * Calculates the two-dimensional [Manhattan distance](https://en.wikipedia.org/wiki/Taxicab_geometry)
 * between [positions][Vector2] [p] and [q] in the [x][Vector2.x] and [y][Vector2.y] dimensions.
 */
fun manhattanDistance(p: Vector2, q: Vector2): Int {
    val delta = q - p
    return delta.manhattanDistance()
}

fun Vector2.manhattanDistance(): Int {
    return abs(x) + abs(y)
}

infix fun Vector2.manhattanDistanceTo(other: Vector2): Int {
    return manhattanDistance(this, other)
}

/**
 * Calculates the three-dimensional [Manhattan distance](https://en.wikipedia.org/wiki/Taxicab_geometry)
 * between [positions][Vector3] [p] and [q] in the [x][Vector3.x], [y][Vector3.y] and [z][Vector3.z] dimensions.
 */
fun manhattanDistance(p: Vector3, q: Vector3): Int {
    val delta = q - p
    return delta.manhattanDistance()
}

fun Vector3.manhattanDistance(): Int {
    return abs(x) + abs(y) + abs(z)
}

infix fun Vector3.manhattanDistanceTo(other: Vector3): Int {
    return manhattanDistance(this, other)
}
