package com.github.michaelbull.advent2026.day12

import com.github.michaelbull.advent2026.math.Direction

const val NO_DOORWAY = -1

class Layout(
    val span: Long,
    distances: Map<Doorway, Distances>,
) {

    private val distances = distances
        .filterValues(Distances::isNotEmpty)
        .mapValues { (val targets = value) -> targets.toMap() }

    val doorways = this.distances.keys.toList()

    private val doorwayToIndex = doorways.withIndex().associate { [index, doorway] ->
        doorway to index
    }

    private val targets = doorways.map { doorway ->
        this.distances.getValue(doorway).keys.map(doorwayToIndex::getValue).toIntArray()
    }

    private val costs = doorways.map { doorway ->
        this.distances.getValue(doorway).values.toLongArray()
    }

    fun indexOf(doorway: Doorway): Int {
        return doorwayToIndex.getOrDefault(doorway, NO_DOORWAY)
    }

    fun edgeCountOf(index: Int): Int {
        return targets[index].size
    }

    fun targetOf(index: Int, edge: Int): Int {
        return targets[index][edge]
    }

    fun costOf(index: Int, edge: Int): Long {
        return costs[index][edge]
    }

    fun fewestSteps(from: Direction, to: Direction): Long {
        return distances
            .filterKeys { doorway -> doorway.side == from }
            .values
            .flatMap { targets -> targets.filterKeys { doorway -> doorway.side == to }.values }
            .minOrNull()
            ?: error("no path from $from to $to")
    }
}
