package com.github.michaelbull.advent2026.day12

import com.github.michaelbull.advent2026.math.Direction
import com.github.michaelbull.advent2026.math.Vector2
import com.github.michaelbull.advent2026.math.grid.CharGrid
import com.github.michaelbull.advent2026.math.grid.toCharGrid
import com.github.michaelbull.advent2026.math.orthogonals
import com.github.michaelbull.advent2026.math.translateIn

private val HEADER = """Room "(\S)":""".toRegex()
private val TEMPLATE_ROW = """\S+""".toRegex()
private val FLOOR_ROW = """[#.]+""".toRegex()

private const val FLOOR = '.'
private const val WALL = '#'
private const val ENTRANCE_COST = 1L
private const val NO_ENTRANCE = -1

fun List<String>.toRoom(size: Int): Room {
    val header = first()
    val match = HEADER.matchEntire(header) ?: throw IllegalArgumentException("unknown room header: $header")
    val [name] = match.destructured

    return Room(
        name = name.single(),
        template = subList(1, 1 + size).toGrid(TEMPLATE_ROW),
        floor = subList(1 + size, 1 + size + size).toGrid(FLOOR_ROW),
    )
}

private fun List<String>.toGrid(row: Regex): CharGrid {
    val invalid = filterNot(row::matches)

    return if (invalid.isEmpty()) {
        toCharGrid()
    } else {
        throw IllegalArgumentException("invalid rows: $invalid")
    }
}

data class Room(
    val name: Char,
    val template: CharGrid,
    val floor: CharGrid,
) {

    fun deployMundane(): Layout {
        val cells = floor.positions().filter { position ->
            floor[position] == FLOOR
        }

        val adjacencies = cells.toAdjacencies { cell ->
            cell.orthogonals()
                .filter { neighbor -> floor.getOrDefault(neighbor, WALL) == FLOOR }
                .map { neighbor -> neighbor to 1L }
        }

        val half = floor.width / 2
        val center = Vector2(half, half)

        val nodeToDoorway = Direction.CARDINALS.associate { side ->
            val node = cells.nodeOf(center + (side.translation * half))

            val doorway = Doorway(
                side = side,
                offset = 0,
            )

            node to doorway
        }

        return Layout(
            span = 1,
            distances = adjacencies.distancesBetween(nodeToDoorway),
        )
    }

    fun deployRecursive(layouts: Map<Char, Layout>): Layout {
        val positions = template.positions().toList()
        val cells = positions.map { position -> layoutAt(position, layouts) }
        val firstNodes = cells.runningFold(0) { node, layout -> node + layout.doorways.size }.toIntArray()
        val span = cells.first().span

        val openings = cells.flatMapIndexed { cell, layout ->
            layout.doorways.indices.map { index -> Opening(cell, index) }
        }

        val adjacencies = openings.map { opening ->
            opening.adjacencyIn(positions, cells, firstNodes)
        }

        val exterior = openings.indices
            .filter { node -> openings[node].isExteriorIn(positions, cells) }
            .associateWith { node -> openings[node].toExteriorDoorway(positions, cells, span) }

        return Layout(
            span = span * template.width,
            distances = adjacencies.distancesBetween(exterior),
        )
    }

    private fun List<Vector2>.nodeOf(door: Vector2): Int {
        val node = indexOf(door)

        return if (node != -1) {
            node
        } else {
            throw IllegalArgumentException("room $name has no door at $door")
        }
    }

    private fun Opening.isExteriorIn(positions: List<Vector2>, cells: List<Layout>): Boolean {
        val position = positions[cell]
        val doorway = cells[cell].doorways[index]
        return position.translateIn(doorway.side) !in template
    }

    private fun Opening.toExteriorDoorway(positions: List<Vector2>, cells: List<Layout>, span: Long): Doorway {
        (val x, val y) = positions[cell]
        (val side, val offset) = cells[cell].doorways[index]
        (val tx = x) = side.translation
        val along = if (tx == 0) x else y

        return Doorway(
            side = side,
            offset = (along * span) + offset,
        )
    }

    private fun Opening.adjacencyIn(positions: List<Vector2>, cells: List<Layout>, firstNodes: IntArray): Adjacency {
        val layout = cells[cell]
        val within = layout.edgeCountOf(index)
        val entrance = entranceIn(positions, cells, firstNodes)
        val size = if (entrance == NO_ENTRANCE) within else within + 1

        val targets = IntArray(size) { edge ->
            if (edge < within) {
                firstNodes[cell] + layout.targetOf(index, edge)
            } else {
                entrance
            }
        }

        val costs = LongArray(size) { edge ->
            if (edge < within) {
                layout.costOf(index, edge)
            } else {
                ENTRANCE_COST
            }
        }

        return Adjacency(targets, costs)
    }

    private fun Opening.entranceIn(positions: List<Vector2>, cells: List<Layout>, firstNodes: IntArray): Int {
        (val side, val offset) = cells[cell].doorways[index]
        val adjacent = positions[cell].translateIn(side)

        return if (adjacent in template) {
            val adjacentCell = adjacent.y * template.width + adjacent.x
            val entrance = Doorway(side.opposite(), offset)
            val index = cells[adjacentCell].indexOf(entrance)

            if (index != NO_DOORWAY) {
                firstNodes[adjacentCell] + index
            } else {
                NO_ENTRANCE
            }
        } else {
            NO_ENTRANCE
        }
    }

    private fun layoutAt(position: Vector2, layouts: Map<Char, Layout>): Layout {
        val name = template[position]

        return layouts.getOrElse(name) {
            throw IllegalArgumentException("unknown room: $name")
        }
    }
}
