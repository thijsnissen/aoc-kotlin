package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

object InputSpec {
    @Test
    fun `Day 1 - Dusty Shed`() {
        val day = Day01(Extension.INPUT)

        assertEquals(30132480, day.part1())
        assertEquals(13971330, day.part2())
    }

    @Test
    fun `Day 2 - Fulminating Farmland`() {
        val day = Day02(Extension.INPUT)

        assertEquals(3600, day.part1())
        assertEquals(5911, day.part2())
    }
}
