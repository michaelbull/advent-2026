package com.github.michaelbull.advent2026.day04

fun Sequence<String>.toBarcodes(): Sequence<Barcode> {
    return map(::Barcode)
}

fun Sequence<Barcode>.join(): Barcode {
    return Barcode(joinToString(separator = "", transform = Barcode::colors))
}

@JvmInline
value class Barcode(
    val colors: String,
) {

    fun fewestInstructions(): Int {
        return (1..colors.length).first(::isRepeatedEvery)
    }

    private fun isRepeatedEvery(period: Int): Boolean {
        return (0..<period).all { instruction ->
            knownColorsPrintedBy(instruction, period).allEqual()
        }
    }

    private fun knownColorsPrintedBy(instruction: Int, period: Int): Sequence<Char> {
        return (instruction..<colors.length step period)
            .asSequence()
            .map(colors::get)
            .filter(::isKnown)
    }

    private fun isKnown(color: Char): Boolean {
        return color != UNKNOWN
    }

    private fun <T> Sequence<T>.allEqual(): Boolean {
        val first = firstOrNull()
        return all { it == first }
    }

    private companion object {
        private const val UNKNOWN = '?'
    }
}
