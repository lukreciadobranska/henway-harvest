package com.bilqoho9.mumfiv.presentation.gameover

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bilqoho9.mumfiv.domain.repository.HarvestRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class GameOverUiState(
    val bestHarvest: Int = 0,
    val bestDay: Int = 0
)

class GameOverViewModel(private val repository: HarvestRepository) : ViewModel() {

    private val _state = MutableStateFlow(GameOverUiState())
    val state: StateFlow<GameOverUiState> = _state.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            val records = repository.records()
            _state.update { it.copy(bestHarvest = records.bestHarvest, bestDay = records.bestDay) }
        }
    }
}
