package com.github.michaelbull.advent2026.math

import kotlin.math.abs

/**
 * Calculates the midpoint of [left] and [right] without the overflow of `(left + right) / 2`.
 */
fun safeMidpoint(left: Int, right: Int): Int {
    return (left and right) + ((left xor right) shr 1)
}

/**
 * Calculates the [greatest common divisor](https://en.wikipedia.org/wiki/Greatest_common_divisor)
 * of [a] and [b].
 */
tailrec fun greatestCommonDivisor(a: Long, b: Long): Long {
    return if (b == 0L) {
        a
    } else {
        greatestCommonDivisor(b, a % b)
    }
}

fun Iterable<Long>.greatestCommonDivisor(): Long {
    return reduce(::greatestCommonDivisor)
}

fun Sequence<Long>.greatestCommonDivisor(): Long {
    return reduce(::greatestCommonDivisor)
}

/**
 * Calculates the [least common multiple](https://en.wikipedia.org/wiki/Least_common_multiple)
 * of [a] and [b]. Divides before it multiplies, so the result overflows only if the
 * least common multiple itself is out of range.
 */
fun leastCommonMultiple(a: Long, b: Long): Long {
    return abs((a / greatestCommonDivisor(a, b)) * b)
}

fun Iterable<Long>.leastCommonMultiple(): Long {
    return reduce(::leastCommonMultiple)
}

fun Sequence<Long>.leastCommonMultiple(): Long {
    return reduce(::leastCommonMultiple)
}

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
 * Raises this number to the power of [exponent] with exact [Long] multiplication.
 */
fun Long.pow(exponent: Int): Long {
    require(exponent >= 0) { "exponent must be non-negative, but was $exponent" }
    return (1..exponent).fold(1L) { result, _ -> result * this }
}
