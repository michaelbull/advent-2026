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
    return selectByFrequency(count, Iterable<Map.Entry<T, Int>>::smallest)
}

private fun <T> Grouping<T, T>.mostCommon(count: Int): List<T> {
    return selectByFrequency(count, Iterable<Map.Entry<T, Int>>::largest)
}

private inline fun <T> Grouping<T, T>.selectByFrequency(
    count: Int,
    select: Iterable<Map.Entry<T, Int>>.(Int, Comparator<Map.Entry<T, Int>>) -> List<Map.Entry<T, Int>>,
): List<T> {
    return eachCount()
        .entries
        .select(count, compareBy(Map.Entry<T, Int>::value))
        .map(Map.Entry<T, Int>::key)
}
