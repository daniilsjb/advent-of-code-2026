package day08

import java.io.File

fun main() {
    val data = parse("src/main/kotlin/day08/Day08.txt")

    println("🎄 Day 08 🎄")

    println()

    println("[Part 1]")
    println("Answer: ${part1(data)}")

    println()

    println("[Part 2]")
    println("Answer: ${part2(data)}")
}

private data class Parameters(
    val seed: String,
    val start: Long,
    val length: Long,
)

private fun parse(path: String): Parameters {
    val (seed, start, length) = File(path).readLines()
    return Parameters(
        seed = seed.split(' ').last(),
        start = start.split(' ').last().toLong(),
        length = length.split(' ').last().toLong(),
    )
}

private tailrec fun f(seed: String, n: Long): Char {
    if (n <= seed.length) {
        return seed[n.toInt() - 1]
    }

    var offset = n - seed.length
    var step = 1
    while (offset > step) {
        offset -= step
        step++
    }

    return f(seed, 2 * step - offset)
}

private fun solve(seed: String, start: Long, length: Long): String =
    (start until start + length).map { n -> f(seed, n) }.joinToString("")

private fun part1(data: Parameters): String =
    solve(seed = data.seed, start = data.start, length = data.length)

private fun part2(data: Parameters): String =
    solve(seed = data.seed, start = data.start + 100000000000000L, length = data.length)
