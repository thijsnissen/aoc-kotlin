package nl.thijsnissen.adventofcode.aoc2025

import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

object TestSpec {
    @Test
    fun `Day 1 - Secret Entrance`() {
        val day = Day01(Extension.Test)

        assertEquals(3, day.part1())
        assertEquals(6, day.part2())
    }

    @Test
    fun `Day 2 - Gift Shop`() {
        val day = Day02(Extension.Test)

        assertEquals(1227775554, day.part1())
        assertEquals(4174379265, day.part2())
    }

    @Test
    fun `Day 3 - Lobby`() {
        val day = Day03(Extension.Test)

        assertEquals(357, day.part1())
        assertEquals(3121910778619, day.part2())
    }

    @Test
    fun `Day 4 - Printing Department`() {
        val day = Day04(Extension.Test)

        assertEquals(13, day.part1())
        assertEquals(43, day.part2())
    }

    @Test
    fun `Day 5 - Cafeteria`() {
        val day = Day05(Extension.Test)

        assertEquals(3, day.part1())
        assertEquals(14, day.part2())
    }

    @Test
    fun `Day 6 - Trash Compactor`() {
        val day = Day06(Extension.Test)

        assertEquals(4277556, day.part1())
        assertEquals(3263827, day.part2())
    }

    @Test
    fun `Day 7 - Laboratories`() {
        val day = Day07(Extension.Test)

        assertEquals(21, day.part1())
        assertEquals(40, day.part2())
    }

    @Test
    fun `Day 8 - Playground`() {
        val day = Day08(Extension.Test, connections = 10)

        assertEquals(40, day.part1())
        assertEquals(25272, day.part2())
    }

    @Test
    fun `Day 9 - Movie Theater`() {
        val day = Day09(Extension.Test)

        assertEquals(50, day.part1())
        assertEquals(24, day.part2())
    }

    @Test
    fun `Day 10 - Factory`() {
        val day = Day10(Extension.Test)

        assertEquals(7, day.part1())
        assertEquals(33, day.part2())
    }

    @Test
    fun `Day 11 - Reactor`() {
        val day = Day11(Extension.Test)

        assertEquals(8, day.part1())
        assertEquals(2, day.part2())
    }

    @Test
    fun `Day 12 - Christmas Tree Farm`() {
        val day = Day12(Extension.Test)

        assertEquals(2, day.part1())
    }
}
