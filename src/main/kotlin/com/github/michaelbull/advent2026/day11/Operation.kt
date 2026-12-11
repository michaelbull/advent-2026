package com.github.michaelbull.advent2026.day11

import kotlin.math.absoluteValue

private val ADD = """acc \+ (?<addend>-?\d+)""".toRegex()
private val SUBTRACT = """(?<minuend>-?\d+) - acc""".toRegex()
val OPERATION = """(?:$ADD|$SUBTRACT)""".toRegex()

fun MatchGroupCollection.toOperation(): Operation {
    return if (get("addend") != null) {
        Add(get("addend")!!.value.toLong())
    } else {
        Subtract(get("minuend")!!.value.toLong())
    }
}

sealed interface Operation {
    val reach: Long

    fun applyTo(acc: Long): Long
    fun imageOf(range: LongRange): LongRange
}

data class Add(
    val addend: Long,
) : Operation {

    override val reach: Long
        get() = addend.absoluteValue

    override fun applyTo(acc: Long): Long {
        return acc + addend
    }

    override fun imageOf(range: LongRange): LongRange {
        return (range.first + addend)..(range.last + addend)
    }
}

data class Subtract(
    val minuend: Long,
) : Operation {

    override val reach: Long
        get() = minuend.absoluteValue

    override fun applyTo(acc: Long): Long {
        return minuend - acc
    }

    override fun imageOf(range: LongRange): LongRange {
        return (minuend - range.last)..(minuend - range.first)
    }
}
