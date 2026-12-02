package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode
import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension

class Day01(override val ext: Extension) : AdventOfCode<Int, Int> {
    val idNumbers: List<Int> = input().lines().map { it.toInt() }

    fun List<Int>.orderByOccurrencesDesc(): List<Int> = groupingBy {
        it
    }
        .eachCount()
        .entries
        .sortedBy { -it.value }
        .map { it.key }

    fun List<Int>.productBy(fn: (List<Int>) -> List<Int>): Int = fn(this).reduce(Int::times)

    override fun part1(): Int = idNumbers.orderByOccurrencesDesc().productBy { it.take(3) }

    override fun part2(): Int = idNumbers.orderByOccurrencesDesc().productBy { it.takeLast(3) }
}

fun main() {
    Day01(Extension.INPUT).solve()
}
