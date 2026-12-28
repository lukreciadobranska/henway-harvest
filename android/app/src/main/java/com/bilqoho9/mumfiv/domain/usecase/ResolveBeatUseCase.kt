package com.bilqoho9.mumfiv.domain.usecase

import com.bilqoho9.mumfiv.core.config.GameConfig
import com.bilqoho9.mumfiv.domain.model.BeatEvent
import com.bilqoho9.mumfiv.domain.model.BeatResult
import com.bilqoho9.mumfiv.domain.model.FieldRules
import com.bilqoho9.mumfiv.domain.model.Move
import com.bilqoho9.mumfiv.domain.model.Ripeness
import com.bilqoho9.mumfiv.domain.model.RunState
import kotlin.math.min

class ResolveBeatUseCase {

    operator fun invoke(state: RunState, move: Move): BeatResult {
        val layout = state.layout
        if (move == Move.WHISTLE && state.nerve < GameConfig.WHISTLE_COST) {
            return BeatResult(state, BeatEvent.REFUSED, 0)
        }
        val step = FieldRules.target(state.row, state.col, move)
        val targetRow = step.first
        val targetCol = step.second
        if (!FieldRules.inBounds(targetRow, targetCol)) {
            return BeatResult(state, BeatEvent.REFUSED, 0)
        }

        val stalled = if (move == Move.WHISTLE) FieldRules.stalledFor(layout, state.row) else emptySet()
        val caught = FieldRules.caughtAt(layout, targetRow, targetCol, state.laneBeats, stalled)
        val advanced = state.laneBeats.mapIndexed { index, beat ->
            if (stalled.contains(index)) beat else beat + 1
        }
        val beat = state.beat + 1
        var charges = state.charges - 1

        if (caught) {
            val fallen = state.copy(
                beat = beat,
                laneBeats = advanced,
                row = targetRow,
                col = targetCol,
                charges = charges.coerceAtLeast(0),
                nerve = if (move == Move.WHISTLE) 0 else state.nerve
            )
            return BeatResult(fallen, BeatEvent.CAUGHT, 0)
        }

        var basket = state.basket
        var harvest = state.harvest
        var banked = state.banked
        var quotaDone = state.quotaDone
        var lifted = state.lifted
        var nerve = if (move == Move.WHISTLE) 0 else state.nerve
        var gained = 0
        var event = BeatEvent.STEP

        val crop = layout.crops.firstOrNull {
            it.row == targetRow && it.col == targetCol && !lifted.contains(it.id)
        }
        if (crop != null) {
            when (FieldRules.ripeness(crop, beat)) {
                Ripeness.RIPE -> {
                    if (basket >= GameConfig.BASKET_CAPACITY) {
                        event = BeatEvent.BASKET_FULL
                    } else {
                        lifted = lifted + crop.id
                        basket += 1
                        val refill = if (crop.golden) GameConfig.GOLD_CHARGE else GameConfig.RIPE_CHARGE
                        charges = min(charges + refill, GameConfig.MAX_CHARGES)
                        gained = (if (crop.golden) GameConfig.GOLD_POINTS else GameConfig.RIPE_POINTS) * layout.day
                        harvest += gained
                        event = BeatEvent.PICKED
                    }
                }
                Ripeness.GREEN -> event = BeatEvent.NOT_RIPE
                Ripeness.OVERRIPE -> lifted = lifted + crop.id
            }
        }

        if (targetRow == GameConfig.BARN_ROW && targetCol == layout.barnCol && basket > 0) {
            val bonus = GameConfig.BANK_POINTS * basket
            harvest += bonus
            gained = bonus
            quotaDone += basket
            banked += basket
            basket = 0
            charges = min(charges + GameConfig.BANK_CHARGE, GameConfig.MAX_CHARGES)
            event = BeatEvent.BANKED
        }

        if (FieldRules.nearTractor(layout, targetRow, targetCol, advanced)) {
            nerve = min(nerve + 1, GameConfig.MAX_NERVE)
        }

        val next = state.copy(
            beat = beat,
            laneBeats = advanced,
            row = targetRow,
            col = targetCol,
            charges = charges,
            basket = basket,
            nerve = nerve,
            harvest = harvest,
            banked = banked,
            quotaDone = quotaDone,
            lifted = lifted
        )

        if (event == BeatEvent.BANKED && quotaDone >= layout.quota) {
            val cleared = next.copy(
                harvest = next.harvest + GameConfig.DAY_POINTS * layout.day,
                daysCleared = state.daysCleared + 1
            )
            val finished = layout.day >= GameConfig.TOTAL_DAYS
            return BeatResult(
                cleared,
                if (finished) BeatEvent.SEASON else BeatEvent.DAY_CLEARED,
                gained + GameConfig.DAY_POINTS * layout.day
            )
        }
        if (charges <= 0) {
            return BeatResult(next, BeatEvent.STORM, gained)
        }
        return BeatResult(next, event, gained)
    }
}
