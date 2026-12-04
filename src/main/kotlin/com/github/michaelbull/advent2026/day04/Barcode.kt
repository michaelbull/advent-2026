package com.github.michaelbull.advent2026.day04

typealias Barcode = String

private const val UNKNOWN = '?'

fun Barcode.fewestInstructions(): Int {
    return (1..length).first(::isRepeatedEvery)
}

private fun Barcode.isRepeatedEvery(period: Int): Boolean {
    return (0..<period).all { instruction ->
        knownColorsPrintedBy(instruction, period).allEqual()
    }
}

private fun Barcode.knownColorsPrintedBy(instruction: Int, period: Int): Sequence<Char> {
    return (instruction..<length step period)
        .asSequence()
        .map(::get)
        .filter(::isKnown)
}

private fun isKnown(color: Char): Boolean {
    return color != UNKNOWN
}

private fun <T> Sequence<T>.allEqual(): Boolean {
    val first = firstOrNull()
    return all { it == first }
}
