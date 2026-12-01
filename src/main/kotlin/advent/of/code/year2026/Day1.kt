package advent.of.code.year2026

import advent.of.code.ContentReader
import advent.of.code.util.multiply
import advent.of.code.util.printResult

fun main() {
    val numbers =
        ContentReader
            .readFileAsNumbers(2026, 1)
            .groupingBy { it }
            .eachCount()
            .toList()

    fun printAnswer(list: List<Pair<Int, Int>>) {
        list
            .map { it.first }
            .take(3)
            .multiply()
            .printResult()
    }

    numbers
        .sortedByDescending { k -> k.second }
        .let { printAnswer(it) }
    numbers
        .sortedBy { k -> k.second }
        .let { printAnswer(it) }
}
