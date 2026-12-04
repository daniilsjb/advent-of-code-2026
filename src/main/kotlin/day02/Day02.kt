package day02

import java.io.File

fun main() {
    val data = parse("src/main/kotlin/day02/Day02.txt")

    println("🎄 Day 02 🎄")

    println()

    println("[Part 1]")
    println("Answer: ${part1(data)}")

    println()

    println("[Part 2]")
    println("Answer: ${part2(data)}")
}

private fun parse(path: String): List<Int> =
    File(path)
        .readText()
        .trim()
        .map { it.toOffset() }

private fun part1(data: List<Int>): Int {
    var total = 0
    var color = 0

    for (next in data) {
        total += if (next > color) {
            next - color
        } else {
            next + (6 - color)
        }
        color = next
    }

    return total
}

private fun part2(data: List<Int>): Int =
    part1(data.map { if (it == 0) 6 else it }.sortedDescending())

private fun Char.toOffset(): Int = when (this) {
    'r' -> 0
    'o' -> 1
    'y' -> 2
    'g' -> 3
    'b' -> 4
    'v' -> 5
    else -> error("Invalid color")
}

