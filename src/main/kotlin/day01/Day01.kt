package day01

import java.io.File

fun main() {
    val data = parse("src/main/kotlin/day01/Day01.txt")

    println("🎄 Day 01 🎄")

    println()

    println("[Part 1]")
    println("Answer: ${part1(data)}")

    println()

    println("[Part 2]")
    println("Answer: ${part2(data)}")
}

private fun parse(path: String): List<Int> =
    File(path).readLines().map { it.toInt() }

private fun part1(data: List<Int>): Int =
    data.groupingBy { it }.eachCount()
        .entries
        .sortedByDescending { it.value }
        .take(3)
        .map { it.key }
        .fold(1, Int::times)

private fun part2(data: List<Int>): Int =
    data.groupingBy { it }.eachCount()
        .entries
        .sortedBy { it.value }
        .take(3)
        .map { it.key }
        .fold(1, Int::times)
