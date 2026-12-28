package com.bilqoho9.mumfiv.presentation.menu

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bilqoho9.mumfiv.R
import com.bilqoho9.mumfiv.core.di.ServiceLocator
import com.bilqoho9.mumfiv.core.theme.Burlap
import com.bilqoho9.mumfiv.core.theme.Cream
import com.bilqoho9.mumfiv.core.theme.Hemp
import com.bilqoho9.mumfiv.core.theme.Sage
import com.bilqoho9.mumfiv.core.theme.TextPrimary
import com.bilqoho9.mumfiv.core.theme.TextSecondary
import com.bilqoho9.mumfiv.core.theme.WheatGold
import com.bilqoho9.mumfiv.core.ui.PrimaryButton
import com.bilqoho9.mumfiv.core.ui.ScreenBackground
import com.bilqoho9.mumfiv.core.ui.SecondaryButton
import com.bilqoho9.mumfiv.core.ui.StatCard
import com.bilqoho9.mumfiv.core.ui.formatHarvest

@Composable
fun MenuScreen(
    onPlay: () -> Unit,
    onRules: () -> Unit,
    onSettings: () -> Unit
) {
    val viewModel: MenuViewModel = viewModel(factory = ServiceLocator.factory)
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        viewModel.refresh()
    }
    MenuContent(
        state = state,
        onPlay = onPlay,
        onRules = onRules,
        onSettings = onSettings
    )
}

@Composable
private fun MenuContent(
    state: MenuUiState,
    onPlay: () -> Unit,
    onRules: () -> Unit,
    onSettings: () -> Unit
) {
    var appeared by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        appeared = true
    }
    val rise by animateFloatAsState(
        targetValue = if (appeared) 0f else 90f,
        animationSpec = tween(520, easing = FastOutSlowInEasing),
        label = "menuSheet"
    )

    ScreenBackground(
        overlay = listOf(
            Color(0x1A000000),
            Color(0x40000000),
            Cream.copy(alpha = 0.90f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = stringResource(R.string.cd_logo),
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 56.dp)
                        .size(112.dp)
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(start = 24.dp, bottom = 10.dp)
                        .size(width = 104.dp, height = 18.dp)
                        .background(Color(0x33000000), RoundedCornerShape(9.dp))
                )
                Image(
                    painter = painterResource(R.drawable.sprite_1),
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(start = 26.dp, bottom = 16.dp)
                        .size(108.dp)
                )
                Image(
                    painter = painterResource(R.drawable.sprite_4),
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(end = 28.dp, bottom = 18.dp)
                        .size(72.dp)
                )
            }
            MenuSheet(
                state = state,
                onPlay = onPlay,
                onRules = onRules,
                onSettings = onSettings,
                modifier = Modifier.offset(y = rise.dp)
            )
        }
    }
}

@Composable
private fun MenuSheet(
    state: MenuUiState,
    onPlay: () -> Unit,
    onRules: () -> Unit,
    onSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .shadow(18.dp, shape, ambientColor = Color(0xFF4A3B23), spotColor = Color(0xFF4A3B23))
            .clip(shape)
            .background(Brush.verticalGradient(listOf(Burlap, Cream)))
            .border(2.dp, Hemp, shape)
            .padding(horizontal = 20.dp)
            .padding(top = 12.dp, bottom = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .width(44.dp)
                .height(4.dp)
                .background(Hemp, RoundedCornerShape(2.dp))
        )
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = stringResource(R.string.menu_title),
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = stringResource(R.string.menu_tagline),
            style = MaterialTheme.typography.labelMedium,
            color = TextSecondary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(14.dp))
        if (state.hasRecords) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                StatCard(
                    label = stringResource(R.string.stat_best_harvest),
                    value = formatHarvest(state.bestHarvest),
                    accent = WheatGold,
                    iconRes = R.drawable.ic_trophy,
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    label = stringResource(R.string.stat_best_day),
                    value = state.bestDay.toString(),
                    accent = Sage,
                    iconRes = R.drawable.ic_sprout,
                    modifier = Modifier.weight(1f)
                )
            }
        } else {
            Text(
                text = stringResource(R.string.menu_first_run),
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.menu_hint),
            style = MaterialTheme.typography.labelSmall,
            color = TextSecondary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(10.dp))
        PrimaryButton(
            text = stringResource(R.string.play),
            onClick = onPlay,
            iconRes = R.drawable.ic_sprout,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(14.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SecondaryButton(
                text = stringResource(R.string.rules),
                onClick = onRules,
                iconRes = R.drawable.ic_book,
                modifier = Modifier.weight(1f)
            )
            SecondaryButton(
                text = stringResource(R.string.settings),
                onClick = onSettings,
                iconRes = R.drawable.ic_tune,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

private fun Modifier.safeDrawingPadding(): Modifier = this
