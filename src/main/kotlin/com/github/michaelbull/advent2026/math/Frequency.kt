package com.github.michaelbull.advent2026.math

fun <T> Iterable<T>.mostCommon(count: Int): List<T> {
    return rankedByFrequency().takeLast(count)
}

fun <T> Iterable<T>.leastCommon(count: Int): List<T> {
    return rankedByFrequency().take(count)
}

private fun <T> Iterable<T>.rankedByFrequency(): List<T> {
    return groupingBy { it }
        .eachCount()
        .entries
        .sortedBy(Map.Entry<T, Int>::value)
        .map(Map.Entry<T, Int>::key)
}
