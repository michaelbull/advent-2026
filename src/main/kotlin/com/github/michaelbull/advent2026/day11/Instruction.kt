package com.github.michaelbull.advent2026.day11

private val INSTRUCTION = """acc = $OPERATION(?: $CONDITION)?""".toRegex()

fun String.toInstruction(): Instruction {
    return INSTRUCTION.matchEntire(this)
        ?.groups
        ?.toInstruction()
        ?: throw IllegalArgumentException("unknown instruction: $this")
}

data class Instruction(
    val operation: Operation,
    val condition: Condition,
) {

    fun execute(acc: Long): Long {
        return if (condition.passes(acc)) {
            operation.applyTo(acc)
        } else {
            acc
        }
    }
}

private fun MatchGroupCollection.toInstruction(): Instruction {
    return Instruction(
        operation = toOperation(),
        condition = toCondition(),
    )
}
