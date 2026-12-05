package day05

import java.io.File

fun main() {
    val data = parse("src/main/kotlin/day05/Day05.txt")

    println("🎄 Day 05 🎄")

    println()

    println("[Part 1]")
    println("Answer: ${part1(data)}")

    println()

    println("[Part 2]")
    println("Answer: ${part2(data)}")
}

private sealed interface Button {
    data class Press(val digit: Int) : Button
    data class Divide(val digit: Int) : Button
    data class Multiply(val digit: Int) : Button
    data class Replace(val from: Char, val to: Char) : Button
    object Octal : Button
    object Backspace : Button
}

private fun parse(path: String): List<Button> =
    File(path).readText().trim().split(' ').map(String::toButton)

private fun String.toButton(): Button {
    val label = trim('[', ']')
    return if (label == "bksp") {
        Button.Backspace
    } else if (label == "oct") {
        Button.Octal
    } else if (label.startsWith('*')) {
        Button.Multiply(label.last().digitToInt())
    } else if (label.startsWith('/')) {
        Button.Divide(label.last().digitToInt())
    } else if (label.contains("->")) {
        Button.Replace(label.first(), label.last())
    } else {
        Button.Press(label.toInt())
    }
}

private fun press(display: Int, button: Button): Int = when (button) {
    is Button.Press -> display * 10 + button.digit
    is Button.Divide -> display / button.digit
    is Button.Multiply -> display * button.digit
    is Button.Replace -> display.toString().replace(button.from, button.to).toInt()
    is Button.Octal -> display.toString(8).toInt()
    is Button.Backspace -> display / 10
}

private fun part1(data: List<Button>): Int {
    val numbers = mutableSetOf(0)

    val queue = ArrayDeque<Pair<Int, List<Button>>>()
    data.forEach { queue += 0 to listOf(it) }

    while (queue.isNotEmpty()) {
        val (start, buttons) = queue.removeFirstOrNull() ?: continue
        val updated = press(start, buttons.last())

        numbers += updated

        if (buttons.size < 3) {
            for (next in data) {
                queue += updated to buttons + next
            }
        }
    }

    return numbers.sum()
}

private fun part2(data: List<Button>): Int {
    val numbers = mutableSetOf(0)
    val visited = mutableSetOf<Pair<Int, Button>>()

    val queue = ArrayDeque<Pair<Int, Button>>()
    data.forEach { queue += 0 to it }

    while (queue.isNotEmpty()) {
        val (start, button) = queue.removeFirstOrNull() ?: continue
        visited += start to button

        val updated = press(start, button)
        if (updated == start || updated > 9999) continue

        numbers += updated

        for (next in data) {
            val state = updated to next
            if (state !in visited) {
                queue += state
            }
        }
    }

    return numbers.sum()
}
