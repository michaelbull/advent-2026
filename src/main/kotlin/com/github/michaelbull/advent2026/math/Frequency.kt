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
    return eachCount()
        .entries
        .smallest(count, compareBy(Map.Entry<T, Int>::value))
        .map(Map.Entry<T, Int>::key)
}

private fun <T> Grouping<T, T>.mostCommon(count: Int): List<T> {
    return eachCount()
        .entries
        .largest(count, compareBy(Map.Entry<T, Int>::value))
        .map(Map.Entry<T, Int>::key)
}
