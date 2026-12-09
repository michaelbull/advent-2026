package com.github.michaelbull.advent2026.day09

import com.github.michaelbull.advent2026.math.Vector2

@JvmInline
value class Deduction(
    private val positionToCandidates: Map<Vector2, Set<Trace>>,
) {

    fun deduced(): Map<Vector2, Trace> {
        val candidates = positionToCandidates.toMutableMap()
        candidates.narrow(candidates.keys)
        return candidates.decided()
    }

    fun repaired(): Map<Vector2, Trace>? {
        val candidates = positionToCandidates.toMutableMap()
        candidates.settle(candidates.keys)

        return if (candidates.values.all(::isDecided)) {
            candidates.decided()
        } else {
            null
        }
    }

    private fun MutableMap<Vector2, Set<Trace>>.narrow(positions: Collection<Vector2>) {
        val pending = ArrayDeque(positions)

        while (pending.isNotEmpty()) {
            val position = pending.removeFirst()
            val fitting = this fittingAt position

            if (fitting != get(position)) {
                put(position, fitting)
                pending += neighboursOf(position)
            }
        }
    }

    private tailrec fun MutableMap<Vector2, Set<Trace>>.settle(positions: Collection<Vector2>) {
        narrow(positions)

        val unlooped = unlooped()

        if (unlooped.isNotEmpty()) {
            putAll(unlooped)
            settle(unlooped.keys.flatMap(::neighboursOf))
        }
    }

    private fun Map<Vector2, Set<Trace>>.decided(): Map<Vector2, Trace> {
        return buildMap {
            for ((val position = key, val candidates = value) in this@decided) {
                if (isDecided(candidates)) {
                    put(position, candidates.single())
                }
            }
        }
    }

    private fun Map<Vector2, Set<Trace>>.unlooped(): Map<Vector2, Set<Trace>> {
        return buildMap {
            for ((val position = key, val candidates = value) in this@unlooped) {
                val unlooped = this@unlooped.unloopedAt(position, candidates)

                if (unlooped != candidates) {
                    put(position, unlooped)
                }
            }
        }
    }

    private fun Map<Vector2, Set<Trace>>.unloopedAt(end: Vector2, candidates: Set<Trace>): Set<Trace> {
        val forced = forcedSideOf(candidates)

        return if (isDecided(candidates) || forced == null) {
            candidates
        } else {
            val chain = chainFrom(end, forced)

            if (chain.length < size) {
                candidates.filterTo(Trace.none()) { trace -> !chain.closesAt(end, trace) }
            } else {
                candidates
            }
        }
    }

    private fun forcedSideOf(candidates: Set<Trace>): Side? {
        return Side.entries.singleOrNull { side ->
            candidates.all { trace -> trace.connects(side) }
        }
    }

    private fun Map<Vector2, Set<Trace>>.chainFrom(end: Vector2, side: Side): Chain {
        return chainFrom(end + side.offset, side.opposite, 2)
    }

    private tailrec fun Map<Vector2, Set<Trace>>.chainFrom(position: Vector2, entry: Side, length: Int): Chain {
        val candidates = getValue(position)

        return if (isDecided(candidates)) {
            val exit = candidates.single().sides.single { side -> side != entry }
            chainFrom(position + exit.offset, exit.opposite, length + 1)
        } else {
            Chain(end = position, length = length)
        }
    }

    private fun isDecided(candidates: Set<Trace>): Boolean {
        return candidates.size == 1
    }

    private data class Chain(
        val end: Vector2,
        val length: Int,
    ) {

        fun closesAt(position: Vector2, trace: Trace): Boolean {
            return trace.sides.any { side -> position + side.offset == end }
        }
    }

    private fun neighboursOf(position: Vector2): List<Vector2> {
        return Side.entries
            .map { side -> position + side.offset }
            .filter(positionToCandidates::containsKey)
    }

    private infix fun Map<Vector2, Set<Trace>>.fittingAt(position: Vector2): Set<Trace> {
        return getValue(position).filterTo(Trace.none()) { trace ->
            fits(position, trace)
        }
    }

    private fun Map<Vector2, Set<Trace>>.fits(position: Vector2, trace: Trace): Boolean {
        return Side.entries.all { side ->
            trace.connects(side) in connectionsToward(position + side.offset, side.opposite)
        }
    }

    private fun Map<Vector2, Set<Trace>>.connectionsToward(position: Vector2, side: Side): Set<Boolean> {
        val traces = get(position)

        return if (traces != null) {
            traces.mapTo(mutableSetOf()) { trace -> trace.connects(side) }
        } else {
            setOf(false)
        }
    }
}
