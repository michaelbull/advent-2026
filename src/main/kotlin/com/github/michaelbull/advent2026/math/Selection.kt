package com.github.michaelbull.advent2026.math

import java.util.PriorityQueue

/**
 * Selects the [count] smallest elements according to [comparator], in ascending order.
 *
 * Keeps a heap of at most [count] elements, so it runs in `O(n log count)` time and
 * `O(count)` space instead of sorting every element.
 */
fun <T> Iterable<T>.smallest(count: Int, comparator: Comparator<T>): List<T> {
    require(count >= 0) { "count must be non-negative, but was $count" }

    val heap = PriorityQueue(comparator.reversed())

    for (element in this) {
        heap.add(element)

        if (heap.size > count) {
            heap.poll()
        }
    }

    return List(heap.size) { heap.poll() }.asReversed()
}

/**
 * Selects the [count] largest elements according to [comparator], in ascending order.
 *
 * Keeps a heap of at most [count] elements, so it runs in `O(n log count)` time and
 * `O(count)` space instead of sorting every element.
 */
fun <T> Iterable<T>.largest(count: Int, comparator: Comparator<T>): List<T> {
    return smallest(count, comparator.reversed()).asReversed()
}
