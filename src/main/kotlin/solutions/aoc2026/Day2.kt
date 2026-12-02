package solutions.aoc2026

import solutions.utils.AoCProblem
import kotlin.math.abs

fun main() {
    Day2().runSolution(2)
}

class Day2 : AoCProblem() {

    override val testInput = listOf(
        "groovyyoyo"
    )

    fun solution1(input: List<String>) {
        var totalDistance = 0

        input.first().toMutableList()
            .apply { add(0, 'r') }
            .windowed(2)
            .forEach { waypoints ->
                totalDistance += waypoints.map { it.convertWaypointToIndex() }
                    .let { (first, second) -> distanceBetweenWaypoints(first, second) }
            }

        println("Total distance: $totalDistance")
    }

    fun solution2(input: List<String>) {
        var totalDistance = 0

        //  Brute force method using the solution from part 1 and a sort
        //        testInput.first().toMutableList()
        //            .apply { add(0, 'r') }
        //            .sortedByDescending { distanceBetweenWaypoints('r'.convertWaypointToIndex(), it.convertWaypointToIndex()) }
        //            .windowed(2)
        //            .forEach { waypoints ->
        //                totalDistance += waypoints.map { it.convertWaypointToIndex() }
        //                    .let { (first, second) -> distanceBetweenWaypoints(first, second) }
        //            }

        // Iterate the list once, count occurences of waypoints, and use MATH to calculate max distance possible
        val waypointCountMap = buildMap<Char, Int>() {
            input.first().toMutableList()
                .apply { add(0, 'r') }
                .forEach { waypoint ->
                    set(waypoint, getOrDefault(waypoint, 0) + 1)
                }
        }.toSortedMap { first, second ->
            distanceBetweenWaypoints('r'.convertWaypointToIndex(), second.convertWaypointToIndex()) -
                    distanceBetweenWaypoints('r'.convertWaypointToIndex(), first.convertWaypointToIndex())
        }

        waypointCountMap.forEach { (waypoint, count) -> totalDistance += (count - 1) * 6 }
        waypointCountMap.keys.windowed(2)
            .forEach { waypoints ->
                totalDistance += waypoints.map { it.convertWaypointToIndex() }
                    .let { (first, second) -> distanceBetweenWaypoints(first, second) }
            }

        println("Total distance: $totalDistance")
    }

    private fun Char.convertWaypointToIndex() = when (this) {
        'r' -> 0
        'o' -> 1
        'y' -> 2
        'g' -> 3
        'b' -> 4
        'v' -> 5
        else -> throw IllegalArgumentException()
    }

    private fun distanceBetweenWaypoints(first: Int, second: Int) = (second - first).let { if (it > 0) it else 6 - abs(it) }
}
