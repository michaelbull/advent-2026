package com.github.michaelbull.advent2026.day06

import com.github.michaelbull.advent2026.math.Vector2

typealias Light = Int

private val CONNECTIONS = """(\d+)-(\d+(?:,\d+)*)""".toRegex()

fun Sequence<String>.toLighting(): Lighting {
    val connections = buildMap {
        for (line in this@toLighting) {
            putConnections(line)
        }
    }

    return Lighting(connections)
}

@JvmInline
value class Lighting(
    private val connections: Map<Light, Set<Light>>,
) {

    fun middle(): Light {
        return middleOf(connections)
    }

    fun position(light: Light, anchors: Map<Light, Vector2>): Vector2 {
        val layout = layout()

        val [origin, first, second] = anchors.map(layout::anchorOf)

        val alignment = Alignment(
            origin = origin,
            first = first,
            second = second,
        )

        return alignment.align(layout.getValue(light))
    }

    private tailrec fun middleOf(remaining: Map<Light, Set<Light>>): Light {
        return if (remaining.size == 1) {
            remaining.keys.single()
        } else if (remaining.isNotEmpty()) {
            middleOf(withoutBorder(remaining))
        } else {
            throw IllegalArgumentException("grid has no middle light")
        }
    }

    private fun withoutBorder(remaining: Map<Light, Set<Light>>): Map<Light, Set<Light>> {
        val border = remaining.filterValues { neighbours -> neighbours.size < INTERIOR_CONNECTIONS }.keys

        return remaining
            .filterKeys { light -> light !in border }
            .mapValues { (val neighbours = value) -> neighbours - border }
    }

    private fun layout(): Map<Light, Vector2> {
        val corners = connections.filterValues { neighbours -> neighbours.size == CORNER_CONNECTIONS }.keys
        val origin = corners.first()
        val fromOrigin = distancesFrom(origin)
        val adjacent = (corners - origin).minBy(fromOrigin::getValue)

        val distances = CornerDistances(
            fromOrigin = fromOrigin,
            fromAdjacent = distancesFrom(adjacent),
            span = fromOrigin.getValue(adjacent),
        )

        return connections.keys.associateWith(distances::positionOf)
    }

    private fun distancesFrom(light: Light): Map<Light, Int> {
        return distancesFrom(
            frontier = setOf(light),
            distances = mapOf(light to 0),
            distance = 0,
        )
    }

    private tailrec fun distancesFrom(
        frontier: Set<Light>,
        distances: Map<Light, Int>,
        distance: Int,
    ): Map<Light, Int> {
        return if (frontier.isEmpty()) {
            distances
        } else {
            val next = buildSet {
                for (light in frontier) {
                    for (neighbour in connections.getValue(light)) {
                        if (neighbour !in distances) {
                            add(neighbour)
                        }
                    }
                }
            }

            distancesFrom(
                frontier = next,
                distances = distances + next.associateWith { distance + 1 },
                distance = distance + 1,
            )
        }
    }

    private companion object {
        private const val INTERIOR_CONNECTIONS = 4
        private const val CORNER_CONNECTIONS = 2
    }
}

private fun MutableMap<Light, MutableSet<Light>>.putConnections(line: String) {
    val match = CONNECTIONS.matchEntire(line)

    if (match != null) {
        val [light, connections] = match.destructured
        val from = light.toInt()

        for (to in connections.split(",").map(String::toInt)) {
            getOrPut(from, ::mutableSetOf).add(to)
            getOrPut(to, ::mutableSetOf).add(from)
        }
    } else {
        throw IllegalArgumentException("unknown connections: $line")
    }
}

private fun Map<Light, Vector2>.anchorOf(entry: Map.Entry<Light, Vector2>): Anchor {
    (val light = key, val target = value) = entry

    return Anchor(
        local = getValue(light),
        target = target,
    )
}
