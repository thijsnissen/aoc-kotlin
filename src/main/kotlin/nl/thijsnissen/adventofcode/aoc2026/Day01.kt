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

    override fun part1(): Int = idNumbers.orderByOccurrencesDesc().take(3).reduce(Int::times)

    override fun part2(): Int = idNumbers.orderByOccurrencesDesc().takeLast(3).reduce(Int::times)
}
