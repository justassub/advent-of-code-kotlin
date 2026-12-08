package advent.of.code.year2026

import advent.of.code.util.printResult

fun main() {
    val password = "gncqthjs"
    val start = 1391
    val length = 16

    generateSequence(1) { it + 1 }
        .runningFold(password) { password, index ->
            password +
                password
                    .substring(index - 1, index * 2 - 1)
                    .reversed()
        }.first { it.length >= start + length }
        .substring(start - 1, start + length - 1)
        .printResult()
}
