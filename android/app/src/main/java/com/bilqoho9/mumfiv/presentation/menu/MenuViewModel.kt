package com.bilqoho9.mumfiv.presentation.menu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bilqoho9.mumfiv.domain.repository.HarvestRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MenuViewModel(private val repository: HarvestRepository) : ViewModel() {

    private val _state = MutableStateFlow(MenuUiState())
    val state: StateFlow<MenuUiState> = _state.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            val records = repository.records()
            _state.update {
                it.copy(
                    bestHarvest = records.bestHarvest,
                    bestDay = records.bestDay,
                    daysCleared = records.daysCleared
                )
            }
        }
    }
}
