package advent.of.code.year2026

import advent.of.code.ContentReader
import advent.of.code.util.Point

fun main() {
    val lines = ContentReader.readFileAsLines(2026, 7)
    val (shovelA, shovelB) =
        lines
            .find { it.contains("SHOVEL is between ") }!!
            .split("between ")[1]
            .split(" and ")
            .let { it[0] to it[1] }

    val locations = mutableMapOf<String, Point>()

    val unknown = lines.toMutableList()

    unknown.removeIf { it.startsWith("SHOVEL is between") }

    addSimpleCases(unknown, locations)
    while (!locations.contains(shovelA) || !locations.contains(shovelB)) {
        solve(unknown, locations)
    }

    val location1 = locations.getValue(shovelA)
    val location2 = locations.getValue(shovelB)

    print("${(location1.x + location2.x) / 2},${(location1.y + location2.y) / 2}")
}

private fun solve(
    unknown: MutableList<String>,
    known: MutableMap<String, Point>,
) {
    val solvedLines = mutableListOf<String>()
    for (line in unknown) {
        if (!line.contains("between")) {
            if (solveFromSingleLocation(line, known)) {
                solvedLines.add(line)
            }
        } else {
            if (solveFromMultipleLocation(line, known)) {
                solvedLines.add(line)
            }
        }
    }
    unknown.removeAll(solvedLines)
}

private fun solveFromMultipleLocation(
    line: String,
    known: MutableMap<String, Point>,
): Boolean {
    val isAt = Regex("""(.*?) is between (.*?) and (.*?)""")
    isAt
        .matchEntire(line)!!
        .destructured
        .let { (name, d1, d2) ->
            if (!known.contains(d1) || !known.contains(d2)) {
                // DO NOTHING
                return false
            } else {
                val destination1 = known.getValue(d1)
                val destination2 = known.getValue(d2)
                known[name] = Point((destination1.x + destination2.x) / 2, (destination1.y + destination2.y) / 2)
                return true
            }
        }
}

private fun solveFromSingleLocation(
    line: String,
    known: MutableMap<String, Point>,
): Boolean {
    val isAt = Regex("""(.*?) is (.*?),(.*?) from (.*?)""")

    isAt
        .matchEntire(line)!!
        .destructured
        .let { (name, x, y, destination) ->
            if (!known.contains(destination)) {
                // DO NOTHING
                return false
            } else {
                val d = known[destination]!!
                known[name] = Point(d.x + x.toInt(), d.y + y.toInt())
                return true
            }
        }
}

private fun addSimpleCases(
    unknown: MutableList<String>,
    known: MutableMap<String, Point>,
) {
    val isAt = Regex("""(.*?) is at (.*?),(.*?)""")

    val simple = unknown.filter { it.matches(isAt) }

    unknown.removeAll(simple)
    simple
        .forEach {
            isAt
                .matchEntire(it)
                ?.destructured
                ?.let { (name, x, y) -> known[name] = Point(x.toInt(), y.toInt()) }
        }
}
