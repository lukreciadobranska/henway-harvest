package com.bilqoho9.mumfiv.data.sample

import com.bilqoho9.mumfiv.domain.model.Crop
import com.bilqoho9.mumfiv.domain.model.FieldLayout
import com.bilqoho9.mumfiv.domain.model.Lane

object SampleData {

    val FALLBACK_FIELDS: List<FieldLayout> = listOf(
        field(
            day = 1, quota = 4, barnCol = 2,
            dirs = listOf(1, -1, 1, -1), speeds = listOf(1, 1, 1, 1),
            starts = listOf(listOf(0), listOf(4), listOf(2), listOf(5)),
            plots = listOf(
                intArrayOf(0, 3, 1, 0, 30),
                intArrayOf(1, 1, 0, 0, 30),
                intArrayOf(2, 4, 0, 1, 31),
                intArrayOf(3, 2, 0, 0, 30),
                intArrayOf(4, 5, 0, 2, 32),
                intArrayOf(5, 0, 0, 0, 30),
                intArrayOf(2, 0, 0, 3, 33),
                intArrayOf(4, 1, 0, 1, 31)
            )
        ),
        field(
            day = 2, quota = 5, barnCol = 4,
            dirs = listOf(-1, 1, -1, 1), speeds = listOf(1, 1, 1, 2),
            starts = listOf(listOf(3), listOf(0), listOf(5), listOf(1)),
            plots = listOf(
                intArrayOf(0, 1, 1, 0, 30),
                intArrayOf(1, 4, 0, 0, 30),
                intArrayOf(2, 2, 0, 1, 31),
                intArrayOf(3, 0, 0, 0, 30),
                intArrayOf(4, 3, 0, 2, 32),
                intArrayOf(5, 1, 0, 0, 30),
                intArrayOf(1, 0, 0, 3, 33),
                intArrayOf(3, 5, 0, 1, 31),
                intArrayOf(5, 5, 0, 0, 30)
            )
        ),
        field(
            day = 3, quota = 6, barnCol = 1,
            dirs = listOf(1, -1, 1, -1), speeds = listOf(1, 1, 2, 1),
            starts = listOf(listOf(5), listOf(2), listOf(0), listOf(3, 0)),
            plots = listOf(
                intArrayOf(0, 4, 1, 0, 30),
                intArrayOf(1, 2, 0, 0, 30),
                intArrayOf(2, 5, 0, 1, 31),
                intArrayOf(3, 3, 0, 0, 30),
                intArrayOf(4, 1, 0, 2, 32),
                intArrayOf(5, 4, 0, 0, 30),
                intArrayOf(2, 0, 0, 3, 33),
                intArrayOf(4, 4, 0, 1, 31),
                intArrayOf(1, 5, 0, 0, 30)
            )
        ),
        field(
            day = 4, quota = 7, barnCol = 3,
            dirs = listOf(-1, 1, -1, 1), speeds = listOf(1, 2, 1, 2),
            starts = listOf(listOf(1), listOf(4, 1), listOf(2), listOf(5)),
            plots = listOf(
                intArrayOf(0, 0, 1, 0, 30),
                intArrayOf(0, 5, 1, 1, 31),
                intArrayOf(1, 3, 0, 0, 30),
                intArrayOf(2, 1, 0, 1, 31),
                intArrayOf(3, 4, 0, 0, 30),
                intArrayOf(4, 2, 0, 2, 32),
                intArrayOf(5, 0, 0, 0, 30),
                intArrayOf(5, 5, 0, 1, 31),
                intArrayOf(2, 4, 0, 3, 33),
                intArrayOf(3, 1, 0, 0, 30)
            )
        ),
        field(
            day = 5, quota = 8, barnCol = 0,
            dirs = listOf(1, -1, 1, -1), speeds = listOf(1, 2, 2, 1),
            starts = listOf(listOf(2), listOf(5, 2), listOf(1, 4), listOf(0)),
            plots = listOf(
                intArrayOf(0, 2, 1, 0, 30),
                intArrayOf(0, 4, 1, 1, 31),
                intArrayOf(1, 0, 0, 0, 30),
                intArrayOf(2, 3, 0, 1, 31),
                intArrayOf(3, 5, 0, 0, 30),
                intArrayOf(4, 2, 0, 2, 32),
                intArrayOf(5, 3, 0, 0, 30),
                intArrayOf(5, 5, 0, 1, 31),
                intArrayOf(1, 4, 0, 3, 33),
                intArrayOf(3, 0, 0, 0, 30)
            )
        ),
        field(
            day = 6, quota = 8, barnCol = 5,
            dirs = listOf(-1, 1, -1, 1), speeds = listOf(2, 1, 2, 2),
            starts = listOf(listOf(0, 3), listOf(2), listOf(4, 1), listOf(5)),
            plots = listOf(
                intArrayOf(0, 1, 1, 0, 30),
                intArrayOf(0, 3, 1, 1, 31),
                intArrayOf(1, 5, 0, 0, 30),
                intArrayOf(2, 2, 0, 1, 31),
                intArrayOf(3, 0, 0, 0, 30),
                intArrayOf(4, 3, 0, 2, 32),
                intArrayOf(5, 1, 0, 0, 30),
                intArrayOf(5, 3, 0, 1, 31),
                intArrayOf(2, 5, 0, 3, 33),
                intArrayOf(4, 0, 0, 0, 30),
                intArrayOf(1, 2, 0, 2, 32)
            )
        ),
        field(
            day = 7, quota = 8, barnCol = 2,
            dirs = listOf(1, -1, 1, -1), speeds = listOf(2, 2, 1, 2),
            starts = listOf(listOf(1, 4), listOf(3, 0), listOf(5), listOf(2, 5)),
            plots = listOf(
                intArrayOf(0, 0, 1, 0, 30),
                intArrayOf(0, 5, 1, 1, 31),
                intArrayOf(1, 2, 0, 0, 30),
                intArrayOf(2, 4, 0, 1, 31),
                intArrayOf(3, 1, 0, 0, 30),
                intArrayOf(4, 5, 0, 2, 32),
                intArrayOf(5, 0, 0, 0, 30),
                intArrayOf(5, 4, 0, 1, 31),
                intArrayOf(2, 1, 0, 3, 33),
                intArrayOf(3, 4, 0, 0, 30),
                intArrayOf(1, 5, 0, 2, 32)
            )
        ),
        field(
            day = 8, quota = 8, barnCol = 4,
            dirs = listOf(-1, 1, -1, 1), speeds = listOf(2, 2, 2, 1),
            starts = listOf(listOf(2, 5), listOf(0, 3), listOf(1, 4), listOf(3)),
            plots = listOf(
                intArrayOf(0, 2, 1, 0, 30),
                intArrayOf(0, 4, 1, 1, 31),
                intArrayOf(1, 1, 0, 0, 30),
                intArrayOf(2, 3, 0, 1, 31),
                intArrayOf(3, 5, 0, 0, 30),
                intArrayOf(4, 0, 0, 2, 32),
                intArrayOf(5, 2, 0, 0, 30),
                intArrayOf(5, 5, 0, 1, 31),
                intArrayOf(2, 0, 0, 3, 33),
                intArrayOf(3, 2, 0, 0, 30),
                intArrayOf(1, 4, 0, 2, 32),
                intArrayOf(4, 3, 0, 1, 31)
            )
        )
    )

    private fun field(
        day: Int,
        quota: Int,
        barnCol: Int,
        dirs: List<Int>,
        speeds: List<Int>,
        starts: List<List<Int>>,
        plots: List<IntArray>
    ): FieldLayout {
        val lanes = dirs.indices.map { index ->
            Lane(row = index + 1, dir = dirs[index], speed = speeds[index], startCols = starts[index])
        }
        val crops = plots.mapIndexed { index, plot ->
            Crop(
                id = index,
                row = plot[0],
                col = plot[1],
                golden = plot[2] == 1,
                ripeFrom = plot[3],
                ripeUntil = plot[4]
            )
        }
        return FieldLayout(day, 0L, quota, barnCol, lanes, crops)
    }
}
