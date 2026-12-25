package day06

import java.io.File

fun main() {
    val data = parse("src/main/kotlin/day06/Day06.txt")

    println("🎄 Day 06 🎄")

    println()

    println("[Part 1]")
    println("Answer: ${part1(data)}")

    println()

    println("[Part 2]")
    println("Answer: ${part2(data)}")
}

private typealias Vertex = String
private typealias Graph = Map<Vertex, Set<Vertex>>

private fun parse(path: String): Graph {
    val graph = mutableMapOf<Vertex, MutableSet<Vertex>>()
    File(path).useLines { lines ->
        for (line in lines) {
            for ((u, v) in line.toEdges()) {
                graph.getOrPut(u) { mutableSetOf() }.add(v)
                graph.getOrPut(v) { mutableSetOf() }.add(u)
            }
        }
    }
    return graph
}

private fun String.toEdges(): List<Pair<Vertex, Vertex>> {
    val (from, to) = split("-")
    val neighbors = to.split(",")
    return neighbors.map { from to it }
}

private fun part1(data: Graph): Vertex {
    val eccentricities = mutableMapOf<Vertex, Int>()

    for ((vertex, neighbors) in data) {
        var eccentricity = 0
        val visited = mutableSetOf(vertex)

        val queue = ArrayDeque<Pair<Int, Vertex>>()
        queue += neighbors.map { 1 to it }

        while (queue.isNotEmpty()) {
            val (distance, other) = queue.removeFirstOrNull() ?: break
            if (other in visited) continue
            visited += other

            eccentricity = eccentricity.coerceAtLeast(distance)
            for (next in data[other] ?: continue) {
                queue += distance + 1 to next
            }
        }

        eccentricities[vertex] = eccentricity
    }

    return eccentricities.minBy { it.value }.key
}

private fun part2(data: Graph): Vertex {
    TODO()
}
