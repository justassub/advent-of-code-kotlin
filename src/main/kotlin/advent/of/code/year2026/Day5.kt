package advent.of.code.year2026

import advent.of.code.util.printResult

fun main() {
    val actions =
        listOf(
            Replace(1, 9),
            Append(7),
            Append(9),
            Multiply(5),
            BackSpace,
            Multiply(9),
            Oct,
            Divide(3),
            Replace(0, 4),
        )

    val roundCount = 9
    val totalRounds = mutableSetOf<Int>()
    var lastRound = actions.map { ActionRunner(mutableListOf(it)) }

    totalRounds.addAll(lastRound.map { it.solve() })

    repeat((1..<roundCount).count()) {
        lastRound =
            lastRound.flatMap { ar ->
                actions.map { a -> ActionRunner(ar.actions + a) }
            }
        totalRounds.addAll(lastRound.map { it.solve() })
    }

    totalRounds
        .sum()
        .printResult()
}

private data class ActionRunner(
    val actions: List<Action>,
) {
    fun solve(): Int = actions.fold(0) { acc, a -> a.makeActionWithValidation(acc) }
}

private abstract class Action {
    abstract fun makeAction(n: Int): Int

    fun makeActionWithValidation(n: Int): Int {
        val newValue = makeAction(n)
        return if (newValue < 9999) {
            newValue
        } else {
            n
        }
    }
}

private data class Append(
    val digit: Int,
) : Action() {
    override fun makeAction(n: Int): Int = "$n$digit".toInt()
}

private data class Multiply(
    val digit: Int,
) : Action() {
    override fun makeAction(n: Int): Int = digit * n
}

private data class Divide(
    val digit: Int,
) : Action() {
    override fun makeAction(n: Int): Int = n / digit
}

private data class Replace(
    val digitFrom: Int,
    val digitTo: Int,
) : Action() {
    override fun makeAction(n: Int): Int = n.toString().replace(digitFrom.toString(), digitTo.toString()).toInt()
}

private object Oct : Action() {
    override fun makeAction(n: Int): Int = n.toString(8).toInt()
}

private object BackSpace : Action() {
    override fun makeAction(n: Int): Int {
        val stringValue = n.toString()
        return if (stringValue.length <= 1) {
            0
        } else {
            stringValue.dropLast(1).toInt()
        }
    }
}
