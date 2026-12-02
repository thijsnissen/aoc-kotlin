package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode
import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import nl.thijsnissen.adventofcode.aoc2026.Day02.Waypoint.Companion.totalDistance
import nl.thijsnissen.adventofcode.aoc2026.Day02.Waypoint.Companion.rearranged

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

            val rearranged: Comparator<Waypoint> =
                compareBy<Waypoint> { it != START }.thenByDescending { it.ordinal }

            fun fromInstruction(instruction: Char): Waypoint = entries.single {
                it.instruction == instruction
            }

            fun List<Waypoint>.totalDistance(): Int =
                zipWithNext().sumOf { it.first.distance(it.second) }
        }
    }

    val programWithStart: List<Waypoint> = listOf(Waypoint.START) + program

    override fun part1(): Int = programWithStart.totalDistance()

    override fun part2(): Int = programWithStart.sortedWith(rearranged).totalDistance()
}
