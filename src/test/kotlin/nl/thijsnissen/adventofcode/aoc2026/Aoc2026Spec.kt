package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

object Aoc2026Spec {
    @Test
    fun `Day 01 (TEST) - Dusty Shed`() {
        val [part1, part2] = Day01(Extension.TEST).solve()

        assertEquals(186276, part1)
        assertEquals(193050, part2)
    }

    @Test
    fun `Day 01 (INPUT) - Dusty Shed`() {
        val [part1, part2] = Day01(Extension.INPUT).solve()

        assertEquals(30132480, part1)
        assertEquals(13971330, part2)
    }

    @Test
    fun `Day 02 (TEST) - Fulminating Farmland`() {
        val [part1, part2] = Day02(Extension.TEST).solve()

        assertEquals(23, part1)
        assertEquals(103, part2)
    }

    @Test
    fun `Day 02 (INPUT) - Fulminating Farmland`() {
        val [part1, part2] = Day02(Extension.INPUT).solve()

        assertEquals(3600, part1)
        assertEquals(5911, part2)
    }

    @Test
    fun `Day 03 (TEST) - Foggy Forest`() {
        val [part1, part2] = Day03(Extension.TEST).solve()

        assertEquals(5, part1)
        assertEquals(6, part2)
    }

    @Test
    fun `Day 03 (INPUT) - Foggy Forest`() {
        val [part1, part2] = Day03(Extension.INPUT).solve()

        assertEquals(345, part1)
        assertEquals(1525, part2)
    }

    @Test
    fun `Day 04 (TEST) - Perilous Pier`() {
        val [part1, part2] = Day04(Extension.TEST).solve()

        assertEquals(31, part1)
        assertEquals(16, part2)
    }

    @Test
    fun `Day 04 (INPUT) - Perilous Pier`() {
        val [part1, part2] = Day04(Extension.INPUT).solve()

        assertEquals(8041, part1)
        assertEquals(1601, part2)
    }

    @Test
    fun `Day 05 (TEST) - Rhythmic Factory`() {
        val [part1, part2] = Day05(Extension.TEST).solve()

        assertEquals(4268, part1)
        assertEquals(35332647, part2)
    }

    @Test
    fun `Day 05 (INPUT) - Rhythmic Factory`() {
        val [part1, part2] = Day05(Extension.INPUT).solve()

        assertEquals(26341, part1)
        assertEquals(40190719, part2)
    }

    @Test
    @Disabled
    fun `Day 06 (TEST) - Obscured Airfield`() {
        val [part1, part2] = Day06(Extension.TEST).solve()

        assertEquals(0, part1)
        assertEquals(0, part2)
    }

    @Test
    @Disabled
    fun `Day 06 (INPUT) - Obscured Airfield`() {
        val [part1, part2] = Day06(Extension.INPUT).solve()

        assertEquals(0, part1)
        assertEquals(0, part2)
    }

    @Test
    fun `Day 07 (TEST) - Lava Flows`() {
        val [part1, part2] = Day07(Extension.TEST).solve()

        assertEquals("10185,13797", part1)
        assertEquals("9956,13813", part2)
    }

    @Test
    fun `Day 07 (INPUT) - Lava Flows`() {
        val [part1, part2] = Day07(Extension.INPUT).solve()

        assertEquals("10044,11358", part1)
        assertEquals("10292,14807", part2)
    }

    @Test
    fun `Day 08 (TEST) - Word Pass`() {
        val [part1, part2] = Day08(Extension.TEST).solve()

        assertEquals("dceacbed", part1)
        assertEquals("edebcaac", part2)
    }

    @Test
    fun `Day 08 (INPUT) - Word Pass`() {
        val [part1, part2] = Day08(Extension.INPUT).solve()

        assertEquals("fqphvmkbmfbhvmfq", part1)
        assertEquals("mkbqphhbfmkbqpmv", part2)
    }
}
