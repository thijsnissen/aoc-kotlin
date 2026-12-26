package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode
import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import nl.thijsnissen.adventofcode.debug

class Day06(override val ext: Extension) : AdventOfCode<Int, Int> {
    val lights: Map<Int, List<Int>> = input().lines()
        .filter { it.isNotBlank() }
        .flatMap { line ->
            val [a, b] = line.split('-', ',')
            val from = a.trim().toInt()
            b.split(',').map { it.trim().toInt() }
                .flatMap { to -> listOf(from to to, to to from) }
        }
        .groupBy({ it.first }, { it.second })

    fun bfs(from: Int): Pair<Int, Int> {
        tailrec fun loop(todo: List<Pair<Int, Int>>, seen: Map<Int, Int>): Int =
            if (todo.isEmpty()) seen.values.max()
            else {
                val [a, d] = todo.first()
                val n = lights.getValue(a).filterNot { it in seen }.map { it to d + 1 }

                loop(todo.drop(1) + n, seen + n)
            }

        return from to loop(listOf(from to 0), emptyMap())
    }

    val centerOfSquareGrid = lights.keys.map(::bfs).minBy { it.second }.first.debug()

    override fun part1(): Int = centerOfSquareGrid

    override fun part2(): Int = TODO()
}
