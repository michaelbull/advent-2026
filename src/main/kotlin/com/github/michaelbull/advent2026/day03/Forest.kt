package com.github.michaelbull.advent2026.day03

import com.github.michaelbull.advent2026.math.Vector2
import com.github.michaelbull.advent2026.math.grid.BooleanGrid
import com.github.michaelbull.advent2026.math.grid.toBooleanGrid

typealias Forest = BooleanGrid

private const val TREE = '#'

fun Sequence<String>.toForest(): Forest {
    return toBooleanGrid(TREE)
}

fun Vector2.isAxisAlignedEdge(): Boolean {
    return x > 0 && y == 0
}

fun Vector2.isAnyAngleEdge(): Boolean {
    return x > 0 && y >= 0
}

inline fun Forest.countSquares(isEdge: (Vector2) -> Boolean): Int {
    val trees = truePositions().toList()

    return trees.withIndex().sumOf { (index, corner) ->
        trees.subList(index + 1, trees.size).count { other ->
            val edge = other - corner
            isEdge(edge) && isSquare(corner, edge)
        }
    }
}

fun Forest.isSquare(corner: Vector2, edge: Vector2): Boolean {
    val normal = Vector2(-edge.y, edge.x)
    return isTree(corner + normal) && isTree(corner + edge + normal)
}

private fun Forest.isTree(position: Vector2): Boolean {
    return getOrDefault(position, false)
}
