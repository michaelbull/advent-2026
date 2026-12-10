package com.github.michaelbull.advent2026.day10

import com.github.michaelbull.advent2026.math.grid.CharGrid
import com.github.michaelbull.advent2026.math.grid.toCharGrid

private const val ROBOT = '@'

private val ROW = """[.#@S]+""".toRegex()

fun Sequence<String>.toRegions() = sequence {
    var rows = mutableListOf<String>()

    for (line in this@toRegions) {
        if (line.isEmpty()) {
            yield(Region(rows.toCharGrid()))
            rows = mutableListOf()
        } else if (ROW.matches(line)) {
            rows += line
        } else {
            throw IllegalArgumentException("unknown row: $line")
        }
    }

    if (rows.isNotEmpty()) {
        yield(Region(rows.toCharGrid()))
    }
}

@JvmInline
value class Region(
    private val grid: CharGrid,
) {

    fun fewestInstructions(): Int {
        return compartments().sumOf { compartment ->
            compartment.distanceFrom(compartment.start)
        }
    }

    fun fewestBroadcasts(): Int {
        return Broadcast(compartments()).fewestInstructions()
    }

    private fun compartments(): List<Compartment> {
        return grid
            .positions()
            .filter { position -> grid[position] == ROBOT }
            .map(grid::toCompartment)
    }
}
