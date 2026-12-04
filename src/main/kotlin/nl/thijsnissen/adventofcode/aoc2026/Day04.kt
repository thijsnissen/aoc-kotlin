package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode
import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension

class Day04(override val ext: Extension) : AdventOfCode<Int, Int> {
    typealias Barcode = String

    val barcodes: List<Barcode> = input().lines()

    fun Barcode.minInstructions(): Int = (1..length).first { isValid(it) }

    fun Barcode.isValid(period: Int): Boolean =
        (0 until period).all { column ->
            slice(column until length step period).filterNot { it == '?' }.toSet().size <= 1
        }

    override fun part1(): Int = barcodes.sumOf { it.minInstructions() }

    override fun part2(): Int = barcodes.joinToString("").minInstructions()
}
