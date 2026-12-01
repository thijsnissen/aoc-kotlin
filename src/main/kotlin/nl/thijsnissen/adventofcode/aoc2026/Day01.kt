package nl.thijsnissen.adventofcode.aoc2026

import kotlin.collections.asReversed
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

    fun List<Int>.multiplyTopThree(): Int = take(3).reduce { acc, id -> acc * id }

    override fun part1(): Int = idNumbers.orderByOccurrencesDesc().multiplyTopThree()

    override fun part2(): Int = idNumbers.orderByOccurrencesDesc().asReversed().multiplyTopThree()
}

fun main() {
    Day01(Extension.Input).solve()
}
