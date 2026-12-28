package com.bilqoho9.mumfiv.presentation.splash

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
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
import com.bilqoho9.mumfiv.core.theme.Barnwood
import com.bilqoho9.mumfiv.core.theme.BarnwoodLight
import com.bilqoho9.mumfiv.core.theme.Loam
import com.bilqoho9.mumfiv.core.theme.LoamMid
import com.bilqoho9.mumfiv.core.theme.TextOnDark
import com.bilqoho9.mumfiv.core.theme.TextOnDarkSoft
import com.bilqoho9.mumfiv.core.theme.TextMuted
import com.bilqoho9.mumfiv.core.theme.WheatGold
import com.bilqoho9.mumfiv.core.ui.PlankCard
import com.bilqoho9.mumfiv.core.ui.ScreenBackground

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val viewModel: SplashViewModel = viewModel(factory = ServiceLocator.factory)
    val finished by viewModel.finished.collectAsStateWithLifecycle()
    LaunchedEffect(finished) {
        if (finished) onFinished()
    }
    SplashContent()
}

@Composable
private fun SplashContent() {
    var appeared by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        appeared = true
    }
    val cardScale by animateFloatAsState(
        targetValue = if (appeared) 1f else 0.82f,
        animationSpec = tween(620, easing = FastOutSlowInEasing),
        label = "splashCard"
    )
    val textShift by animateFloatAsState(
        targetValue = if (appeared) 0f else 24f,
        animationSpec = tween(640, delayMillis = 200, easing = FastOutSlowInEasing),
        label = "splashText"
    )
    val transition = rememberInfiniteTransition(label = "splashLoop")
    val glow by transition.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.78f,
        animationSpec = infiniteRepeatable(tween(1800, easing = LinearEasing), RepeatMode.Reverse),
        label = "splashGlow"
    )
    val sway by transition.animateFloat(
        initialValue = -4f,
        targetValue = 4f,
        animationSpec = infiniteRepeatable(tween(2200, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "splashSway"
    )

    ScreenBackground(
        overlay = listOf(
            Loam.copy(alpha = 0.94f),
            LoamMid.copy(alpha = 0.92f),
            Barnwood.copy(alpha = 0.96f)
        )
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color(0x00000000), Color(0x992E2416))
                    )
                )
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(bottom = 52.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom
        ) {
            Image(
                painter = painterResource(R.drawable.sprite_3),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(46.dp)
                    .rotate(sway)
                    .alpha(0.5f)
            )
            Image(
                painter = painterResource(R.drawable.sprite_3),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(62.dp)
                    .rotate(-sway)
                    .alpha(0.65f)
            )
            Image(
                painter = painterResource(R.drawable.sprite_3),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(46.dp)
                    .rotate(sway)
                    .alpha(0.5f)
            )
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(contentAlignment = Alignment.Center) {
                Box(
                    modifier = Modifier
                        .size(228.dp)
                        .alpha(glow)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(WheatGold.copy(alpha = 0.42f), Color(0x00000000))
                            )
                        )
                )
                PlankCard(
                    modifier = Modifier
                        .size(196.dp)
                        .scale(cardScale),
                    radius = 28.dp,
                    fill = listOf(Barnwood, Loam),
                    border = BarnwoodLight,
                    elevation = 22.dp,
                    contentPadding = 24.dp
                ) {
                    Image(
                        painter = painterResource(R.drawable.logo),
                        contentDescription = stringResource(R.string.cd_logo),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(148.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(30.dp))
            Text(
                text = stringResource(R.string.splash_title),
                style = MaterialTheme.typography.displaySmall,
                color = TextOnDark,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = textShift.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.splash_subtitle),
                style = MaterialTheme.typography.labelMedium,
                color = TextOnDarkSoft,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(38.dp))
            LinearProgressIndicator(
                modifier = Modifier
                    .width(180.dp)
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = WheatGold,
                trackColor = Barnwood
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = stringResource(R.string.splash_loading),
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted,
                textAlign = TextAlign.Center
            )
        }
    }
}
