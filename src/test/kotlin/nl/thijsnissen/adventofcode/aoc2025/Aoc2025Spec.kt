package nl.thijsnissen.adventofcode.aoc2025

import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

object Aoc2025Spec {
    @Test
    fun `Day 01 (TEST) - Secret Entrance`() {
        val [part1, part2] = Day01(Extension.TEST).solve()

        assertEquals(3, part1)
        assertEquals(6, part2)
    }

    @Test
    fun `Day 01 (INPUT) - Secret Entrance`() {
        val [part1, part2] = Day01(Extension.INPUT).solve()

        assertEquals(1195, part1)
        assertEquals(6770, part2)
    }

    @Test
    fun `Day 02 (TEST) - Gift Shop`() {
        val [part1, part2] = Day02(Extension.TEST).solve()

        assertEquals(1227775554, part1)
        assertEquals(4174379265, part2)
    }

    @Test
    fun `Day 02 (INPUT) - Gift Shop`() {
        val [part1, part2] = Day02(Extension.INPUT).solve()

        assertEquals(54234399924, part1)
        assertEquals(70187097315, part2)
    }

    @Test
    fun `Day 03 (TEST) - Lobby`() {
        val [part1, part2] = Day03(Extension.TEST).solve()

        assertEquals(357, part1)
        assertEquals(3121910778619, part2)
    }

    @Test
    fun `Day 03 (INPUT) - Lobby`() {
        val [part1, part2] = Day03(Extension.INPUT).solve()

        assertEquals(17435, part1)
        assertEquals(172886048065379, part2)
    }

    @Test
    fun `Day 04 (TEST) - Printing Department`() {
        val [part1, part2] = Day04(Extension.TEST).solve()

        assertEquals(13, part1)
        assertEquals(43, part2)
    }

    @Test
    fun `Day 04 (INPUT) - Printing Department`() {
        val [part1, part2] = Day04(Extension.INPUT).solve()

        assertEquals(1569, part1)
        assertEquals(9280, part2)
    }

    @Test
    fun `Day 05 (TEST) - Cafeteria`() {
        val [part1, part2] = Day05(Extension.TEST).solve()

        assertEquals(3, part1)
        assertEquals(14, part2)
    }

    @Test
    fun `Day 05 (INPUT) - Cafeteria`() {
        val [part1, part2] = Day05(Extension.INPUT).solve()

        assertEquals(505, part1)
        assertEquals(344423158480189, part2)
    }

    @Test
    fun `Day 06 (TEST) - Trash Compactor`() {
        val [part1, part2] = Day06(Extension.TEST).solve()

        assertEquals(4277556, part1)
        assertEquals(3263827, part2)
    }

    @Test
    fun `Day 06 (INPUT) - Trash Compactor`() {
        val [part1, part2] = Day06(Extension.INPUT).solve()

        assertEquals(6417439773370, part1)
        assertEquals(11044319475191, part2)
    }

    @Test
    fun `Day 07 (TEST) - Laboratories`() {
        val [part1, part2] = Day07(Extension.TEST).solve()

        assertEquals(21, part1)
        assertEquals(40, part2)
    }

    @Test
    fun `Day 07 (INPUT) - Laboratories`() {
        val [part1, part2] = Day07(Extension.INPUT).solve()

        assertEquals(1602, part1)
        assertEquals(135656430050438, part2)
    }

    @Test
    fun `Day 08 (TEST) - Playground`() {
        val [part1, part2] = Day08(Extension.TEST, connections = 10).solve()

        assertEquals(40, part1)
        assertEquals(25272, part2)
    }

    @Test
    fun `Day 08 (INPUT) - Playground`() {
        val [part1, part2] = Day08(Extension.INPUT, connections = 1000).solve()

        assertEquals(75582, part1)
        assertEquals(59039696, part2)
    }

    @Test
    fun `Day 09 (TEST) - Movie Theater`() {
        val [part1, part2] = Day09(Extension.TEST).solve()

        assertEquals(50, part1)
        assertEquals(24, part2)
    }

    @Test
    fun `Day 09 (INPUT) - Movie Theater`() {
        val [part1, part2] = Day09(Extension.INPUT).solve()

        assertEquals(4715966250, part1)
        assertEquals(1530527040, part2)
    }

    @Test
    fun `Day 10 (TEST) - Factory`() {
        val [part1, part2] = Day10(Extension.TEST).solve()

        assertEquals(7, part1)
        assertEquals(33, part2)
    }

    @Test
    fun `Day 10 (INPUT) - Factory`() {
        val [part1, part2] = Day10(Extension.INPUT).solve()

        assertEquals(449, part1)
        assertEquals(17848, part2)
    }

    @Test
    fun `Day 11 (TEST) - Reactor`() {
        val [part1, part2] = Day11(Extension.TEST).solve()

        assertEquals(8, part1)
        assertEquals(2, part2)
    }

    @Test
    fun `Day 11 (INPUT) - Reactor`() {
        val [part1, part2] = Day11(Extension.INPUT).solve()

        assertEquals(658, part1)
        assertEquals(371113003846800, part2)
    }

    @Test
    fun `Day 12 (TEST) - Christmas Tree Farm`() {
        val [part1, _] = Day12(Extension.TEST).solve()

        assertEquals(2, part1)
    }

    @Test
    fun `Day 12 (INPUT) - Christmas Tree Farm`() {
        val [part1, _] = Day12(Extension.INPUT).solve()

        assertEquals(463, part1)
    }
}
