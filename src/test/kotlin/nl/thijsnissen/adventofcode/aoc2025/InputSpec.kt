package nl.thijsnissen.adventofcode.aoc2025

import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

object InputSpec {
    @Test
    fun `Day 1 - Secret Entrance`() {
        val day = Day01(Extension.INPUT)

        assertEquals(1195, day.part1())
        assertEquals(6770, day.part2())
    }

    @Test
    fun `Day 2 - Gift Shop`() {
        val day = Day02(Extension.INPUT)

        assertEquals(54234399924, day.part1())
        assertEquals(70187097315, day.part2())
    }

    @Test
    fun `Day 3 - Lobby`() {
        val day = Day03(Extension.INPUT)

        assertEquals(17435, day.part1())
        assertEquals(172886048065379, day.part2())
    }

    @Test
    fun `Day 4 - Printing Department`() {
        val day = Day04(Extension.INPUT)

        assertEquals(1569, day.part1())
        assertEquals(9280, day.part2())
    }

    @Test
    fun `Day 5 - Cafeteria`() {
        val day = Day05(Extension.INPUT)

        assertEquals(505, day.part1())
        assertEquals(344423158480189, day.part2())
    }

    @Test
    fun `Day 6 - Trash Compactor`() {
        val day = Day06(Extension.INPUT)

        assertEquals(6417439773370, day.part1())
        assertEquals(11044319475191, day.part2())
    }

    @Test
    fun `Day 7 - Laboratories`() {
        val day = Day07(Extension.INPUT)

        assertEquals(1602, day.part1())
        assertEquals(135656430050438, day.part2())
    }

    @Test
    fun `Day 8 - Playground`() {
        val day = Day08(Extension.INPUT, connections = 1000)

        assertEquals(75582, day.part1())
        assertEquals(59039696, day.part2())
    }

    @Test
    fun `Day 9 - Movie Theater`() {
        val day = Day09(Extension.INPUT)

        assertEquals(4715966250, day.part1())
        assertEquals(1530527040, day.part2())
    }

    @Test
    fun `Day 10 - Factory`() {
        val day = Day10(Extension.INPUT)

        assertEquals(449, day.part1())
        assertEquals(17848, day.part2())
    }

    @Test
    fun `Day 11 - Reactor`() {
        val day = Day11(Extension.INPUT)

        assertEquals(658, day.part1())
        assertEquals(371113003846800, day.part2())
    }

    @Test
    fun `Day 12 - Christmas Tree Farm`() {
        val day = Day12(Extension.INPUT)

        assertEquals(463, day.part1())
    }
}
