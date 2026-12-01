package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

@Disabled
object TestSpec {
    @Test
    fun `Day 1`() {
        val day = Day01(Extension.Test)

        assertEquals(0, day.part1())
        assertEquals(0, day.part2())
    }
}
