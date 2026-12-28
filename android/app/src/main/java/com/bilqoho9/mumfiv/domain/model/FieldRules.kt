package com.bilqoho9.mumfiv.domain.model

import com.bilqoho9.mumfiv.core.config.GameConfig
import kotlin.math.abs

object FieldRules {

    fun wrap(col: Int): Int = ((col % GameConfig.COLS) + GameConfig.COLS) % GameConfig.COLS

    fun tractorCol(startCol: Int, dir: Int, speed: Int, laneBeat: Int): Int =
        wrap(startCol + dir * speed * laneBeat)

    fun sweepCells(fromCol: Int, dir: Int, speed: Int): List<Int> {
        val cells = ArrayList<Int>(speed + 1)
        var current = fromCol
        cells.add(current)
        repeat(speed) {
            current = wrap(current + dir)
            cells.add(current)
        }
        return cells
    }

    fun lethalCells(fromCol: Int, dir: Int, speed: Int): List<Int> {
        val path = sweepCells(fromCol, dir, speed)
        return if (speed == 0 || path.size < 2) listOf(path.last()) else path.subList(1, path.size)
    }

    fun laneOf(layout: FieldLayout, row: Int): Lane? = layout.lanes.firstOrNull { it.row == row }

    fun laneIndex(layout: FieldLayout, row: Int): Int = layout.lanes.indexOfFirst { it.row == row }

    fun tractorColsAt(lane: Lane, laneBeat: Int): List<Int> =
        lane.startCols.map { tractorCol(it, lane.dir, lane.speed, laneBeat) }

    fun lethalColsForBeat(lane: Lane, laneBeat: Int, stalled: Boolean): List<Int> {
        val current = tractorColsAt(lane, laneBeat)
        if (stalled) return current
        return current.flatMap { lethalCells(it, lane.dir, lane.speed) }
    }

    fun caughtAt(
        layout: FieldLayout,
        row: Int,
        col: Int,
        laneBeats: List<Int>,
        stalledLanes: Set<Int>
    ): Boolean {
        val index = laneIndex(layout, row)
        if (index < 0) return false
        val lane = layout.lanes[index]
        val beat = laneBeats.getOrElse(index) { 0 }
        return col in lethalColsForBeat(lane, beat, stalledLanes.contains(index))
    }

    fun nextSweepCells(layout: FieldLayout, laneBeats: List<Int>): Set<Int> {
        val cells = HashSet<Int>()
        layout.lanes.forEachIndexed { index, lane ->
            val beat = laneBeats.getOrElse(index) { 0 }
            lethalColsForBeat(lane, beat, false).forEach { cells.add(lane.row * GameConfig.COLS + it) }
        }
        return cells
    }

    fun occupiedCells(layout: FieldLayout, laneBeats: List<Int>): List<Triple<Int, Int, Int>> {
        val pieces = ArrayList<Triple<Int, Int, Int>>()
        layout.lanes.forEachIndexed { index, lane ->
            val beat = laneBeats.getOrElse(index) { 0 }
            tractorColsAt(lane, beat).forEach { col -> pieces.add(Triple(lane.row, col, lane.dir)) }
        }
        return pieces
    }

    fun nearTractor(layout: FieldLayout, row: Int, col: Int, laneBeats: List<Int>): Boolean {
        layout.lanes.forEachIndexed { index, lane ->
            if (abs(lane.row - row) <= 1) {
                val beat = laneBeats.getOrElse(index) { 0 }
                tractorColsAt(lane, beat).forEach { tractorColumn ->
                    val sameCell = lane.row == row && tractorColumn == col
                    val sideways = lane.row == row && abs(tractorColumn - col) == 1
                    val stacked = abs(lane.row - row) == 1 && tractorColumn == col
                    if (!sameCell && (sideways || stacked)) return true
                }
            }
        }
        return false
    }

    fun ripeness(crop: Crop, beat: Int): Ripeness = when {
        beat < crop.ripeFrom -> Ripeness.GREEN
        beat <= crop.ripeUntil -> Ripeness.RIPE
        else -> Ripeness.OVERRIPE
    }

    fun target(row: Int, col: Int, move: Move): Pair<Int, Int> = when (move) {
        Move.LEFT -> row to col - 1
        Move.RIGHT -> row to col + 1
        Move.UP -> row - 1 to col
        Move.DOWN -> row + 1 to col
        else -> row to col
    }

    fun inBounds(row: Int, col: Int): Boolean =
        row in 0 until GameConfig.ROWS && col in 0 until GameConfig.COLS

    fun stalledFor(layout: FieldLayout, row: Int): Set<Int> {
        val stalled = HashSet<Int>()
        layout.lanes.forEachIndexed { index, lane ->
            if (abs(lane.row - row) <= 1) stalled.add(index)
        }
        return stalled
    }
}
