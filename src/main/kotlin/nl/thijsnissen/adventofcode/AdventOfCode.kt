package nl.thijsnissen.adventofcode

import kotlin.time.measureTimedValue

interface AdventOfCode<A, B> {
    val ext: Extension

    fun part1(): A

    fun part2(): B? = null

    fun input(): String =
        ClassLoader.getSystemResourceAsStream("aoc${year()}/day${day()}.${ext.value}")?.use {
            it.bufferedReader().readText().trim()
        } ?: error("Resource not found!")

    fun solve(): Pair<A, B?> {
        val (a1, d1) = measureTimedValue { part1() }
        val (a2, d2) = measureTimedValue { part2() }

        println("The answer to ${year()} day ${day()} part 1 is: $a1 [${d1.inWholeMilliseconds}ms]")
        a2?.let { a ->
            println(
                "The answer to ${year()} day ${day()} part 2 is: $a [${d2.inWholeMilliseconds}ms]",
            )
        }

        return a1 to a2
    }

    private fun year(): String =
        this::class
            .qualifiedName
            ?.split(".")
            ?.dropLast(1)
            ?.last()
            ?.filter { it.isDigit() }
            .orEmpty()

    private fun day(): String = this::class.simpleName?.filter { it.isDigit() }.orEmpty()

    companion object {
        enum class Extension(val value: String) {
            TEST("test"),
            INPUT("input"),
        }

        fun <A> A.debug(): A = also { println(it) }
    }
}
