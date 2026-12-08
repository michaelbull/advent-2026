package com.github.michaelbull.advent2026.day08

import com.github.michaelbull.advent2026.math.triangular
import com.github.michaelbull.advent2026.math.triangularRoot

private val CHALLENGE = """Seed: ([a-z]+)\nPassword start: (\d+)\nPassword length: (\d+)""".toRegex()

fun Sequence<String>.toChallenge(): Challenge {
    val input = joinToString(separator = "\n")

    return CHALLENGE.matchEntire(input)?.toChallenge()
        ?: throw IllegalArgumentException("unknown challenge: $input")
}

data class Challenge(
    val seed: String,
    val start: Long,
    val length: Int,
) {

    fun password(): String {
        val from = start - 1

        return CharArray(length) { offset ->
            letterAt(from + offset)
        }.concatToString()
    }

    private tailrec fun letterAt(index: Long): Char {
        return if (index < seed.length) {
            seed[index.toInt()]
        } else {
            val step = triangularRoot(index - seed.length) + 1
            val copyStart = seed.length + triangular(step - 1)
            val source = (2 * step - 2) - (index - copyStart)
            letterAt(source)
        }
    }
}

private fun MatchResult.toChallenge(): Challenge {
    val [seed, start, length] = destructured

    return Challenge(
        seed = seed,
        start = start.toLong(),
        length = length.toInt(),
    )
}
