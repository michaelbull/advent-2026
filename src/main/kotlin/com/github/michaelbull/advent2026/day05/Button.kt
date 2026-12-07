package com.github.michaelbull.advent2026.day05

import com.github.michaelbull.advent2026.math.pow

private const val DECIMAL = 10
private const val OCTAL = 8

private val OCTAL_LABEL = """(?<octal>oct)""".toRegex()
private val BACKSPACE_LABEL = """(?<backspace>bksp)""".toRegex()
private val MULTIPLY = """\*(?<factor>\d+)""".toRegex()
private val DIVIDE = """/(?<divisor>\d+)""".toRegex()
private val REPLACE = """(?<from>\d)->(?<to>\d)""".toRegex()
private val APPEND = """(?<digits>\d+)""".toRegex()
private val BUTTON = """\[(?:$OCTAL_LABEL|$BACKSPACE_LABEL|$MULTIPLY|$DIVIDE|$REPLACE|$APPEND)]""".toRegex()

fun String.toButton(): Button {
    return BUTTON.matchEntire(this)?.groups?.toButton()
        ?: throw IllegalArgumentException("unknown button: $this")
}

sealed interface Button {
    fun press(value: Long): Long
}

data class Append(val digits: Long, val scale: Long) : Button {
    override fun press(value: Long): Long {
        return value * scale + digits
    }
}

data class Multiply(val factor: Long) : Button {
    override fun press(value: Long): Long {
        return value * factor
    }
}

data class Divide(val divisor: Long) : Button {
    override fun press(value: Long): Long {
        return value / divisor
    }
}

data class Replace(val from: Long, val to: Long) : Button {
    override fun press(value: Long): Long {
        return value.mapDigits(DECIMAL) { digit ->
            if (digit == from) {
                to
            } else {
                digit
            }
        }
    }
}

data object Octal : Button {
    override fun press(value: Long): Long {
        return value.mapDigits(OCTAL) { it }
    }
}

data object Backspace : Button {
    override fun press(value: Long): Long {
        return value / DECIMAL
    }
}

private fun MatchGroupCollection.toButton(): Button {
    return if (get("octal") != null) {
        Octal
    } else if (get("backspace") != null) {
        Backspace
    } else if (get("factor") != null) {
        Multiply(factor = get("factor")!!.value.toLong())
    } else if (get("divisor") != null) {
        Divide(divisor = get("divisor")!!.value.toLong())
    } else if (get("from") != null) {
        Replace(
            from = get("from")!!.value.toLong(),
            to = get("to")!!.value.toLong(),
        )
    } else {
        get("digits")!!.value.toAppend()
    }
}

private fun String.toAppend(): Append {
    return Append(
        digits = toLong(),
        scale = DECIMAL.toLong().pow(length),
    )
}

private inline fun Long.mapDigits(radix: Int, transform: (Long) -> Long): Long {
    var remaining = this
    var place = 1L
    var result = 0L

    do {
        result += transform(remaining % radix) * place
        remaining /= radix
        place *= DECIMAL
    } while (remaining > 0)

    return result
}
