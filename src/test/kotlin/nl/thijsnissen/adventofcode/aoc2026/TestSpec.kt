package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

object TestSpec {
    @Test
    fun `Day 1 - Dusty Shed`() {
        val day = Day01(Extension.Test)

        assertEquals(186276, day.part1())
        assertEquals(193050, day.part2())
    }
}
