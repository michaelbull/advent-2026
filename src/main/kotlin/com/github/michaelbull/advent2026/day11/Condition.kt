package com.github.michaelbull.advent2026.day11

val CONDITION = """if acc (?<comparison>[<>]) (?<threshold>-?\d+)""".toRegex()

private val CONDITION_BY_COMPARISON = mapOf(
    "<" to ::LessThan,
    ">" to ::GreaterThan,
)

fun MatchGroupCollection.toCondition(): Condition {
    val comparison = get("comparison")?.value
    val threshold = get("threshold")?.value
    return comparison?.toCondition(threshold!!.toLong()) ?: Always
}

private fun String.toCondition(threshold: Long): Condition {
    val condition = CONDITION_BY_COMPARISON.getOrElse(this) {
        throw IllegalArgumentException("unknown comparison: $this")
    }

    return condition(threshold)
}

sealed interface Condition {
    val passing: LongRange
    val failing: LongRange

    fun passes(acc: Long): Boolean {
        return acc in passing
    }
}

data object Always : Condition {
    override val passing = Long.MIN_VALUE..Long.MAX_VALUE
    override val failing = LongRange.EMPTY
}

data class LessThan(
    val upper: Long,
) : Condition {

    override val passing: LongRange
        get() = Long.MIN_VALUE..<upper

    override val failing: LongRange
        get() = upper..Long.MAX_VALUE
}

data class GreaterThan(
    val lower: Long,
) : Condition {

    override val passing: LongRange
        get() = (lower + 1)..Long.MAX_VALUE

    override val failing: LongRange
        get() = Long.MIN_VALUE..lower
}
