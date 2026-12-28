package com.bilqoho9.mumfiv.core.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.bilqoho9.mumfiv.presentation.app.AppViewModel
import com.bilqoho9.mumfiv.presentation.game.GameViewModel
import com.bilqoho9.mumfiv.presentation.gameover.GameOverViewModel
import com.bilqoho9.mumfiv.presentation.menu.MenuViewModel
import com.bilqoho9.mumfiv.presentation.settings.SettingsViewModel
import com.bilqoho9.mumfiv.presentation.splash.SplashViewModel

class AppViewModelFactory : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = when {
        modelClass.isAssignableFrom(AppViewModel::class.java) -> AppViewModel() as T
        modelClass.isAssignableFrom(SplashViewModel::class.java) -> SplashViewModel() as T
        modelClass.isAssignableFrom(MenuViewModel::class.java) ->
            MenuViewModel(ServiceLocator.repository) as T
        modelClass.isAssignableFrom(GameViewModel::class.java) ->
            GameViewModel(
                ServiceLocator.repository,
                ServiceLocator.generateField,
                ServiceLocator.resolveBeat
            ) as T
        modelClass.isAssignableFrom(GameOverViewModel::class.java) ->
            GameOverViewModel(ServiceLocator.repository) as T
        modelClass.isAssignableFrom(SettingsViewModel::class.java) ->
            SettingsViewModel(ServiceLocator.repository) as T
        else -> throw IllegalArgumentException(modelClass.name)
    }
}
