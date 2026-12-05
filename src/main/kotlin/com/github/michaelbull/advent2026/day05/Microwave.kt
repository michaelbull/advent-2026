package com.github.michaelbull.advent2026.day05

import java.util.BitSet

typealias Microwave = List<Button>

private const val INITIAL_VALUE = 0
private val INITIAL_SEARCH = INITIAL_VALUE.toLong().toSearch()

private const val DISPLAY_SIZE = 10_000
private val DISPLAY_VALUES = 0..<DISPLAY_SIZE

fun Sequence<String>.toMicrowave(): Microwave {
    return single()
        .split(" ")
        .map(String::toButton)
}

fun Microwave.sumReachableWithin(presses: Int): Long {
    return generateSequence(INITIAL_SEARCH, ::expand)
        .elementAt(presses)
        .reached
        .sum()
}

fun Microwave.sumReachableOnDisplay(): Long {
    val reached = BitSet(DISPLAY_SIZE)
    val queue = IntArray(DISPLAY_SIZE)

    reached.set(INITIAL_VALUE)
    queue[0] = INITIAL_VALUE

    fill(
        reached = reached,
        queue = queue,
        head = 0,
        tail = 1,
    )

    return DISPLAY_VALUES.sumOf { value ->
        if (reached[value]) {
            value.toLong()
        } else {
            0L
        }
    }
}

private fun Microwave.expand(search: Search): Search {
    val pressed = buildSet {
        for (value in search.frontier) {
            for (button in this@expand) {
                add(button.press(value))
            }
        }
    }

    return search.expand(pressed)
}

private tailrec fun Microwave.fill(
    reached: BitSet,
    queue: IntArray,
    head: Int,
    tail: Int,
) {
    if (head >= tail) return

    val value = queue[head]

    val nextTail = fold(tail) { end, button ->
        val pressed = button.pressOnDisplay(value)

        if (reached[pressed]) {
            end
        } else {
            reached.set(pressed)
            queue[end] = pressed
            end + 1
        }
    }

    fill(
        reached = reached,
        queue = queue,
        head = head + 1,
        tail = nextTail,
    )
}

private fun Button.pressOnDisplay(value: Int): Int {
    val pressed = press(value.toLong())

    return if (pressed in DISPLAY_VALUES) {
        pressed.toInt()
    } else {
        value
    }
}
