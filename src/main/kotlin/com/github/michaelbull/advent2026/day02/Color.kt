package com.github.michaelbull.advent2026.day02

enum class Color(val symbol: Char) {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v');

    infix fun distanceTo(target: Color): Int {
        return (target.ordinal - ordinal - 1).mod(entries.size) + 1
    }
}

fun Char.toColor(): Color {
    return Color.entries.firstOrNull { it.symbol == this } ?: throw IllegalArgumentException("unknown color: $this")
}

fun Sequence<Color>.distanceFrom(start: Color): Int {
    return fold(start to 0) { [position, distance], target ->
        target to (distance + (position distanceTo target))
    }.second
}

fun List<Color>.furthestRouteFrom(start: Color): Sequence<Color> {
    val robot = Robot(
        position = start,
        instructions = groupingBy { it }.eachCount(),
    )

    return generateSequence(robot, Robot::moveFurthest)
        .drop(1)
        .map(Robot::position)
}
