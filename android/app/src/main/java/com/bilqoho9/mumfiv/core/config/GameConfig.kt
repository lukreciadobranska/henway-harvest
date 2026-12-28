package com.bilqoho9.mumfiv.core.config

object GameConfig {
    const val LOADER_DURATION_MS = 8000L

    const val COLS = 6
    const val ROWS = 6
    const val HEADLAND_ROW = 0
    const val FIRST_LANE_ROW = 1
    const val LAST_LANE_ROW = 4
    const val BARN_ROW = 5

    const val START_CHARGES = 26
    const val MAX_CHARGES = 34
    const val RIPE_CHARGE = 2
    const val GOLD_CHARGE = 3
    const val BANK_CHARGE = 4

    const val BASKET_CAPACITY = 4
    const val MAX_NERVE = 3
    const val WHISTLE_COST = 3

    const val TOTAL_DAYS = 8
    const val MAX_LAYOUT_ATTEMPTS = 20
    const val MAX_PLAN_BEATS = 48

    const val DRIFT_STEADY_MS = 2500L
    const val DRIFT_GENTLE_MS = 3200L
    const val BEAT_LOCK_MS = 220L
    const val BANNER_MS = 900L

    const val RIPE_POINTS = 10
    const val GOLD_POINTS = 25
    const val BANK_POINTS = 5
    const val DAY_POINTS = 50
}
