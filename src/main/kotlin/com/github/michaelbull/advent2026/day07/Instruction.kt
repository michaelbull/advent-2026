package com.github.michaelbull.advent2026.day07

import com.github.michaelbull.advent2026.math.Vector2

typealias Location = String

private val AT = """at (?<x>-?\d+),(?<y>-?\d+)""".toRegex()
private val FROM = """(?<offsetX>[+-]\d+),(?<offsetY>[+-]\d+) from (?<origin>[A-Z]+)""".toRegex()
private val BETWEEN = """between (?<first>[A-Z]+) and (?<second>[A-Z]+)""".toRegex()
private val INSTRUCTION = """(?<location>[A-Z]+) is (?:$AT|$FROM|$BETWEEN)""".toRegex()

fun String.toInstruction(): Instruction {
    return INSTRUCTION.matchEntire(this)
        ?.groups
        ?.toInstruction()
        ?: throw IllegalArgumentException("unknown instruction: $this")
}

sealed interface Instruction {
    val terms: Map<Location, Int>
    val constant: Vector2
}

data class At(
    val location: Location,
    val position: Vector2,
) : Instruction {

    override val terms: Map<Location, Int>
        get() = termsOf(location to 1)

    override val constant: Vector2
        get() = position
}

data class From(
    val location: Location,
    val origin: Location,
    val offset: Vector2,
) : Instruction {

    override val terms: Map<Location, Int>
        get() = termsOf(
            location to 1,
            origin to -1,
        )

    override val constant: Vector2
        get() = offset
}

data class Between(
    val location: Location,
    val first: Location,
    val second: Location,
) : Instruction {

    override val terms: Map<Location, Int>
        get() = termsOf(
            location to 2,
            first to -1,
            second to -1,
        )

    override val constant: Vector2
        get() = Vector2.ZERO
}

private fun termsOf(vararg terms: Pair<Location, Int>): Map<Location, Int> {
    return buildMap {
        for ([location, coefficient] in terms) {
            merge(location, coefficient, Int::plus)
        }
    }
}

private fun MatchGroupCollection.toInstruction(): Instruction {
    val location = get("location")!!.value

    return when {
        get("x") != null -> At(
            location = location,
            position = Vector2(
                x = get("x")!!.value.toInt(),
                y = get("y")!!.value.toInt(),
            ),
        )

        get("origin") != null -> From(
            location = location,
            origin = get("origin")!!.value,
            offset = Vector2(
                x = get("offsetX")!!.value.toInt(),
                y = get("offsetY")!!.value.toInt(),
            ),
        )

        else -> Between(
            location = location,
            first = get("first")!!.value,
            second = get("second")!!.value,
        )
    }
}
