package com.bilqoho9.mumfiv.presentation.app

import androidx.lifecycle.ViewModel
import com.bilqoho9.mumfiv.core.navigation.Screen
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AppViewModel : ViewModel() {

    private val _current = MutableStateFlow<Screen>(Screen.Splash)
    val current: StateFlow<Screen> = _current.asStateFlow()

    private val backStack = ArrayDeque<Screen>()

    fun navigate(screen: Screen) {
        val now = _current.value
        if (now !is Screen.Splash) backStack.addLast(now)
        _current.value = screen
    }

    fun swap(screen: Screen) {
        _current.value = screen
    }

    fun reset(screen: Screen) {
        backStack.clear()
        _current.value = screen
    }

    fun back(): Boolean {
        if (backStack.isEmpty()) return false
        _current.value = backStack.removeLast()
        return true
    }
}
