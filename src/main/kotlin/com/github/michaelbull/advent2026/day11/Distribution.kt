package com.github.michaelbull.advent2026.day11

import java.util.SortedMap
import java.util.TreeMap

class Distribution(
    private val segments: List<Segment>,
) {

    fun after(instruction: Instruction): Distribution {
        (val operation, val condition) = instruction
        (val passing, val failing) = condition

        val applied = segments.mapNotNull { segment ->
            segment.within(passing)?.movedBy(operation)
        }

        val skipped = segments.mapNotNull { segment ->
            segment.within(failing)
        }

        return Distribution(combined(applied + skipped))
    }

    fun inputsReaching(value: Long): Long {
        val index = segments.indexOfFirst { segment ->
            value in segment.range
        }

        return if (index != -1) {
            segments[index].inputs
        } else {
            0
        }
    }

    private fun Segment.within(bounds: LongRange): Segment? {
        val overlap = range intersect bounds

        return if (!overlap.isEmpty()) {
            copy(range = overlap)
        } else {
            null
        }
    }

    private fun Segment.movedBy(operation: Operation): Segment {
        return copy(range = operation.imageOf(range))
    }

    private fun combined(images: List<Segment>): List<Segment> {
        val deltas = deltasOf(images)
        val counts = deltas.values.runningReduce(Long::plus)

        return deltas.keys
            .zipWithNext { start, end -> start..<end }
            .zip(counts) { range, inputs -> Segment(range = range, inputs = inputs) }
            .filter { segment -> segment.inputs != 0L }
    }

    private fun deltasOf(images: List<Segment>): SortedMap<Long, Long> {
        val deltas = TreeMap<Long, Long>()

        for ((val range, val inputs) in images) {
            deltas.merge(range.first, inputs, ::nonZeroSum)
            deltas.merge(range.last + 1, -inputs, ::nonZeroSum)
        }

        return deltas
    }

    private fun nonZeroSum(first: Long, second: Long): Long? {
        val sum = first + second

        return if (sum != 0L) {
            sum
        } else {
            null
        }
    }

    private infix fun LongRange.intersect(other: LongRange): LongRange {
        return maxOf(first, other.first)..minOf(last, other.last)
    }
}
