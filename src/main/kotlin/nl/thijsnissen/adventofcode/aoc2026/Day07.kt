package nl.thijsnissen.adventofcode.aoc2026

import nl.thijsnissen.adventofcode.AdventOfCode
import nl.thijsnissen.adventofcode.AdventOfCode.Companion.Extension
import nl.thijsnissen.adventofcode.Point2D
import nl.thijsnissen.adventofcode.pairs

class Day07(override val ext: Extension) : AdventOfCode<String, String> {
    val instructions: List<Pair<String, Instruction>> = input().lines().map(Instruction::fromString)

    sealed interface Instruction {
        data class At(val coordinates: Point2D) : Instruction {
            companion object {
                fun fromString(s: String): At =
                    s.split(' ').let { [_, coordinates] ->
                        val [x, y] = coordinates.split(',')

                        At(Point2D(x.toInt(), y.toInt()))
                    }
            }
        }

        data class From(val reference: String, val offset: Point2D) : Instruction {
            companion object {
                fun fromString(s: String): From =
                    s.split(' ').let { [offset, _, reference] ->
                        val [x, y] = offset.split(',')

                        From(reference, Point2D(x.toInt(), y.toInt()))
                    }
            }
        }

        data class Between(val first: String, val second: String) : Instruction {
            companion object {
                fun fromString(s: String): Between =
                    s.split(' ').let { [_, first, _, second] -> Between(first, second) }
            }
        }

        companion object {
            fun fromString(s: String): Pair<String, Instruction> =
                s.split(" is ").let { [name, description] ->
                    val instruction =
                        when {
                            "at" in description -> At.fromString(description)
                            "from" in description -> From.fromString(description)
                            else -> Between.fromString(description)
                        }

                    name to instruction
                }
        }
    }

    data class Midpoint(val name: String, val first: String, val second: String)

    data class State(
        val coordinates: Map<String, Point2D>,
        val offsets: Map<String, Map<String, Point2D>>,
    ) {
        operator fun plus(instructions: List<Pair<String, Instruction>>): State {
            val locations = instructions.mapNotNull { [name, fact] ->
                (fact as? Instruction.At)?.let { name to it.coordinates }
            }
            val references =
                instructions
                    .mapNotNull { [name, fact] ->
                        (fact as? Instruction.From)?.let { name to (it.reference to it.offset) }
                    }
                    .groupBy({ it.first }, { it.second })

            return State(
                coordinates + locations,
                offsets + references.mapValues { [name, added] -> offsets[name].orEmpty() + added },
            )
        }

        fun offset(name: String, reference: String): Point2D? {
            val position = coordinates[name]
            val origin = coordinates[reference]

            return when {
                name == reference -> Point2D(0, 0)
                position != null && origin != null -> position - origin
                else -> offsets[name]?.get(reference)
            }
        }

        fun newLocation(name: String, position: Point2D?): Pair<String, Instruction.At>? =
            position?.takeIf { name !in coordinates }?.let { name to Instruction.At(it) }

        fun newOffset(
            name: String,
            reference: String,
            offset: Point2D?,
        ): Pair<String, Instruction.From>? =
            offset
                ?.takeIf { offset(name, reference) == null }
                ?.let { name to Instruction.From(reference, it) }
    }

    val midpoints: List<Midpoint> = instructions.flatMap { [name, instruction] ->
        if (instruction !is Instruction.Between) emptyList()
        else
            listOf(
                Midpoint(name, instruction.first, instruction.second),
                Midpoint(name, instruction.second, instruction.first),
            )
    }

    val state: State = State(emptyMap(), emptyMap()) + instructions

    fun State.inverseOffsets(): List<Pair<String, Instruction.From>> =
        offsets.flatMap { [name, references] ->
            references.mapNotNull { [reference, offset] ->
                newOffset(reference, name, Point2D(0, 0) - offset)
            }
        }

    fun State.transitiveOffsets(): List<Pair<String, Instruction.From>> =
        offsets
            .filterKeys { it !in coordinates }
            .flatMap { [name, references] ->
                references
                    .filterKeys { it !in coordinates }
                    .flatMap { [via, first] ->
                        offsets[via].orEmpty().mapNotNull { [reference, second] ->
                            if (reference in coordinates) null
                            else newOffset(name, reference, first + second)
                        }
                    }
            }

    fun State.absoluteLocations(): List<Pair<String, Instruction.At>> =
        offsets.flatMap { [name, references] ->
            references.mapNotNull { [reference, offset] ->
                newLocation(name, coordinates[reference]?.let { it + offset })
            }
        }

    fun State.midpointLocations(): List<Pair<String, Instruction.At>> = midpoints.flatMap { m ->
        val first = coordinates[m.first]
        val second = coordinates[m.second]
        val middle = coordinates[m.name]

        listOfNotNull(
            newLocation(
                m.name,
                if (first != null && second != null) (first + second) / 2 else null,
            ),
            newLocation(
                m.first,
                if (middle != null && second != null) middle + middle - second else null,
            ),
        )
    }

    fun State.midpointOffsets(): List<Pair<String, Instruction.From>> = midpoints.flatMap { m ->
        listOfNotNull(
            newOffset(m.second, m.name, offset(m.name, m.first)),
            newOffset(m.name, m.first, offset(m.second, m.first)?.let { it / 2 }),
        )
    }

    fun State.parallelMidpointOffsets(): List<Pair<String, Instruction.From>> =
        midpoints.pairs().mapNotNull { [m, n] ->
            val first = offset(m.first, n.first)
            val second = offset(m.second, n.second)

            if (first != null && second != null) newOffset(m.name, n.name, (first + second) / 2)
            else null
        }

    fun State.parallelEndpointOffsets(): List<Pair<String, Instruction.From>> =
        midpoints.pairs().mapNotNull { [m, n] ->
            val middle = offset(m.name, n.name)
            val second = offset(m.second, n.second)

            if (middle != null && second != null)
                newOffset(m.first, n.first, middle + middle - second)
            else null
        }

    fun State.derive(): List<Pair<String, Instruction>> =
        inverseOffsets() +
            transitiveOffsets() +
            absoluteLocations() +
            midpointLocations() +
            midpointOffsets() +
            parallelMidpointOffsets() +
            parallelEndpointOffsets()

    tailrec fun State.locate(name: String): Point2D =
        also { println("locate $name: ${coordinates.size} locations.") }.coordinates[name]
            ?: (this + derive()).locate(name)

    fun List<Pair<String, Instruction>>.locate(name: String): Point2D {
        fun loop(name: String): Point2D =
            when (val instruction = first { it.first == name }.second) {
                is Instruction.At -> instruction.coordinates
                is Instruction.From -> loop(instruction.reference) + instruction.offset
                is Instruction.Between -> (loop(instruction.first) + loop(instruction.second)) / 2
            }

        return loop(name)
    }

    override fun part1(): String = instructions.locate("SHOVEL").let { "${it.x},${it.y}" }

    override fun part2(): String = state.locate("X").let { "${it.x},${it.y}" }
}
