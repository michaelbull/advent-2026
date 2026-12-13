package com.github.michaelbull.advent2026.day12

import java.util.PriorityQueue

private const val UNREACHABLE = Long.MAX_VALUE

inline fun <T> List<T>.toAdjacencies(neighborsOf: (T) -> List<Pair<T, Long>>): List<Adjacency> {
    val itemToNode = withIndex().associate { [node, item] -> item to node }
    val edges = map(neighborsOf)

    return edges.map { targets ->
        Adjacency(
            targets = targets.toNodes(itemToNode),
            costs = targets.toCosts(),
        )
    }
}

fun <T> List<Pair<T, Long>>.toNodes(itemToNode: Map<T, Int>): IntArray {
    return IntArray(size) { edge ->
        val [target, _] = this[edge]
        itemToNode.getValue(target)
    }
}

fun <T> List<Pair<T, Long>>.toCosts(): LongArray {
    return LongArray(size) { edge ->
        val [_, cost] = this[edge]
        cost
    }
}

fun List<Adjacency>.distancesBetween(nodeToDoorway: Map<Int, Doorway>): Map<Doorway, Distances> {
    return nodeToDoorway.entries.associate { (val node = key, val doorway = value) ->
        val steps = stepsFrom(node)

        val reachable = nodeToDoorway.entries
            .filter { (val target = key) -> target != node && steps[target] != UNREACHABLE }
            .associate { (val target = key, val exit = value) -> exit to steps[target] }

        doorway to reachable
    }
}

private fun List<Adjacency>.stepsFrom(source: Int): LongArray {
    val steps = LongArray(size) { UNREACHABLE }
    val queue = PriorityQueue(compareBy(Pair<Int, Long>::second))

    steps[source] = 0
    queue += source to 0L

    while (queue.isNotEmpty()) {
        val [node, distance] = queue.poll()

        if (distance != steps[node]) continue

        val adjacency = this[node]

        for (edge in adjacency.edges) {
            val target = adjacency.targetAt(edge)
            val candidate = distance + adjacency.costAt(edge)

            if (candidate < steps[target]) {
                steps[target] = candidate
                queue += target to candidate
            }
        }
    }

    return steps
}

class Adjacency(
    targets: IntArray,
    costs: LongArray,
) {

    private val targets = targets.copyOf()
    private val costs = costs.copyOf()

    init {
        require(this.targets.size == this.costs.size) {
            "targets and costs must have the same size, but had ${this.targets.size} and ${this.costs.size}"
        }
    }

    val edges: IntRange
        get() = targets.indices

    fun targetAt(edge: Int): Int {
        return targets[edge]
    }

    fun costAt(edge: Int): Long {
        return costs[edge]
    }
}
