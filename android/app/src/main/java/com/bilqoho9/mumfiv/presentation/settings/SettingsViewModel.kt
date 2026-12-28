package com.bilqoho9.mumfiv.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bilqoho9.mumfiv.domain.model.StormPace
import com.bilqoho9.mumfiv.domain.repository.HarvestRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SettingsViewModel(private val repository: HarvestRepository) : ViewModel() {

    private val _state = MutableStateFlow(SettingsUiState())
    val state: StateFlow<SettingsUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val options = repository.settings()
            _state.update {
                it.copy(
                    pace = options.pace,
                    guideTrail = options.guideTrail,
                    boldSheaves = options.boldSheaves
                )
            }
        }
    }

    fun choosePace(pace: StormPace) {
        viewModelScope.launch {
            repository.setPace(pace)
            _state.update { it.copy(pace = pace) }
        }
    }

    fun toggleGuideTrail(enabled: Boolean) {
        viewModelScope.launch {
            repository.setGuideTrail(enabled)
            _state.update { it.copy(guideTrail = enabled) }
        }
    }

    fun toggleBoldSheaves(enabled: Boolean) {
        viewModelScope.launch {
            repository.setBoldSheaves(enabled)
            _state.update { it.copy(boldSheaves = enabled) }
        }
    }

    fun askReset() {
        _state.update { it.copy(confirmReset = true) }
    }

    fun dismissReset() {
        _state.update { it.copy(confirmReset = false) }
    }

    fun confirmReset() {
        viewModelScope.launch {
            repository.clearRecords()
            _state.update { it.copy(confirmReset = false) }
        }
    }
}
