package solutions.aoc2026

import solutions.utils.AoCProblem

fun main() {
    Day1().runAllSolutions()
}

class Day1 : AoCProblem() {

    override val testInput = listOf(
        "57",
        "57",
        "55",
        "57",
        "76",
        "78",
        "57",
        "45",
        "43",
        "78",
        "43",
        "76",
        "43",
        "78",
        "57",
        "45",
        "57",
        "76",
        "43",
        "43",
        "76"
    )

    fun solution1(input: List<String>) {
        val map = mutableMapOf<String, Int>()
        var finalMultipliedValue: Long = 1

        input.forEach { map[it] = map.getOrDefault(it, 0) + 1 }

        map.toList().sortedByDescending { it.second }.take(3).forEach { finalMultipliedValue *= it.first.toInt() }

        println("Final Multiplied Value: $finalMultipliedValue")
    }

    fun solution2(input: List<String>) {
        val map = mutableMapOf<String, Int>()
        var finalMultipliedValue: Long = 1

        input.forEach { map[it] = map.getOrDefault(it, 0) + 1 }

        map.toList().sortedBy { it.second }.take(3).forEach { finalMultipliedValue *= it.first.toInt() }

        println("Final Multiplied Value: $finalMultipliedValue")
    }
}
