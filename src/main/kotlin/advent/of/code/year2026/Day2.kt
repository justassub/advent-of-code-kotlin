package advent.of.code.year2026

import advent.of.code.ContentReader
import advent.of.code.util.printResult

fun main() {
    val program = ContentReader.readFileAsText(2026, 2)

    var currentProgram = nextText.drop(1)

    fun findNextDistance(target: Char): Int {
        if (!currentProgram.contains(target)) {
            currentProgram += nextText
        }

        val index = currentProgram.indexOf(target) + 1
        currentProgram = currentProgram.substring(index)
        return index
    }

    program
        .fold(
            0,
            { acc, c -> acc + findNextDistance(c) },
        ).printResult()
}

private val order =
    listOf(
        Colour.RED,
        Colour.ORANGE,
        Colour.YELLOW,
        Colour.GREEN,
        Colour.BLUE,
        Colour.VIOLET,
    )

private val nextText = order.joinToString("") { it.text }

private enum class Colour(
    val text: String,
) {
    RED("r"),
    ORANGE("o"),
    YELLOW("y"),
    GREEN("g"),
    BLUE("b"),
    VIOLET("v"),
}
