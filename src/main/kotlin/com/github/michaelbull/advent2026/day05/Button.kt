package com.github.michaelbull.advent2026.day05

private const val DECIMAL = 10
private const val OCTAL = 8

fun String.toButton(): Button {
    val label = removeSurrounding(prefix = "[", suffix = "]")

    return when {
        label == "oct" -> Octal
        label == "bksp" -> Backspace
        label.startsWith('*') -> Multiply(factor = label.drop(1).toLong())
        label.startsWith('/') -> Divide(divisor = label.drop(1).toLong())
        label.contains("->") -> label.toReplace()
        label.all(Char::isDigit) -> label.toAppend()
        else -> throw IllegalArgumentException("unknown button: $this")
    }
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

private fun String.toReplace(): Replace {
    val [from, to] = split("->")

    return Replace(
        from = from.single().digitToInt().toLong(),
        to = to.single().digitToInt().toLong(),
    )
}

private fun String.toAppend(): Append {
    return Append(
        digits = toLong(),
        scale = (1..length).fold(1L) { scale, _ -> scale * DECIMAL },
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
