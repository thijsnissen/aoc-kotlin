package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode
import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import nl.thijsnissen.adventofcode.binarySearch

class Day08(override val ext: Extension) : AdventOfCode<String, String> {
    val password: Password =
        input()
            .lines()
            .map { it.split(": ").last() }
            .let { [seed, start, length] -> Password(seed, start.toInt(), length.toInt()) }

    value class Password(val seed: String, val start: Int, val length: Int) {
        fun generate(base: Long): String =
            (base + start until base + start + length).map(::characterAt).joinToString("")

        tailrec fun characterAt(position: Long): Char =
            if (position <= seed.length) seed[position.toInt() - 1]
            else {
                val step = binarySearch(1, Int.MAX_VALUE) { lengthAfter(it) >= position }
                val offset = position - lengthAfter(step - 1)
                val source = 2 * step - offset

                characterAt(source)
            }

        // https://en.wikipedia.org/wiki/Triangular_number
        fun lengthAfter(steps: Int): Long = seed.length.toLong() + steps.toLong() * (steps + 1L) / 2L
    }

    override fun part1(): String = password.generate(base = 0L)

    override fun part2(): String = password.generate(base = 100_000_000_000_000L)
}
