package com.bilqoho9.mumfiv.data.local

import android.content.Context
import android.content.SharedPreferences

class HarvestPreferences(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(STORE, Context.MODE_PRIVATE)

    var bestHarvest: Int
        get() = prefs.getInt(KEY_BEST_HARVEST, 0)
        set(value) = prefs.edit().putInt(KEY_BEST_HARVEST, value).apply()

    var bestDay: Int
        get() = prefs.getInt(KEY_BEST_DAY, 0)
        set(value) = prefs.edit().putInt(KEY_BEST_DAY, value).apply()

    var daysCleared: Int
        get() = prefs.getInt(KEY_DAYS_CLEARED, 0)
        set(value) = prefs.edit().putInt(KEY_DAYS_CLEARED, value).apply()

    var pace: String
        get() = prefs.getString(KEY_PACE, DEFAULT_PACE) ?: DEFAULT_PACE
        set(value) = prefs.edit().putString(KEY_PACE, value).apply()

    var guideTrail: Boolean
        get() = prefs.getBoolean(KEY_GUIDE_TRAIL, true)
        set(value) = prefs.edit().putBoolean(KEY_GUIDE_TRAIL, value).apply()

    var boldSheaves: Boolean
        get() = prefs.getBoolean(KEY_BOLD_SHEAVES, false)
        set(value) = prefs.edit().putBoolean(KEY_BOLD_SHEAVES, value).apply()

    fun clearRecords() {
        prefs.edit()
            .putInt(KEY_BEST_HARVEST, 0)
            .putInt(KEY_BEST_DAY, 0)
            .putInt(KEY_DAYS_CLEARED, 0)
            .apply()
    }

    private companion object {
        const val STORE = "henway_harvest_store"
        const val KEY_BEST_HARVEST = "best_harvest"
        const val KEY_BEST_DAY = "best_day"
        const val KEY_DAYS_CLEARED = "days_cleared"
        const val KEY_PACE = "storm_pace"
        const val KEY_GUIDE_TRAIL = "guide_trail"
        const val KEY_BOLD_SHEAVES = "bold_sheaves"
        const val DEFAULT_PACE = "STEADY"
    }
}
