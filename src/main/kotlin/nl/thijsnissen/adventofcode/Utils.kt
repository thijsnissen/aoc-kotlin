package nl.thijsnissen.adventofcode

import kotlin.math.pow
import kotlin.math.sqrt

fun <A> A.debug(): A = also { println(it) }

value class Point2D(val x: Int, val y: Int) {
    infix fun delta(that: Point2D): Point2D = Point2D(that.x - x, that.y - y)

    operator fun plus(that: Point2D): Point2D = Point2D(x + that.x, y + that.y)

    operator fun minus(that: Point2D): Point2D = Point2D(x - that.x, y - that.y)

    operator fun div(n: Int): Point2D = Point2D(x / n, y / n)
}

value class Point3D(val x: Int, val y: Int, val z: Int) {
    fun euclidean(that: Point3D): Double =
        sqrt(listOf(x - that.x, y - that.y, z - that.z).sumOf { it.toDouble().pow(2) })
}

fun <A> List<A>.permutations(n: Int): List<List<A>> =
    if (n == 0) listOf(emptyList()) else flatMap { a -> permutations(n - 1).map { listOf(a) + it } }

fun <A> List<A>.combinations(n: Int): List<List<A>> =
    if (n == 0) listOf(emptyList())
    else flatMapIndexed { i, a -> drop(i + 1).combinations(n - 1).map { listOf(a) + it } }

fun <A> List<A>.pairs(): List<Pair<A, A>> = flatMapIndexed { i, first ->
    drop(i + 1).map { second -> first to second }
}

tailrec fun binarySearch(min: Int, max: Int, f: (Int) -> Boolean): Int =
    if (min == max) min
    else {
        val mid = (max - min) / 2 + min

        if (f(mid)) binarySearch(min, mid, f) else binarySearch(mid + 1, max, f)
    }
