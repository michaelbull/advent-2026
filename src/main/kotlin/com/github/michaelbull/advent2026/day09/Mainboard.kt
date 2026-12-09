package com.github.michaelbull.advent2026.day09

import com.github.michaelbull.advent2026.math.Vector2
import com.github.michaelbull.advent2026.math.grid.CharGrid
import com.github.michaelbull.advent2026.math.grid.toCharGrid
import java.util.EnumSet

fun Sequence<String>.toMainboard(): Mainboard {
    return Mainboard(toCharGrid())
}

@JvmInline
value class Mainboard(
    private val grid: CharGrid,
) {

    fun deduce(): Map<Vector2, Trace> {
        return Deduction(positionToCandidates()).deduced()
    }

    fun repair(): Map<Vector2, Trace> {
        return Deduction(positionToCandidates()).repaired()
            ?: error("mainboard cannot be repaired")
    }

    private fun positionToCandidates(): Map<Vector2, Set<Trace>> {
        return grid
            .asSequence()
            .filter { [_, symbol] -> symbol != OBSTRUCTION }
            .associate { [position, symbol] -> position to symbol.toCandidates() }
    }

    private fun Char.toCandidates(): Set<Trace> {
        return if (this == DAMAGED) {
            Trace.ALL
        } else {
            EnumSet.of(toTrace())
        }
    }

    private companion object {
        private const val OBSTRUCTION = '#'
        private const val DAMAGED = '.'
    }
}
