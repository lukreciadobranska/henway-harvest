package com.bilqoho9.mumfiv.data.repository

import com.bilqoho9.mumfiv.data.local.HarvestPreferences
import com.bilqoho9.mumfiv.domain.model.HarvestRecords
import com.bilqoho9.mumfiv.domain.model.HarvestSettings
import com.bilqoho9.mumfiv.domain.model.StormPace
import com.bilqoho9.mumfiv.domain.repository.HarvestRepository

class HarvestRepositoryImpl(private val preferences: HarvestPreferences) : HarvestRepository {

    override fun records(): HarvestRecords = HarvestRecords(
        bestHarvest = preferences.bestHarvest,
        bestDay = preferences.bestDay,
        daysCleared = preferences.daysCleared
    )

    override fun settings(): HarvestSettings = HarvestSettings(
        pace = if (preferences.pace == StormPace.GENTLE.name) StormPace.GENTLE else StormPace.STEADY,
        guideTrail = preferences.guideTrail,
        boldSheaves = preferences.boldSheaves
    )

    override fun saveRun(harvest: Int, day: Int, daysCleared: Int): Boolean {
        val record = harvest > preferences.bestHarvest
        if (record) preferences.bestHarvest = harvest
        if (day > preferences.bestDay) preferences.bestDay = day
        if (daysCleared > preferences.daysCleared) preferences.daysCleared = daysCleared
        return record
    }

    override fun clearRecords() = preferences.clearRecords()

    override fun setPace(pace: StormPace) {
        preferences.pace = pace.name
    }

    override fun setGuideTrail(enabled: Boolean) {
        preferences.guideTrail = enabled
    }

    override fun setBoldSheaves(enabled: Boolean) {
        preferences.boldSheaves = enabled
    }
}
