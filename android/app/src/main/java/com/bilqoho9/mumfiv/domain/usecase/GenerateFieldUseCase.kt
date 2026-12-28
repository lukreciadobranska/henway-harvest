package com.bilqoho9.mumfiv.domain.usecase

import com.bilqoho9.mumfiv.core.config.GameConfig
import com.bilqoho9.mumfiv.domain.model.Crop
import com.bilqoho9.mumfiv.domain.model.DayTable
import com.bilqoho9.mumfiv.domain.model.FieldLayout
import com.bilqoho9.mumfiv.domain.model.Lane
import kotlin.math.abs
import kotlin.random.Random

class GenerateFieldUseCase(
    private val verify: VerifyFieldSolvableUseCase,
    private val fallbacks: List<FieldLayout>
) {

    operator fun invoke(day: Int, salt: Int): FieldLayout {
        for (attempt in 0 until GameConfig.MAX_LAYOUT_ATTEMPTS) {
            val seed = day.toLong() * 7919L xor
                (salt.toLong() * 104729L) xor
                (attempt.toLong() * 15485863L)
            val layout = build(day, seed)
            if (verify(layout)) return layout
        }
        val fallback = fallbacks[(day - 1).coerceIn(0, fallbacks.lastIndex)]
        return fallback.copy(day = day, seed = 0L, quota = DayTable.plan(day).quota)
    }

    private fun build(day: Int, seed: Long): FieldLayout {
        val random = Random(seed)
        val plan = DayTable.plan(day)
        val barnCol = random.nextInt(GameConfig.COLS)
        val lanes = ArrayList<Lane>(GameConfig.LAST_LANE_ROW - GameConfig.FIRST_LANE_ROW + 1)
        for (row in GameConfig.FIRST_LANE_ROW..GameConfig.LAST_LANE_ROW) {
            val index = row - GameConfig.FIRST_LANE_ROW
            val dir = if (random.nextBoolean()) 1 else -1
            val speed = plan.speeds[index]
            val wanted = plan.tractors[index]
            val starts = ArrayList<Int>(wanted)
            var guard = 0
            while (starts.size < wanted && guard < 48) {
                val candidate = random.nextInt(GameConfig.COLS)
                if (starts.none { abs(it - candidate) < 2 }) starts.add(candidate)
                guard++
            }
            if (starts.isEmpty()) starts.add(random.nextInt(GameConfig.COLS))
            lanes.add(Lane(row, dir, speed, starts))
        }

        val taken = HashSet<Int>()
        taken.add(GameConfig.BARN_ROW * GameConfig.COLS + barnCol)
        val crops = ArrayList<Crop>(plan.crops)
        var id = 0

        var golden = 0
        var guardGold = 0
        while (golden < plan.golden && guardGold < 40) {
            val col = random.nextInt(GameConfig.COLS)
            val key = GameConfig.HEADLAND_ROW * GameConfig.COLS + col
            if (taken.add(key)) {
                crops.add(makeCrop(id++, GameConfig.HEADLAND_ROW, col, true, random))
                golden++
            }
            guardGold++
        }

        val wantedPlain = plan.crops - plan.golden
        var plain = 0
        var guardPlain = 0
        while (plain < wantedPlain && guardPlain < 160) {
            val row = random.nextInt(GameConfig.FIRST_LANE_ROW, GameConfig.ROWS)
            val col = random.nextInt(GameConfig.COLS)
            val key = row * GameConfig.COLS + col
            if (taken.add(key)) {
                crops.add(makeCrop(id++, row, col, false, random))
                plain++
            }
            guardPlain++
        }

        return FieldLayout(
            day = day,
            seed = seed,
            quota = plan.quota,
            barnCol = barnCol,
            lanes = lanes,
            crops = crops
        )
    }

    private fun makeCrop(id: Int, row: Int, col: Int, golden: Boolean, random: Random): Crop {
        val from = random.nextInt(0, 7)
        val window = random.nextInt(24, 35)
        return Crop(id, row, col, golden, from, from + window)
    }
}
