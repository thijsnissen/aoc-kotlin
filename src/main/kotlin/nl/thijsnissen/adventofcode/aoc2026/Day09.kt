package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode
import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import nl.thijsnissen.adventofcode.Point2D

class Day09(override val ext: Extension) : AdventOfCode<Long, Int> {
    typealias Tiles = List<List<Char>>

    val tiles: Tiles = input().lines().map(CharSequence::toList)

    val traces =
        mapOf(
            '|' to setOf(Point2D(0, -1), Point2D(0, 1)),
            '-' to setOf(Point2D(1, 0), Point2D(-1, 0)),
            'F' to setOf(Point2D(1, 0), Point2D(0, 1)),
            '7' to setOf(Point2D(0, 1), Point2D(-1, 0)),
            'L' to setOf(Point2D(0, -1), Point2D(1, 0)),
            'J' to setOf(Point2D(0, -1), Point2D(-1, 0)),
        )

    fun Char.connections(): Set<Point2D> = traces[this].orEmpty()

    fun List<Point2D>.toTrace(): Char {
        val connections = toSet()
        return traces.entries.firstOrNull { it.value == connections }?.key ?: '.'
    }

    fun Tiles.deduce(): Tiles = mapIndexed { y, r ->
        r.mapIndexed { x, c ->
            if (c != '.') c
            else {
                val neighbours =
                    listOf(Point2D(0, -1), Point2D(1, 0), Point2D(0, 1), Point2D(-1, 0)).map { delta
                        ->
                        delta to getOrNull(y + delta.y)?.getOrNull(x + delta.x)
                    }

                val traceConnections = neighbours.mapNotNull { [delta, neighbour] ->
                    delta.takeIf {
                        Point2D(-delta.x, -delta.y) in neighbour?.connections().orEmpty()
                    }
                }

                val possibleConnections = neighbours.mapNotNull { [delta, neighbour] ->
                    delta.takeIf { neighbour == '.' || delta in traceConnections }
                }

                when {
                    traceConnections.size == 2 -> traceConnections.toTrace()
                    possibleConnections.size == 2 -> possibleConnections.toTrace()
                    else -> c
                }
            }
        }
    }

    tailrec fun Tiles.deduceAll(): Tiles {
        val next = deduce()

        return if (this == next) next else next.deduceAll()
    }

    fun Tiles.totalPrintTime(): Long = flatMapIndexed { y, r ->
        r.mapIndexed { x, c ->
            val positionFactor = y + 1 + x * 1000L

            when (c) {
                '|' -> positionFactor * 2
                '-' -> positionFactor * 3
                'F' -> positionFactor * 5
                '7' -> positionFactor * 7
                'L' -> positionFactor * 11
                'J' -> positionFactor * 13
                else -> 0L
            }
        }
    }
        .sum()

    override fun part1(): Long = tiles.deduceAll().totalPrintTime()

    override fun part2(): Int = TODO()
}
