package com.bilqoho9.mumfiv.presentation.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bilqoho9.mumfiv.core.config.GameConfig
import com.bilqoho9.mumfiv.domain.model.BeatEvent
import com.bilqoho9.mumfiv.domain.model.DayResult
import com.bilqoho9.mumfiv.domain.model.FieldRules
import com.bilqoho9.mumfiv.domain.model.HarvestSettings
import com.bilqoho9.mumfiv.domain.model.Move
import com.bilqoho9.mumfiv.domain.model.RunOutcome
import com.bilqoho9.mumfiv.domain.model.RunState
import com.bilqoho9.mumfiv.domain.model.StormPace
import com.bilqoho9.mumfiv.domain.repository.HarvestRepository
import com.bilqoho9.mumfiv.domain.usecase.GenerateFieldUseCase
import com.bilqoho9.mumfiv.domain.usecase.ResolveBeatUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GameViewModel(
    private val repository: HarvestRepository,
    private val generateField: GenerateFieldUseCase,
    private val resolveBeat: ResolveBeatUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(GameUiState())
    val state: StateFlow<GameUiState> = _state.asStateFlow()

    private val _events = Channel<GameEvent>(Channel.BUFFERED)
    val events: Flow<GameEvent> = _events.receiveAsFlow()

    private var run: RunState? = null
    private var options = HarvestSettings(StormPace.STEADY, guideTrail = true, boldSheaves = false)
    private var driftJob: Job? = null
    private var bannerJob: Job? = null
    private var salt = 0
    private var over = true

    fun enterField() {
        if (run == null || over) {
            freshRun()
        } else if (!_state.value.paused) {
            armDrift()
        }
    }

    fun leaveField() {
        driftJob?.cancel()
        bannerJob?.cancel()
    }

    fun onMove(move: Move) {
        if (over || _state.value.paused) return
        applyBeat(move)
    }

    fun pause() {
        if (over) return
        driftJob?.cancel()
        _state.update { it.copy(paused = true) }
    }

    fun resume() {
        if (over) return
        _state.update { it.copy(paused = false) }
        armDrift()
    }

    override fun onCleared() {
        super.onCleared()
        driftJob?.cancel()
        bannerJob?.cancel()
    }

    private fun freshRun() {
        over = false
        salt += 1
        options = repository.settings()
        val layout = generateField(1, salt)
        run = RunState(
            layout = layout,
            beat = 0,
            laneBeats = List(layout.lanes.size) { 0 },
            row = GameConfig.BARN_ROW,
            col = layout.barnCol,
            charges = GameConfig.START_CHARGES,
            basket = 0,
            nerve = 0,
            harvest = 0,
            banked = 0,
            quotaDone = 0,
            daysCleared = 0,
            lifted = emptySet()
        )
        publish(GameBanner.NONE)
        armDrift()
    }

    private fun applyBeat(move: Move) {
        val current = run ?: return
        val result = resolveBeat(current, move)
        if (result.event == BeatEvent.REFUSED) {
            armDrift()
            return
        }
        run = result.state
        when (result.event) {
            BeatEvent.CAUGHT -> finish(RunOutcome.CAUGHT, result.state.basket)
            BeatEvent.STORM -> finish(RunOutcome.STORM, 0)
            BeatEvent.SEASON -> finish(RunOutcome.SEASON, 0)
            BeatEvent.DAY_CLEARED -> openNextDay(result.state)
            BeatEvent.BASKET_FULL -> showBanner(GameBanner.BASKET_FULL)
            BeatEvent.NOT_RIPE -> showBanner(GameBanner.NOT_RIPE)
            else -> {
                publish(GameBanner.NONE)
                armDrift()
            }
        }
    }

    private fun openNextDay(finishedDay: RunState) {
        val nextDay = finishedDay.layout.day + 1
        salt += 1
        val layout = generateField(nextDay, salt)
        run = finishedDay.copy(
            layout = layout,
            beat = 0,
            laneBeats = List(layout.lanes.size) { 0 },
            row = GameConfig.BARN_ROW,
            col = layout.barnCol,
            charges = GameConfig.START_CHARGES,
            basket = 0,
            nerve = 0,
            quotaDone = 0,
            lifted = emptySet()
        )
        showBanner(GameBanner.BARN)
    }

    private fun showBanner(banner: GameBanner) {
        publish(banner)
        bannerJob?.cancel()
        bannerJob = viewModelScope.launch {
            delay(GameConfig.BANNER_MS)
            publish(GameBanner.NONE)
        }
        armDrift()
    }

    private fun finish(outcome: RunOutcome, spilled: Int) {
        over = true
        driftJob?.cancel()
        bannerJob?.cancel()
        val current = run ?: return
        publish(GameBanner.NONE)
        val record = repository.saveRun(
            harvest = current.harvest,
            day = current.layout.day,
            daysCleared = current.daysCleared
        )
        _events.trySend(
            GameEvent.Finished(
                DayResult(
                    outcome = outcome,
                    harvest = current.harvest,
                    banked = current.banked,
                    spilled = spilled,
                    daysCleared = current.daysCleared,
                    day = current.layout.day,
                    record = record
                )
            )
        )
    }

    private fun armDrift() {
        driftJob?.cancel()
        if (over) return
        val interval = if (options.pace == StormPace.GENTLE) {
            GameConfig.DRIFT_GENTLE_MS
        } else {
            GameConfig.DRIFT_STEADY_MS
        }
        driftJob = viewModelScope.launch {
            delay(interval)
            applyBeat(Move.HOLD)
        }
    }

    private fun publish(banner: GameBanner) {
        val current = run ?: return
        val layout = current.layout
        val tractors = FieldRules.occupiedCells(layout, current.laneBeats).map { piece ->
            PiecePosition(piece.first, piece.second, piece.third > 0)
        }
        val crops = layout.crops
            .filter { !current.lifted.contains(it.id) }
            .map { crop ->
                CropPiece(
                    id = crop.id,
                    row = crop.row,
                    col = crop.col,
                    golden = crop.golden,
                    ripeness = FieldRules.ripeness(crop, current.beat)
                )
            }
        val trail = if (options.guideTrail) {
            FieldRules.nextSweepCells(layout, current.laneBeats)
        } else {
            emptySet()
        }
        _state.update {
            it.copy(
                beat = current.beat,
                day = layout.day,
                quota = layout.quota,
                quotaDone = current.quotaDone,
                charges = current.charges.coerceAtLeast(0),
                basket = current.basket,
                nerve = current.nerve,
                harvest = current.harvest,
                barnCol = layout.barnCol,
                hand = PiecePosition(current.row, current.col),
                tractors = tractors,
                crops = crops,
                trail = trail,
                banner = banner,
                paused = it.paused && !over,
                guideTrail = options.guideTrail,
                boldSheaves = options.boldSheaves
            )
        }
    }
}
