package com.github.michaelbull.advent2026.day10

import com.github.michaelbull.advent2026.math.Direction

class Broadcast(
    private val compartments: List<Compartment>,
) {

    private val offsets = compartments.runningFold(0) { offset, compartment ->
        offset + compartment.bits
    }

    init {
        require(offsets.last() < Long.SIZE_BITS) {
            "compartments must fit in ${Long.SIZE_BITS} bits, but was ${offsets.last()}"
        }
    }

    fun fewestInstructions(): Int {
        val start = compartments.foldIndexed(0L) { index, state, compartment ->
            state.with(index, compartment.start)
        }

        val costs = hashMapOf(start to 0)
        val buckets = mutableListOf<ArrayDeque<Long>>()
        buckets.enqueue(start, distanceOf(start))

        var priority = 0
        var fewest = UNSOLVED

        while (fewest == UNSOLVED) {
            val bucket = buckets.getOrNull(priority)

            if (!bucket.isNullOrEmpty()) {
                val state = bucket.removeLast()
                val distance = distanceOf(state)
                val cost = priority - distance

                if (cost == costs.getValue(state)) {
                    if (distance == 0) {
                        fewest = cost
                    } else {
                        for (direction in Direction.CARDINALS) {
                            val next = state.moved(direction)
                            val known = costs[next]

                            if (known == null || cost + 1 < known) {
                                costs[next] = cost + 1
                                buckets.enqueue(next, cost + 1 + distanceOf(next))
                            }
                        }
                    }
                }
            } else if (priority < buckets.size) {
                priority++
            } else {
                error("robots cannot all reach a shelter")
            }
        }

        return fewest
    }

    private fun MutableList<ArrayDeque<Long>>.enqueue(state: Long, priority: Int) {
        while (size <= priority) {
            add(ArrayDeque())
        }

        this[priority].addLast(state)
    }

    private fun distanceOf(state: Long): Int {
        return compartments.withIndex().maxOf { (val index, val compartment = value) ->
            compartment.distanceFrom(state.cellOf(index))
        }
    }

    private fun Long.moved(direction: Direction): Long {
        return compartments.foldIndexed(0L) { index, state, compartment ->
            state.with(index, compartment.move(cellOf(index), direction))
        }
    }

    private fun Long.cellOf(index: Int): Int {
        val mask = (1L shl compartments[index].bits) - 1
        return ((this ushr offsets[index]) and mask).toInt()
    }

    private fun Long.with(index: Int, cell: Int): Long {
        return this or (cell.toLong() shl offsets[index])
    }

    private companion object {
        private const val UNSOLVED = -1
    }
}
