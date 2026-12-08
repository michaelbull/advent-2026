package com.github.michaelbull.advent2026.math

import kotlin.math.max
import kotlin.math.sqrt

/**
 * Calculates the [triangular number](https://en.wikipedia.org/wiki/Triangular_number) of [n].
 */
fun triangular(n: Int): Int {
    return (n * (n + 1)) / 2
}

/**
 * Calculates the [triangular number](https://en.wikipedia.org/wiki/Triangular_number) of [n].
 */
fun triangular(n: Long): Long {
    return (n * (n + 1)) / 2
}

/**
 * Returns the largest number whose [triangular] number is at most [n], the inverse of [triangular].
 *
 * Estimates the root with floating-point arithmetic, then corrects the estimate with exact
 * [Long] arithmetic, so the result is exact even where a [Double] cannot hold [n] exactly.
 */
fun triangularRoot(n: Long): Long {
    require(n >= 0) { "n must be non-negative, but was $n" }

    val estimate = ((sqrt(8.0 * n + 1) - 1) / 2).toLong()
    val above = generateSequence(max(estimate - 1, 0), Long::inc).first { root -> triangular(root) > n }

    return above - 1
}
