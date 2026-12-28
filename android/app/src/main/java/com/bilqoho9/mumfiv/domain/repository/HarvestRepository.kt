package com.bilqoho9.mumfiv.domain.repository

import com.bilqoho9.mumfiv.domain.model.HarvestRecords
import com.bilqoho9.mumfiv.domain.model.HarvestSettings
import com.bilqoho9.mumfiv.domain.model.StormPace

interface HarvestRepository {
    fun records(): HarvestRecords
    fun settings(): HarvestSettings
    fun saveRun(harvest: Int, day: Int, daysCleared: Int): Boolean
    fun clearRecords()
    fun setPace(pace: StormPace)
    fun setGuideTrail(enabled: Boolean)
    fun setBoldSheaves(enabled: Boolean)
}
