package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode
import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension

class Day05(override val ext: Extension) : AdventOfCode<Int, Int> {
    typealias Button = (String) -> String

    val buttons: List<Button> = input().split(' ').map(::fromString)

    fun fromString(s: String): Button =
        s.trim('[', ']').let {
            when {
                "*" in it -> { s ->
                    "${s.toInt() * it.drop(1).toInt()}"
                }
                "/" in it -> { s ->
                    "${s.toInt() / it.drop(1).toInt()}"
                }
                "->" in it -> { s ->
                    s.replace(it.first(), it.last())
                }
                "bksp" in it -> { s ->
                    s.dropLast(1).let { it.ifEmpty { "0" } }
                }
                "oct" in it -> { s ->
                    s.toInt().toString(8)
                }
                else -> { s ->
                    if (s == "0") it else s + it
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
