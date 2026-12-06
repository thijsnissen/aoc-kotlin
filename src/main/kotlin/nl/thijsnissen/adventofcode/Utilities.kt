package nl.thijsnissen.adventofcode

fun <A> List<A>.permutations(n: Int): List<List<A>> =
    if (n == 0) listOf(emptyList()) else flatMap { a -> permutations(n - 1).map { listOf(a) + it } }

fun <A> List<A>.pairs(): List<Pair<A, A>> = flatMapIndexed { i, first ->
    drop(i + 1).map { second -> first to second }
}
