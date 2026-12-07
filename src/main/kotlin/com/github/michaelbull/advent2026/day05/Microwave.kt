package com.github.michaelbull.advent2026.day05

import java.util.BitSet

fun Sequence<String>.toMicrowave(): Microwave {
    val buttons = single()
        .split(" ")
        .map(String::toButton)

    return Microwave(buttons)
}

@JvmInline
value class Microwave(
    private val buttons: List<Button>,
) {

    fun sumReachableWithin(presses: Int): Long {
        return generateSequence(INITIAL_SEARCH, ::expand)
            .elementAt(presses)
            .reached
            .sum()
    }

    fun sumReachableOnDisplay(): Long {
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

    private fun expand(search: Search): Search {
        val pressed = buildSet {
            for (value in search.frontier) {
                for (button in buttons) {
                    add(button.press(value))
                }
            }
        }

        return search.expand(pressed)
    }

    private tailrec fun fill(
        reached: BitSet,
        queue: IntArray,
        head: Int,
        tail: Int,
    ) {
        if (head < tail) {
            val value = queue[head]

            val nextTail = buttons.fold(tail) { end, button ->
                val pressed = pressOnDisplay(button, value)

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
    }

    private fun pressOnDisplay(button: Button, value: Int): Int {
        val pressed = button.press(value.toLong())

        return if (pressed in DISPLAY_VALUES) {
            pressed.toInt()
        } else {
            value
        }
    }

    private companion object {
        private const val INITIAL_VALUE = 0
        private val INITIAL_SEARCH = INITIAL_VALUE.toLong().toSearch()

        private const val DISPLAY_SIZE = 10_000
        private val DISPLAY_VALUES = 0..<DISPLAY_SIZE
    }
}
