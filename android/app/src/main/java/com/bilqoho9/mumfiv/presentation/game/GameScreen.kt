package com.bilqoho9.mumfiv.presentation.game

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bilqoho9.mumfiv.R
import com.bilqoho9.mumfiv.core.config.GameConfig
import com.bilqoho9.mumfiv.core.di.ServiceLocator
import com.bilqoho9.mumfiv.core.theme.Burlap
import com.bilqoho9.mumfiv.core.theme.Cream
import com.bilqoho9.mumfiv.core.theme.Hemp
import com.bilqoho9.mumfiv.core.theme.HempDeep
import com.bilqoho9.mumfiv.core.theme.Linen
import com.bilqoho9.mumfiv.core.theme.Sage
import com.bilqoho9.mumfiv.core.theme.SageInk
import com.bilqoho9.mumfiv.core.theme.Terracotta
import com.bilqoho9.mumfiv.core.theme.TextPrimary
import com.bilqoho9.mumfiv.core.theme.TextSecondary
import com.bilqoho9.mumfiv.core.theme.WheatGold
import com.bilqoho9.mumfiv.core.ui.ScreenBackground
import com.bilqoho9.mumfiv.core.ui.StatCard
import com.bilqoho9.mumfiv.core.ui.WeatherMeter
import com.bilqoho9.mumfiv.core.ui.formatHarvest
import com.bilqoho9.mumfiv.domain.model.DayResult
import com.bilqoho9.mumfiv.domain.model.Move
import com.bilqoho9.mumfiv.presentation.dialog.PauseDialog
import com.bilqoho9.mumfiv.presentation.game.components.ControlPad
import com.bilqoho9.mumfiv.presentation.game.components.FieldBoard
import kotlin.math.floor

@Composable
fun GameScreen(
    onGameOver: (DayResult) -> Unit,
    onMenu: () -> Unit
) {
    val viewModel: GameViewModel = viewModel(factory = ServiceLocator.factory)
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        viewModel.enterField()
        viewModel.events.collect { event ->
            when (event) {
                is GameEvent.Finished -> onGameOver(event.result)
            }
        }
    }
    DisposableEffect(Unit) {
        onDispose { viewModel.leaveField() }
    }
    GameContent(
        state = state,
        onMove = viewModel::onMove,
        onPause = viewModel::pause,
        onResume = viewModel::resume,
        onMenu = onMenu
    )
}

@Composable
private fun GameContent(
    state: GameUiState,
    onMove: (Move) -> Unit,
    onPause: () -> Unit,
    onResume: () -> Unit,
    onMenu: () -> Unit
) {
    ScreenBackground(
        overlay = listOf(
            Cream.copy(alpha = 0.90f),
            Burlap.copy(alpha = 0.86f),
            Linen.copy(alpha = 0.92f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
        ) {
            GameHeader(state = state, onPause = onPause)
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                val widthLimit = if (maxWidth < 380.dp) maxWidth else 380.dp
                val byWidth = (widthLimit.value - 16f) / GameConfig.COLS
                val byHeight = (maxHeight.value - 16f) / GameConfig.ROWS
                val cell = floor(minOf(byWidth, byHeight)).dp
                FieldBoard(state = state, cell = cell)
            }
            StatStrip(state = state)
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.game_hint),
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            ControlPad(
                nerve = state.nerve,
                whistleReady = state.whistleReady,
                enabled = !state.paused,
                onMove = onMove
            )
        }
        AnimatedVisibility(
            visible = state.banner != GameBanner.NONE,
            enter = fadeIn() + scaleIn(initialScale = 0.9f),
            exit = fadeOut(),
            modifier = Modifier
                .align(Alignment.Center)
                .padding(horizontal = 24.dp)
        ) {
            BannerRibbon(banner = state.banner)
        }
        if (state.paused) {
            PauseDialog(onResume = onResume, onMenu = onMenu)
        }
    }
}

@Composable
private fun GameHeader(state: GameUiState, onPause: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .background(Hemp.copy(alpha = 0.92f))
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onPause, modifier = Modifier.size(48.dp)) {
            Image(
                painter = painterResource(R.drawable.icon_pause),
                contentDescription = stringResource(R.string.cd_pause),
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(28.dp)
            )
        }
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(R.string.game_day_format, state.day),
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary
            )
            Text(
                text = stringResource(R.string.game_days_format, state.totalDays),
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
        }
        Box(
            modifier = Modifier
                .height(36.dp)
                .background(Sage.copy(alpha = 0.20f), RoundedCornerShape(18.dp))
                .border(1.dp, Sage, RoundedCornerShape(18.dp))
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(R.string.game_quota_format, state.quotaDone, state.quota),
                style = MaterialTheme.typography.labelLarge,
                color = SageInk
            )
        }
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.5.dp)
            .background(HempDeep)
    )
}

@Composable
private fun StatStrip(state: GameUiState) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(76.dp)
            .background(Linen.copy(alpha = 0.95f), RoundedCornerShape(14.dp))
            .border(1.dp, Hemp, RoundedCornerShape(14.dp))
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier
                .weight(1.2f)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.stat_weather),
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
            Spacer(modifier = Modifier.height(6.dp))
            WeatherMeter(charges = state.charges, max = state.maxCharges)
        }
        StatCard(
            label = stringResource(R.string.stat_basket),
            value = stringResource(
                R.string.game_basket_format,
                state.basket,
                state.basketCapacity
            ),
            accent = Terracotta,
            iconRes = R.drawable.ic_basket,
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        )
        StatCard(
            label = stringResource(R.string.stat_harvest),
            value = formatHarvest(state.harvest),
            accent = WheatGold,
            iconRes = R.drawable.ic_trophy,
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .semantics { liveRegion = LiveRegionMode.Polite }
        )
    }
}

@Composable
private fun BannerRibbon(banner: GameBanner) {
    val label = when (banner) {
        GameBanner.BARN -> stringResource(R.string.banner_barn)
        GameBanner.BASKET_FULL -> stringResource(R.string.banner_basket_full)
        else -> stringResource(R.string.banner_not_ready)
    }
    val tone = if (banner == GameBanner.BARN) Sage else Terracotta
    Box(
        modifier = Modifier
            .shadow(10.dp, RoundedCornerShape(14.dp))
            .clip(RoundedCornerShape(14.dp))
            .background(tone)
            .padding(horizontal = 22.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall,
            color = Cream,
            textAlign = TextAlign.Center
        )
    }
}
