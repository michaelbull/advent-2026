package com.github.michaelbull.advent2026.day09

import com.github.michaelbull.advent2026.day09.Side.BOTTOM
import com.github.michaelbull.advent2026.day09.Side.LEFT
import com.github.michaelbull.advent2026.day09.Side.RIGHT
import com.github.michaelbull.advent2026.day09.Side.TOP
import com.github.michaelbull.advent2026.math.Vector2
import java.util.EnumSet

private val TRACES_BY_SYMBOL = Trace.entries.associateBy(Trace::symbol)

fun Char.toTrace(): Trace {
    return TRACES_BY_SYMBOL.getOrElse(this) {
        throw IllegalArgumentException("unknown trace: $this")
    }
}

fun Map<Vector2, Trace>.printTime(): Long {
    return entries.sumOf { (val position = key, val trace = value) ->
        trace.printTimeAt(position)
    }
}

enum class Trace(
    val symbol: Char,
    val basePrintTime: Long,
    val sides: Set<Side>,
) {
    VERTICAL('|', 2, TOP, BOTTOM),
    HORIZONTAL('-', 3, LEFT, RIGHT),
    BOTTOM_RIGHT('F', 5, BOTTOM, RIGHT),
    BOTTOM_LEFT('7', 7, BOTTOM, LEFT),
    TOP_RIGHT('L', 11, TOP, RIGHT),
    TOP_LEFT('J', 13, TOP, LEFT);

    constructor(symbol: Char, basePrintTime: Long, vararg sides: Side) : this(
        symbol = symbol,
        basePrintTime = basePrintTime,
        sides = sides.toCollection(Side.none()),
    )

    fun connects(side: Side): Boolean {
        return side in sides
    }

    fun printTimeAt(position: Vector2): Long {
        return basePrintTime * positionFactor(position)
    }

    private fun positionFactor(position: Vector2): Long {
        return (position.x * 1000L) + position.y + 1L
    }

    companion object {
        val ALL: Set<Trace> = EnumSet.allOf(Trace::class.java)

        fun none(): MutableSet<Trace> {
            return EnumSet.noneOf(Trace::class.java)
        }
    }
}
