package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode
import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension

class Day03(override val ext: Extension) : AdventOfCode<Int, Int> {
    val trees: List<Tree> =
        input().lines().flatMapIndexed { y, l ->
            l.mapIndexedNotNull { x, c -> if (c != '#') null else Tree(x, y) }
        }

    fun <A> List<A>.pairs(): List<Pair<A, A>> = flatMapIndexed { i, first ->
        drop(i + 1).map { second -> first to second }
    }

    data class Delta(val x: Int, val y: Int) {
        // 90 deg cw on this grid.
        fun rotated(): Delta = Delta(-y, x)

        // We only verify it's a square for the top left-to-right edge, so we avoid lookups for all
        // four sides of the same square.
        fun isTarget(): Boolean = x > 0 && y >= 0

        companion object {
            fun fromTrees(a: Tree, b: Tree): Delta = Delta(b.x - a.x, b.y - a.y)
        }
    }

    data class Tree(val x: Int, val y: Int) {
        infix fun delta(that: Tree): Delta = Delta.fromTrees(this, that)

        operator fun plus(that: Delta): Tree = Tree(x + that.x, y + that.y)

        operator fun minus(that: Delta): Tree = Tree(x - that.x, y - that.y)
    }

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
