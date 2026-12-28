package com.bilqoho9.mumfiv.presentation.gameover

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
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
import com.bilqoho9.mumfiv.core.di.ServiceLocator
import com.bilqoho9.mumfiv.core.theme.Burlap
import com.bilqoho9.mumfiv.core.theme.Hemp
import com.bilqoho9.mumfiv.core.theme.Linen
import com.bilqoho9.mumfiv.core.theme.Sage
import com.bilqoho9.mumfiv.core.theme.Soil
import com.bilqoho9.mumfiv.core.theme.StormSlate
import com.bilqoho9.mumfiv.core.theme.Terracotta
import com.bilqoho9.mumfiv.core.theme.TextSecondary
import com.bilqoho9.mumfiv.core.theme.WheatGold
import com.bilqoho9.mumfiv.core.ui.PlankCard
import com.bilqoho9.mumfiv.core.ui.PrimaryButton
import com.bilqoho9.mumfiv.core.ui.ScreenBackground
import com.bilqoho9.mumfiv.core.ui.SecondaryButton
import com.bilqoho9.mumfiv.core.ui.StatCard
import com.bilqoho9.mumfiv.core.ui.formatHarvest
import com.bilqoho9.mumfiv.domain.model.DayResult
import com.bilqoho9.mumfiv.domain.model.RunOutcome
import kotlin.math.roundToInt

@Composable
fun GameOverScreen(
    result: DayResult,
    onPlayAgain: () -> Unit,
    onMenu: () -> Unit
) {
    val viewModel: GameOverViewModel = viewModel(factory = ServiceLocator.factory)
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(result) {
        viewModel.refresh()
    }
    GameOverContent(
        result = result,
        state = state,
        onPlayAgain = onPlayAgain,
        onMenu = onMenu
    )
}

@Composable
private fun GameOverContent(
    result: DayResult,
    state: GameOverUiState,
    onPlayAgain: () -> Unit,
    onMenu: () -> Unit
) {
    var appeared by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        appeared = true
    }
    val plank by animateFloatAsState(
        targetValue = if (appeared) 1f else 0.88f,
        animationSpec = spring(dampingRatio = 0.6f, stiffness = 420f),
        label = "overPlank"
    )
    val counted by animateFloatAsState(
        targetValue = if (appeared) result.harvest.toFloat() else 0f,
        animationSpec = tween(620, easing = FastOutSlowInEasing),
        label = "overScore"
    )
    val headline = when (result.outcome) {
        RunOutcome.CAUGHT -> stringResource(R.string.over_caught)
        RunOutcome.STORM -> stringResource(R.string.over_storm)
        RunOutcome.SEASON -> stringResource(R.string.over_season)
    }
    val note = when (result.outcome) {
        RunOutcome.CAUGHT -> stringResource(R.string.over_caught_note)
        RunOutcome.STORM -> stringResource(R.string.over_storm_note)
        RunOutcome.SEASON -> stringResource(R.string.over_season_note)
    }
    val tone = when (result.outcome) {
        RunOutcome.CAUGHT -> Terracotta
        RunOutcome.STORM -> StormSlate
        RunOutcome.SEASON -> Sage
    }
    val visibleCards = listOf(result.banked, result.spilled, result.daysCleared).count { it > 0 }

    ScreenBackground(
        overlay = listOf(
            Linen.copy(alpha = 0.92f),
            Hemp.copy(alpha = 0.90f),
            Soil.copy(alpha = 0.95f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (result.record) {
                Box(
                    modifier = Modifier
                        .background(WheatGold, RoundedCornerShape(10.dp))
                        .padding(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = stringResource(R.string.over_record),
                        style = MaterialTheme.typography.labelSmall,
                        color = Burlap
                    )
                }
                Spacer(modifier = Modifier.height(14.dp))
            }
            Text(
                text = headline,
                style = MaterialTheme.typography.displaySmall,
                color = tone,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = note,
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(22.dp))
            PlankCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .scale(plank),
                radius = 22.dp,
                contentPadding = 16.dp
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.sprite_5),
                        contentDescription = stringResource(R.string.cd_barn),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(76.dp)
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.stat_harvest),
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                        Text(
                            text = formatHarvest(counted.roundToInt()),
                            style = MaterialTheme.typography.displayMedium,
                            color = Terracotta,
                            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
                        )
                    }
                }
            }
            if (visibleCards >= 2) {
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(62.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (result.banked > 0) {
                        StatCard(
                            label = stringResource(R.string.stat_banked),
                            value = result.banked.toString(),
                            accent = Sage,
                            iconRes = R.drawable.ic_basket,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        )
                    }
                    if (result.spilled > 0) {
                        StatCard(
                            label = stringResource(R.string.stat_spilled),
                            value = result.spilled.toString(),
                            accent = Terracotta,
                            iconRes = R.drawable.ic_storm,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        )
                    }
                    if (result.daysCleared > 0) {
                        StatCard(
                            label = stringResource(R.string.stat_days),
                            value = result.daysCleared.toString(),
                            accent = WheatGold,
                            iconRes = R.drawable.ic_trophy,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        )
                    }
                }
            }
            if (state.bestHarvest > 0) {
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = stringResource(R.string.stat_best_harvest),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = formatHarvest(state.bestHarvest),
                    style = MaterialTheme.typography.titleMedium,
                    color = WheatGold
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            PrimaryButton(
                text = stringResource(R.string.play_again),
                onClick = onPlayAgain,
                iconRes = R.drawable.ic_sprout,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))
            SecondaryButton(
                text = stringResource(R.string.menu),
                onClick = onMenu,
                iconRes = R.drawable.icon_home,
                accent = TextSecondary,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
