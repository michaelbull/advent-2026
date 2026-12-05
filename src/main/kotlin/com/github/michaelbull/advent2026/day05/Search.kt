package com.github.michaelbull.advent2026.day05

data class Search(
    val reached: Set<Long>,
    val frontier: Set<Long>,
)

fun Long.toSearch(): Search {
    val values = setOf(this)

    return Search(
        reached = values,
        frontier = values,
    )
}

fun Search.expand(values: Set<Long>): Search {
    val next = values - reached

    return Search(
        reached = reached + next,
        frontier = next,
    )
}
