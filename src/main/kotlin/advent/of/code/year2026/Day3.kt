package advent.of.code.year2026

import advent.of.code.ContentReader
import advent.of.code.util.Point
import advent.of.code.util.PointBuilder.createPointsWithValuesFromLines
import advent.of.code.util.printResult
import advent.of.code.util.recreateVertically

fun main() {
    val map = createPointsWithValuesFromLines(ContentReader.readFileAsLines(2026, 3))
    val trees = map.filter { it.value == '#' }.map { it.key }.toSet()

    fun canDrawSquare(
        tree1: Point,
        tree2: Point,
    ): Boolean {
        val squareDiff = tree2.x - tree1.x
        return trees.contains(tree1.recreateVertically(squareDiff)) &&
            trees.contains(
                tree2.recreateVertically(
                    squareDiff,
                ),
            )
    }
    trees
        .sumOf { t -> trees.filter { it.x > t.x && it.y == t.y }.count { canDrawSquare(t, it) } }
        .printResult()
}
