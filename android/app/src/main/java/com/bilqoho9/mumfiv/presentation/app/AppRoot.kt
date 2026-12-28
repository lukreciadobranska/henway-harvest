package com.bilqoho9.mumfiv.presentation.app

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bilqoho9.mumfiv.core.di.ServiceLocator
import com.bilqoho9.mumfiv.core.navigation.Screen
import com.bilqoho9.mumfiv.presentation.game.GameScreen
import com.bilqoho9.mumfiv.presentation.gameover.GameOverScreen
import com.bilqoho9.mumfiv.presentation.menu.MenuScreen
import com.bilqoho9.mumfiv.presentation.rules.RulesPanel
import com.bilqoho9.mumfiv.presentation.settings.SettingsPanel
import com.bilqoho9.mumfiv.presentation.splash.SplashScreen

@Composable
fun AppRoot() {
    val appViewModel: AppViewModel = viewModel(factory = ServiceLocator.factory)
    val screen by appViewModel.current.collectAsStateWithLifecycle()
    val context = LocalContext.current

    BackHandler(enabled = true) {
        if (!appViewModel.back()) {
            context.hostActivity()?.finish()
        }
    }

    AnimatedContent(
        targetState = screen,
        modifier = Modifier.fillMaxSize(),
        transitionSpec = {
            fadeIn(tween(420)) + slideInVertically(tween(420)) { it / 12 } togetherWith
                fadeOut(tween(420))
        },
        label = "appRoot"
    ) { target ->
        when (target) {
            is Screen.Splash -> SplashScreen(
                onFinished = { appViewModel.reset(Screen.Menu) }
            )
            is Screen.Menu -> MenuScreen(
                onPlay = { appViewModel.navigate(Screen.Game) },
                onRules = { appViewModel.navigate(Screen.Rules) },
                onSettings = { appViewModel.navigate(Screen.Settings) }
            )
            is Screen.Game -> GameScreen(
                onGameOver = { result -> appViewModel.swap(Screen.GameOver(result)) },
                onMenu = { appViewModel.reset(Screen.Menu) }
            )
            is Screen.GameOver -> GameOverScreen(
                result = target.result,
                onPlayAgain = { appViewModel.swap(Screen.Game) },
                onMenu = { appViewModel.reset(Screen.Menu) }
            )
            is Screen.Rules -> RulesPanel(
                onMenu = { appViewModel.reset(Screen.Menu) }
            )
            is Screen.Settings -> SettingsPanel(
                onMenu = { appViewModel.reset(Screen.Menu) }
            )
        }
    }
}

private fun Context.hostActivity(): Activity? {
    var cursor: Context = this
    while (cursor is ContextWrapper) {
        if (cursor is Activity) return cursor
        cursor = cursor.baseContext
    }
    return null
}
