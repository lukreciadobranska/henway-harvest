package com.bilqoho9.mumfiv.domain.usecase

import com.bilqoho9.mumfiv.core.config.GameConfig
import com.bilqoho9.mumfiv.domain.model.FieldLayout
import com.bilqoho9.mumfiv.domain.model.FieldRules
import com.bilqoho9.mumfiv.domain.model.Move
import com.bilqoho9.mumfiv.domain.model.Ripeness

class VerifyFieldSolvableUseCase {

    private val steps = listOf(Move.UP, Move.DOWN, Move.LEFT, Move.RIGHT, Move.HOLD)

    operator fun invoke(layout: FieldLayout): Boolean {
        val horizon = GameConfig.MAX_PLAN_BEATS
        val reach = reachable(layout, horizon)
        if (!barnReachable(layout, reach, horizon)) return false
        if (harvestable(layout, reach, horizon) < layout.quota) return false
        if (!blindWalkerSurvives(layout, 2)) return false
        if (!greedyWalkerSurvives(layout, 18)) return false
        return true
    }

    private fun reachable(layout: FieldLayout, horizon: Int): Array<Array<BooleanArray>> {
        val reach = Array(GameConfig.ROWS) { Array(GameConfig.COLS) { BooleanArray(horizon + 1) } }
        reach[GameConfig.BARN_ROW][layout.barnCol][0] = true
        for (beat in 0 until horizon) {
            val laneBeats = List(layout.lanes.size) { beat }
            for (row in 0 until GameConfig.ROWS) {
                for (col in 0 until GameConfig.COLS) {
                    if (!reach[row][col][beat]) continue
                    for (move in steps) {
                        val step = FieldRules.target(row, col, move)
                        if (!FieldRules.inBounds(step.first, step.second)) continue
                        if (FieldRules.caughtAt(layout, step.first, step.second, laneBeats, emptySet())) continue
                        reach[step.first][step.second][beat + 1] = true
                    }
                }
            }
        }
        return reach
    }

    private fun barnReachable(
        layout: FieldLayout,
        reach: Array<Array<BooleanArray>>,
        horizon: Int
    ): Boolean {
        for (beat in 1..horizon) {
            if (reach[GameConfig.BARN_ROW][layout.barnCol][beat]) return true
        }
        return false
    }

    private fun harvestable(
        layout: FieldLayout,
        reach: Array<Array<BooleanArray>>,
        horizon: Int
    ): Int {
        var count = 0
        for (crop in layout.crops) {
            val from = maxOf(1, crop.ripeFrom)
            val until = minOf(horizon, crop.ripeUntil)
            var ok = false
            var beat = from
            while (beat <= until) {
                if (reach[crop.row][crop.col][beat]) {
                    ok = true
                    break
                }
                beat++
            }
            if (ok) count++
        }
        return count
    }

    private fun blindWalkerSurvives(layout: FieldLayout, beats: Int): Boolean {
        var row = GameConfig.BARN_ROW
        val col = layout.barnCol
        for (beat in 0 until beats) {
            val laneBeats = List(layout.lanes.size) { beat }
            val next = if (row > 0) row - 1 else row
            if (FieldRules.caughtAt(layout, next, col, laneBeats, emptySet())) return false
            row = next
        }
        return true
    }

    private fun greedyWalkerSurvives(layout: FieldLayout, beats: Int): Boolean {
        var row = GameConfig.BARN_ROW
        var col = layout.barnCol
        val lifted = HashSet<Int>()
        for (beat in 0 until beats) {
            val laneBeats = List(layout.lanes.size) { beat }
            var bestRow = -1
            var bestCol = -1
            var bestScore = Int.MIN_VALUE
            for (move in steps) {
                val step = FieldRules.target(row, col, move)
                if (!FieldRules.inBounds(step.first, step.second)) continue
                if (FieldRules.caughtAt(layout, step.first, step.second, laneBeats, emptySet())) continue
                val crop = layout.crops.firstOrNull {
                    it.row == step.first && it.col == step.second && !lifted.contains(it.id)
                }
                val ripe = crop != null && FieldRules.ripeness(crop, beat + 1) == Ripeness.RIPE
                val score = if (ripe) 2 else if (move == Move.HOLD) 0 else 1
                if (score > bestScore) {
                    bestScore = score
                    bestRow = step.first
                    bestCol = step.second
                }
            }
            if (bestRow < 0) return false
            row = bestRow
            col = bestCol
            layout.crops.firstOrNull { it.row == row && it.col == col }?.let { lifted.add(it.id) }
        }
        return true
    }
}
