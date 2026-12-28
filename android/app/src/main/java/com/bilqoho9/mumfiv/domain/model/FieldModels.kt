package com.bilqoho9.mumfiv.domain.model

enum class Ripeness { GREEN, RIPE, OVERRIPE }

enum class Move { LEFT, RIGHT, UP, DOWN, HOLD, WHISTLE }

enum class RunOutcome { CAUGHT, STORM, SEASON }

enum class StormPace { GENTLE, STEADY }

enum class BeatEvent { STEP, REFUSED, BASKET_FULL, NOT_RIPE, PICKED, BANKED, DAY_CLEARED, CAUGHT, STORM, SEASON }

data class Crop(
    val id: Int,
    val row: Int,
    val col: Int,
    val golden: Boolean,
    val ripeFrom: Int,
    val ripeUntil: Int
)

data class Lane(
    val row: Int,
    val dir: Int,
    val speed: Int,
    val startCols: List<Int>
)

data class FieldLayout(
    val day: Int,
    val seed: Long,
    val quota: Int,
    val barnCol: Int,
    val lanes: List<Lane>,
    val crops: List<Crop>
)

data class RunState(
    val layout: FieldLayout,
    val beat: Int,
    val laneBeats: List<Int>,
    val row: Int,
    val col: Int,
    val charges: Int,
    val basket: Int,
    val nerve: Int,
    val harvest: Int,
    val banked: Int,
    val quotaDone: Int,
    val daysCleared: Int,
    val lifted: Set<Int>
)

data class BeatResult(
    val state: RunState,
    val event: BeatEvent,
    val gained: Int
)

data class DayResult(
    val outcome: RunOutcome,
    val harvest: Int,
    val banked: Int,
    val spilled: Int,
    val daysCleared: Int,
    val day: Int,
    val record: Boolean
)

data class HarvestSettings(
    val pace: StormPace,
    val guideTrail: Boolean,
    val boldSheaves: Boolean
)

data class HarvestRecords(
    val bestHarvest: Int,
    val bestDay: Int,
    val daysCleared: Int
)

data class DayPlan(
    val quota: Int,
    val speeds: List<Int>,
    val tractors: List<Int>,
    val crops: Int,
    val golden: Int
)

object DayTable {
    private val PLANS = listOf(
        DayPlan(4, listOf(1, 1, 1, 1), listOf(1, 1, 1, 1), 8, 1),
        DayPlan(5, listOf(1, 1, 1, 2), listOf(1, 1, 1, 1), 9, 1),
        DayPlan(6, listOf(1, 1, 2, 1), listOf(1, 1, 2, 1), 10, 1),
        DayPlan(6, listOf(1, 2, 1, 2), listOf(1, 2, 1, 1), 11, 2),
        DayPlan(7, listOf(1, 2, 2, 1), listOf(1, 2, 2, 1), 11, 2),
        DayPlan(7, listOf(2, 1, 2, 2), listOf(2, 1, 2, 1), 12, 2),
        DayPlan(8, listOf(2, 2, 1, 2), listOf(2, 2, 1, 2), 12, 2),
        DayPlan(8, listOf(2, 2, 2, 1), listOf(2, 2, 2, 1), 13, 2)
    )

    fun plan(day: Int): DayPlan = PLANS[(day - 1).coerceIn(0, PLANS.lastIndex)]
}
