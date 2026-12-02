package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode
import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import nl.thijsnissen.adventofcode.aoc2026.Day02.Waypoint.Companion.distance
import nl.thijsnissen.adventofcode.aoc2026.Day02.Waypoint.Companion.rearrange

class Day02(override val ext: Extension) : AdventOfCode<Int, Int> {
    val program: List<Waypoint> = input().map(Waypoint::fromInstruction)

    enum class Waypoint(val instruction: Char) {
        RED('r'),
        ORANGE('o'),
        YELLOW('y'),
        GREEN('g'),
        BLUE('b'),
        VIOLET('v');

        fun distance(that: Waypoint): Int =
            if (that.ordinal <= ordinal) that.ordinal + entries.size - ordinal
            else that.ordinal - ordinal

        companion object {
            val START: Waypoint = RED

            fun fromInstruction(instruction: Char): Waypoint = entries.single {
                it.instruction == instruction
            }

            fun List<Waypoint>.distance(): Int =
                zipWithNext().sumOf { it.first.distance(it.second) }

            fun List<Waypoint>.rearrange(): List<Waypoint> = sortedByDescending {
                when (it) {
                    START -> Int.MAX_VALUE
                    else -> it.ordinal
                }
            }
        }
    }

    val programWithStart: List<Waypoint> = listOf(Waypoint.START) + program

    override fun part1(): Int = programWithStart.distance()

    override fun part2(): Int = programWithStart.rearrange().distance()
}

fun main() {
    Day02(Extension.INPUT).solve()
}
