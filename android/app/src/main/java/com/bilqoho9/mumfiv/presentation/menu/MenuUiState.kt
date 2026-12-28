package com.bilqoho9.mumfiv.presentation.menu

data class MenuUiState(
    val bestHarvest: Int = 0,
    val bestDay: Int = 0,
    val daysCleared: Int = 0
) {
    val hasRecords: Boolean
        get() = bestHarvest > 0 && bestDay > 0
}
