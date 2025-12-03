package solutions.aoc2025

import solutions.utils.AoCProblem
import kotlin.math.pow

fun main() {
    Day3().runSolution(2)
}

class Day3 : AoCProblem() {

    override val testInput = listOf(
        "987654321111111",
        "811111111111119",
        "234234234234278",
        "818181911112111"
    )

    fun solution1(input: List<String>) {
        var totalOutputJoltage = 0

        input.forEach { bank ->
            bank.map { it.digitToInt() }.let { batteries ->
                var (firstDigit, firstDigitIndex) = 0 to 0

                batteries.subList(0, batteries.size - 1).forEachIndexed { index, batteryValue ->
                    if (batteryValue > firstDigit) {
                        firstDigit = batteryValue
                        firstDigitIndex = index
                    }
                }

                val secondDigit = batteries.subList(firstDigitIndex + 1, batteries.size).max()

                totalOutputJoltage += (firstDigit * 10) + secondDigit
            }
        }

        println("Total output joltage $totalOutputJoltage")
    }

    fun solution2(input: List<String>) {
        var totalOutputJoltage = 0L

        input.forEach { bank ->
            bank.map { it.digitToInt() }.let { batteries ->
                val digits = mutableListOf<Int>()
                var nextDigitIndex = 0

                repeat(12) { iterationCount ->
                    var (currentDigit, currentDigitIndex) = 0 to 0

                    batteries.subList(nextDigitIndex, batteries.size - (11 - iterationCount)).forEachIndexed { index, batteryValue ->
                        if (batteryValue > currentDigit) {
                            currentDigit = batteryValue
                            currentDigitIndex = index
                        }
                    }

                    nextDigitIndex += currentDigitIndex + 1
                    digits.add(0, currentDigit)
                }

                val outputForBank = digits.foldIndexed(initial = 0L) { index, acc, batteryValue ->
                    acc + (batteryValue * 10.toDouble().pow(index).toLong())
                }

                println("Selected batteries for bank ${digits.reversed()}")
                println("Output for bank $outputForBank")

                totalOutputJoltage += outputForBank
            }
        }

        println("Total output joltage $totalOutputJoltage")
    }
}
