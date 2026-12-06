package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode
import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import nl.thijsnissen.adventofcode.Point2D
import nl.thijsnissen.adventofcode.pairs

class Day03(override val ext: Extension) : AdventOfCode<Int, Int> {
    typealias Tree = Point2D

    typealias Delta = Point2D

    val trees: List<Tree> =
        input().lines().flatMapIndexed { y, l ->
            l.mapIndexedNotNull { x, c -> if (c != '#') null else Tree(x, y) }
        }

    // 90 deg cw on this grid.
    fun Delta.rotated(): Delta = Point2D(-y, x)

    // We only verify it's a square for the top left-to-right edge, so we avoid lookups for all
    // four sides of the same square.
    fun Delta.isTarget(): Boolean = x > 0 && y >= 0

    fun Pair<Tree, Tree>.isSquare(trees: Set<Tree>, gridAligned: Boolean): Boolean {
        val delta = first delta second
        val rotated = delta.rotated()

        return when {
            !delta.isTarget() -> false
            gridAligned && delta.y != 0 -> false
            else -> first + rotated in trees && second + rotated in trees
        }
    }

    val treesSet = trees.toSet()

    override fun part1(): Int = trees.pairs().count { it.isSquare(treesSet, gridAligned = true) }

    override fun part2(): Int = trees.pairs().count { it.isSquare(treesSet, gridAligned = false) }
}
