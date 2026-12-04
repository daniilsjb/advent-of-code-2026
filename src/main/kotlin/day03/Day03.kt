package day03

import java.io.File

fun main() {
    val data = parse("src/main/kotlin/day03/Day03.txt")

    println("🎄 Day 03 🎄")

    println()

    println("[Part 1]")
    println("Answer: ${part1(data)}")

    println()

    println("[Part 2]")
    println("Answer: ${part2(data)}")
}

private data class Point(val x: Int, val y: Int)

private fun parse(path: String): List<Point> {
    val points = mutableListOf<Point>()
    val rows = File(path).readLines()
    for ((y, row) in rows.withIndex()) {
        for ((x, col) in row.withIndex()) {
            if (col == '#') {
                points += Point(x, y)
            }
        }
    }
    return points
}

private fun part1(data: List<Point>): Int {
    var squares = 0

    for ((x1, y1) in data) {
        for ((x2, y2) in data.filter { (x, y) -> y == y1 && x > x1 }) {
            val d = x2 - x1

            val p3 = Point(x1 + 0, y1 + d)
            if (!data.contains(p3)) continue

            val p4 = Point(x1 + d, y2 + d)
            if (!data.contains(p4)) continue

            squares += 1
        }
    }

    return squares
}

private fun part2(data: List<Point>): Int {
    var squares = 0

    for (p1 in data) {
        for (p2 in data) {
            if (p1 == p2) continue

            val dx = p2.x - p1.x
            val dy = p2.y - p1.y

            val p3 = Point(p2.x - dy, p2.y + dx)
            if (!data.contains(p3)) continue

            val p4 = Point(p3.x - dx, p3.y - dy)
            if (!data.contains(p4)) continue

            squares += 1
        }
    }

    return squares / 4
}
