package day11

import java.io.File

fun main() {
    val data = parse("src/main/kotlin/day11/Day11.txt")

    println("🎄 Day 11 🎄")

    println()

    println("[Part 1]")
    println("Answer: ${part1(data)}")

    println()

    println("[Part 2]")
    println("Answer: ${part2(data)}")
}

val RE_ADD = """acc\s*=\s*acc\s*\+\s*([+-]?\d+)\s*(?:if\s*acc\s*([><])\s*([+-]?\d+))?""".toRegex()
val RE_SUB = """acc\s*=\s*([+-]?\d+)\s*-\s*acc\s*(?:if\s*acc\s*([><])\s*([+-]?\d+))?""".toRegex()

sealed interface Operation {
    data class Add(val value: Long) : Operation
    data class Sub(val value: Long) : Operation
}

private data class Instruction(
    val operation: Operation,
    val condition: Comparison? = null,
)

enum class Sign { GT, LT }

private data class Comparison(
    val sign: Sign,
    val value: Long,
)

private fun String.toInstruction(): Instruction {
    val matchAdd = RE_ADD.matchEntire(this)
    if (matchAdd != null) {
        val (value, sign, comparand) = matchAdd.destructured
        val operation = Operation.Add(value.toLong())
        return when (sign) {
            ">" -> Instruction(operation, Comparison(Sign.GT, comparand.toLong()))
            "<" -> Instruction(operation, Comparison(Sign.LT, comparand.toLong()))
            else -> Instruction(operation)
        }
    }

    val matchSub = RE_SUB.matchEntire(this)
    if (matchSub != null) {
        val (value, sign, comparand) = matchSub.destructured
        val operation = Operation.Sub(value.toLong())
        return when (sign) {
            ">" -> Instruction(operation, Comparison(Sign.GT, comparand.toLong()))
            "<" -> Instruction(operation, Comparison(Sign.LT, comparand.toLong()))
            else -> Instruction(operation)
        }
    }

    error("Invalid: $this")
}

private fun parse(path: String): List<Instruction> =
    File(path).readLines().map { it.toInstruction() }

private fun Instruction.applyTo(acc: Long): Long {
    if (condition != null) {
        when (condition.sign) {
            Sign.GT -> if (acc <= condition.value) return acc
            Sign.LT -> if (acc >= condition.value) return acc
        }
    }

    return when (operation) {
        is Operation.Add -> operation.value + acc
        is Operation.Sub -> operation.value - acc
    }
}

private fun part1(data: List<Instruction>): Long =
    data.fold(2026L) { acc, instruction -> instruction.applyTo(acc) }

private fun part2(data: List<Instruction>): Long =
    TODO()
