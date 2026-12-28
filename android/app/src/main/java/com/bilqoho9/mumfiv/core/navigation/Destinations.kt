package com.bilqoho9.mumfiv.core.navigation

import com.bilqoho9.mumfiv.domain.model.DayResult

sealed interface Screen {
    data object Splash : Screen
    data object Menu : Screen
    data object Game : Screen
    data object Rules : Screen
    data object Settings : Screen
    data class GameOver(val result: DayResult) : Screen
}
