package com.bilqoho9.mumfiv.presentation.game.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.bilqoho9.mumfiv.R
import com.bilqoho9.mumfiv.core.config.GameConfig
import com.bilqoho9.mumfiv.core.theme.Furrow
import com.bilqoho9.mumfiv.core.theme.Sage
import com.bilqoho9.mumfiv.core.theme.SageInk
import com.bilqoho9.mumfiv.core.theme.Soil
import com.bilqoho9.mumfiv.core.theme.SoilDeep
import com.bilqoho9.mumfiv.core.theme.Terracotta
import com.bilqoho9.mumfiv.core.theme.TextMuted
import com.bilqoho9.mumfiv.core.theme.TextPrimary
import com.bilqoho9.mumfiv.core.theme.TilledDark
import com.bilqoho9.mumfiv.core.theme.TilledLight
import com.bilqoho9.mumfiv.core.theme.WheatGold
import com.bilqoho9.mumfiv.domain.model.Ripeness
import com.bilqoho9.mumfiv.presentation.game.GameUiState

private val BOARD_FRAME = 8.dp

@Composable
fun FieldBoard(
    state: GameUiState,
    cell: Dp,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(18.dp)
    val boardWidth = cell * GameConfig.COLS + BOARD_FRAME * 2
    val boardHeight = cell * GameConfig.ROWS + BOARD_FRAME * 2
    Box(
        modifier = modifier
            .size(width = boardWidth, height = boardHeight)
            .shadow(12.dp, shape, ambientColor = SoilDeep, spotColor = SoilDeep)
            .clip(shape)
            .background(Soil)
            .border(2.dp, SoilDeep, shape)
    ) {
        Box(modifier = Modifier.padding(BOARD_FRAME)) {
            Column {
                for (row in 0 until GameConfig.ROWS) {
                    Row {
                        for (col in 0 until GameConfig.COLS) {
                            PlotCell(
                                row = row,
                                col = col,
                                cell = cell,
                                washed = state.trail.contains(row * GameConfig.COLS + col)
                            )
                        }
                    }
                }
            }
            BarnPlot(row = GameConfig.BARN_ROW, col = state.barnCol, cell = cell)
            for (crop in state.crops) {
                CropPlot(
                    row = crop.row,
                    col = crop.col,
                    cell = cell,
                    golden = crop.golden,
                    ripeness = crop.ripeness,
                    bold = state.boldSheaves
                )
            }
            for (tractor in state.tractors) {
                TractorPiece(
                    row = tractor.row,
                    col = tractor.col,
                    cell = cell,
                    facingRight = tractor.facingRight,
                    beat = state.beat
                )
            }
            FarmhandPiece(row = state.hand.row, col = state.hand.col, cell = cell)
        }
    }
}

@Composable
private fun PlotCell(row: Int, col: Int, cell: Dp, washed: Boolean) {
    val band = if (row % 2 == 0) TilledLight else TilledDark
    val zone = when (row) {
        GameConfig.HEADLAND_ROW -> SageInk.copy(alpha = 0.20f)
        GameConfig.BARN_ROW -> Soil.copy(alpha = 0.45f)
        else -> Color.Transparent
    }
    Box(
        modifier = Modifier
            .size(cell)
            .background(band)
            .border(0.5.dp, Furrow)
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(zone)
        )
        if (washed) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .padding(2.dp)
                    .background(Terracotta.copy(alpha = 0.22f), RoundedCornerShape(4.dp))
                    .border(1.dp, Terracotta.copy(alpha = 0.55f), RoundedCornerShape(4.dp))
            )
        }
    }
}

@Composable
private fun BarnPlot(row: Int, col: Int, cell: Dp) {
    Box(
        modifier = Modifier
            .offset(x = cell * col, y = cell * row)
            .size(cell),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.sprite_5),
            contentDescription = stringResource(R.string.cd_barn),
            contentScale = ContentScale.Fit,
            modifier = Modifier.size(cell * 0.92f)
        )
    }
}

@Composable
private fun CropPlot(
    row: Int,
    col: Int,
    cell: Dp,
    golden: Boolean,
    ripeness: Ripeness,
    bold: Boolean
) {
    val ripe = ripeness == Ripeness.RIPE
    Box(
        modifier = Modifier
            .offset(x = cell * col, y = cell * row)
            .size(cell),
        contentAlignment = Alignment.Center
    ) {
        if (ripe) {
            Box(
                modifier = Modifier
                    .size(cell * 0.86f)
                    .border(
                        width = if (bold) 2.dp else 1.dp,
                        color = if (bold) TextPrimary else WheatGold.copy(alpha = 0.8f),
                        shape = CircleShape
                    )
            )
        }
        Image(
            painter = painterResource(if (golden) R.drawable.sprite_4 else R.drawable.sprite_3),
            contentDescription = if (ripe) {
                stringResource(if (golden) R.string.cd_pumpkin else R.string.cd_sheaf)
            } else {
                null
            },
            contentScale = ContentScale.Fit,
            colorFilter = when (ripeness) {
                Ripeness.GREEN -> ColorFilter.tint(Sage, BlendMode.Modulate)
                Ripeness.OVERRIPE -> ColorFilter.tint(TextMuted, BlendMode.Modulate)
                Ripeness.RIPE -> null
            },
            alpha = when (ripeness) {
                Ripeness.GREEN -> 0.8f
                Ripeness.OVERRIPE -> 0.55f
                Ripeness.RIPE -> 1f
            },
            modifier = Modifier.size(
                when (ripeness) {
                    Ripeness.RIPE -> if (golden) cell * 0.78f else cell * 0.70f
                    else -> cell * 0.58f
                }
            )
        )
    }
}

@Composable
private fun TractorPiece(row: Int, col: Int, cell: Dp, facingRight: Boolean, beat: Int) {
    val pulse by animateFloatAsState(
        targetValue = if (beat % 2 == 0) 1f else 0.94f,
        animationSpec = tween(200),
        label = "tractorPulse"
    )
    Box(
        modifier = Modifier
            .offset(x = cell * col, y = cell * row)
            .size(cell),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.sprite_2),
            contentDescription = stringResource(R.string.cd_tractor),
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .size(cell * 0.92f)
                .scale(pulse)
                .graphicsLayer { scaleX = if (facingRight) 1f else -1f }
        )
    }
}

@Composable
private fun FarmhandPiece(row: Int, col: Int, cell: Dp) {
    val x by animateDpAsState(
        targetValue = cell * col,
        animationSpec = spring(dampingRatio = 0.55f, stiffness = 900f),
        label = "handX"
    )
    val y by animateDpAsState(
        targetValue = cell * row,
        animationSpec = spring(dampingRatio = 0.55f, stiffness = 900f),
        label = "handY"
    )
    Box(
        modifier = Modifier
            .offset(x = x, y = y)
            .size(cell),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(cell * 0.76f)
                .border(3.dp, Sage.copy(alpha = 0.75f), CircleShape)
        )
        Image(
            painter = painterResource(R.drawable.sprite_1),
            contentDescription = stringResource(R.string.cd_farmhand),
            contentScale = ContentScale.Fit,
            modifier = Modifier.size(cell * 0.82f)
        )
    }
}
