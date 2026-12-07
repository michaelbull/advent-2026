package com.github.michaelbull.advent2026.day03

import com.github.michaelbull.advent2026.math.Vector2
import com.github.michaelbull.advent2026.math.grid.BooleanGrid
import com.github.michaelbull.advent2026.math.grid.toBooleanGrid

private const val TREE = '#'

fun Sequence<String>.toForest(): Forest {
    return Forest(toBooleanGrid(TREE))
}

@JvmInline
value class Forest(
    private val grid: BooleanGrid,
) {

    inline fun countSquares(isEdge: (Vector2) -> Boolean): Int {
        val trees = trees()

        return trees.withIndex().sumOf { (val index, val corner = value) ->
            countSquaresFrom(corner, trees.subList(index + 1, trees.size), isEdge)
        }
    }

    inline fun countSquaresFrom(corner: Vector2, others: List<Vector2>, isEdge: (Vector2) -> Boolean): Int {
        return others.count { other ->
            val edge = other - corner
            isEdge(edge) && isSquare(corner, edge)
        }
    }

    fun trees(): List<Vector2> {
        return grid.truePositions().toList()
    }

    fun isSquare(corner: Vector2, edge: Vector2): Boolean {
        val normal = Vector2(x = -edge.y, y = edge.x)
        return isTree(corner + normal) && isTree(corner + edge + normal)
    }

    private fun isTree(position: Vector2): Boolean {
        return grid.getOrDefault(position, false)
    }
}

fun Vector2.isAxisAlignedEdge(): Boolean {
    return x > 0 && y == 0
}

fun Vector2.isAnyAngleEdge(): Boolean {
    return x > 0 && y >= 0
}
