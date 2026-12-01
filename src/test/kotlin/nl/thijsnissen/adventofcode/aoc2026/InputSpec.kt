package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

object InputSpec {
    @Test
    fun `Day 1`() {
        val day = Day01(Extension.Input)

        assertEquals(0, day.part1())
        assertEquals(0, day.part2())
    }
}
