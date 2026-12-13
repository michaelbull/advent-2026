package com.github.michaelbull.advent2026.day12

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

fun Sequence<String>.toSchematic(): Schematic {
    val lines = filter(String::isNotEmpty).toList()
    val size = lines[1].length

    val roomsByName = lines
        .chunked(1 + size + size)
        .map { chunk -> chunk.toRoom(size) }
        .associateBy(Room::name)

    return Schematic(roomsByName)
}

class Schematic(
    private val roomsByName: Map<Char, Room>,
) {

    operator fun get(name: Char): Room {
        return roomsByName.getOrElse(name) {
            throw IllegalArgumentException("unknown room: $name")
        }
    }

    suspend fun expand(expansions: Int) = coroutineScope {
        val mundane = roomsByName
            .mapValues { (val room = value) -> deployMundaneAsync(room) }
            .awaitValues()

        (1..expansions).fold(mundane) { layouts, _ ->
            roomsByName
                .mapValues { (val room = value) -> deployRecursiveAsync(room, layouts) }
                .awaitValues()
        }
    }

    private fun CoroutineScope.deployMundaneAsync(room: Room) = async {
        room.deployMundane()
    }

    private fun CoroutineScope.deployRecursiveAsync(room: Room, layouts: Map<Char, Layout>) = async {
        room.deployRecursive(layouts)
    }

    private suspend fun <K, V> Map<K, Deferred<V>>.awaitValues(): Map<K, V> {
        return mapValues { (val value) ->
            value.await()
        }
    }
}
