package day04

import java.io.File

fun main() {
    val data = parse("src/main/kotlin/day04/Day04.txt")

    println("🎄 Day 04 🎄")

    println()

    println("[Part 1]")
    println("Answer: ${part1(data)}")

    println()

    println("[Part 2]")
    println("Answer: ${part2(data)}")
}

private fun parse(path: String): List<String> =
    File(path).readLines()

private fun exists(length: Int, barcode: String): Boolean {
    for (i in 0 until length) {
        val printed = generateSequence(i) { it + length }
            .takeWhile { it < barcode.length }
            .map { barcode[it] }
            .filter { it != '?' }
            .toSet()

        if (printed.size > 1) {
            return false
        }
    }
    return true
}

private fun solve(barcode: String): Int =
    (1..barcode.length).first { length -> exists(length, barcode) }

private fun part1(data: List<String>): Int =
    data.sumOf { solve(it) }

private fun part2(data: List<String>): Int =
    solve(data.joinToString(""))
