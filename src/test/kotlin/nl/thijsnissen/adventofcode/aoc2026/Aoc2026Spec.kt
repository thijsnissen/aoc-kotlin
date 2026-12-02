package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

object Aoc2026Spec {
    @Test
    fun `Day 01 (TEST) - Dusty Shed`() {
        val (part1, part2) = Day01(Extension.TEST).solve()

        assertEquals(186276, part1)
        assertEquals(193050, part2)
    }

    @Test
    fun `Day 01 (INPUT) - Dusty Shed`() {
        val (part1, part2) = Day01(Extension.INPUT).solve()

        assertEquals(30132480, part1)
        assertEquals(13971330, part2)
    }

    @Test
    fun `Day 02 (TEST) - Fulminating Farmland`() {
        val (part1, part2) = Day02(Extension.TEST).solve()

        assertEquals(23, part1)
        assertEquals(103, part2)
    }

    @Test
    fun `Day 02 (INPUT) - Fulminating Farmland`() {
        val (part1, part2) = Day02(Extension.INPUT).solve()

        assertEquals(3600, part1)
        assertEquals(5911, part2)
    }
}
