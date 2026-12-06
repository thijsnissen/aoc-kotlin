package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode
import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension

class Day05(override val ext: Extension) : AdventOfCode<Int, Int> {
    typealias Button = (String) -> String

    val buttons: List<Button> = input().split(' ').map(ButtonOps::fromString)

    object ButtonOps {
        fun number(n: String): Button = { if (it == "0") n else it + n }

        fun replace(old: String, new: String): Button = { it.replace(old, new) }

        fun multiply(n: Int): Button = { "${it.toInt() * n}" }

        fun divide(n: Int): Button = { "${it.toInt() / n}" }

        fun backspace(): Button = { it.dropLast(1).let { it.ifEmpty { "0" } } }

        fun octal(): Button = { it.toInt().toString(8) }

        fun fromString(s: String): Button =
            s.trim('[', ']').let {
                when {
                    it.startsWith("*") -> multiply(it.drop(1).toInt())
                    it.startsWith("/") -> divide(it.drop(1).toInt())
                    "->" in it -> it.split("->").let { replace(it.first(), it.last()) }
                    it == "bksp" -> backspace()
                    it == "oct" -> octal()
                    else -> number(it)
                }
            }
    }

    fun List<Button>.sumNumbers(atMostButtonPresses: Int): Int {
        tailrec fun loop(todo: List<String>, acc: Set<String>, n: Int): Set<String> =
            if (todo.isEmpty() || n == 0) acc
            else {
                val next =
                    todo
                        .flatMap { n ->
                            map { it(n) }.filterNot { it.length > 4 || acc.contains(it) }
                        }
                        .distinct()

                loop(next, acc + next, n - 1)
            }

        return loop(listOf("0"), setOf("0"), n = atMostButtonPresses).sumOf { it.toInt() }
    }

    override fun part1(): Int = buttons.sumNumbers(atMostButtonPresses = 3)

    override fun part2(): Int = buttons.sumNumbers(atMostButtonPresses = Int.MAX_VALUE)
}
