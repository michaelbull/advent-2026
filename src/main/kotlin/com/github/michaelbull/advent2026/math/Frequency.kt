package com.github.michaelbull.advent2026.math

fun <T> Iterable<T>.leastCommon(count: Int): List<T> {
    return groupingBy { it }.leastCommon(count)
}

fun <T> Sequence<T>.leastCommon(count: Int): List<T> {
    return groupingBy { it }.leastCommon(count)
}

fun <T> Iterable<T>.mostCommon(count: Int): List<T> {
    return groupingBy { it }.mostCommon(count)
}

fun <T> Sequence<T>.mostCommon(count: Int): List<T> {
    return groupingBy { it }.mostCommon(count)
}

private fun <T> Grouping<T, T>.leastCommon(count: Int): List<T> {
    return rankedByFrequency().take(count)
}

private fun <T> Grouping<T, T>.mostCommon(count: Int): List<T> {
    return rankedByFrequency().takeLast(count)
}

private fun <T> Grouping<T, T>.rankedByFrequency(): List<T> {
    return eachCount()
        .entries
        .sortedBy(Map.Entry<T, Int>::value)
        .map(Map.Entry<T, Int>::key)
}
