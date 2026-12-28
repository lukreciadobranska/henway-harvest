package com.bilqoho9.mumfiv.presentation.game

import com.bilqoho9.mumfiv.core.config.GameConfig
import com.bilqoho9.mumfiv.domain.model.DayResult
import com.bilqoho9.mumfiv.domain.model.Ripeness

data class PiecePosition(
    val row: Int,
    val col: Int,
    val facingRight: Boolean = true
)

data class CropPiece(
    val id: Int,
    val row: Int,
    val col: Int,
    val golden: Boolean,
    val ripeness: Ripeness
)

enum class GameBanner { NONE, BARN, BASKET_FULL, NOT_RIPE }

data class GameUiState(
    val beat: Int = 0,
    val day: Int = 1,
    val totalDays: Int = GameConfig.TOTAL_DAYS,
    val quota: Int = 4,
    val quotaDone: Int = 0,
    val charges: Int = GameConfig.START_CHARGES,
    val maxCharges: Int = GameConfig.MAX_CHARGES,
    val basket: Int = 0,
    val basketCapacity: Int = GameConfig.BASKET_CAPACITY,
    val nerve: Int = 0,
    val harvest: Int = 0,
    val barnCol: Int = 0,
    val hand: PiecePosition = PiecePosition(GameConfig.BARN_ROW, 0),
    val tractors: List<PiecePosition> = emptyList(),
    val crops: List<CropPiece> = emptyList(),
    val trail: Set<Int> = emptySet(),
    val banner: GameBanner = GameBanner.NONE,
    val paused: Boolean = false,
    val guideTrail: Boolean = true,
    val boldSheaves: Boolean = false
) {
    val whistleReady: Boolean
        get() = nerve >= GameConfig.WHISTLE_COST
}

sealed interface GameEvent {
    data class Finished(val result: DayResult) : GameEvent
}
