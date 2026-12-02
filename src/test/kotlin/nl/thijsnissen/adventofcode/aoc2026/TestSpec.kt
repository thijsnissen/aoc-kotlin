package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

object TestSpec {
    @Test
    fun `Day 1 - Dusty Shed`() {
        val day = Day01(Extension.TEST)

        assertEquals(186276, day.part1())
        assertEquals(193050, day.part2())
    }

    @Test
    fun `Day 2 - Fulminating Farmland`() {
        val day = Day02(Extension.TEST)

        assertEquals(23, day.part1())
        assertEquals(103, day.part2())
    }
}
