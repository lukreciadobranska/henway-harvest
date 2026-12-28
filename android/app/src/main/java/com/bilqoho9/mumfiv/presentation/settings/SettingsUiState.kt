package com.bilqoho9.mumfiv.presentation.settings

import com.bilqoho9.mumfiv.domain.model.StormPace

data class SettingsUiState(
    val pace: StormPace = StormPace.STEADY,
    val guideTrail: Boolean = true,
    val boldSheaves: Boolean = false,
    val confirmReset: Boolean = false
)
