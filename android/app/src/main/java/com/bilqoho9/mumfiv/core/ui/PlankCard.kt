package com.bilqoho9.mumfiv.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.bilqoho9.mumfiv.core.theme.Burlap
import com.bilqoho9.mumfiv.core.theme.Hemp

@Composable
fun PlankCard(
    modifier: Modifier = Modifier,
    radius: Dp = 20.dp,
    fill: List<Color> = listOf(Burlap, Hemp),
    border: Color = Hemp,
    elevation: Dp = 12.dp,
    contentPadding: Dp = 16.dp,
    content: @Composable BoxScope.() -> Unit
) {
    val shape = RoundedCornerShape(radius)
    Box(
        modifier = modifier
            .shadow(elevation, shape, ambientColor = Color(0xFF4A3B23), spotColor = Color(0xFF4A3B23))
            .clip(shape)
            .background(Brush.verticalGradient(fill))
            .border(2.dp, border, shape)
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0x59FFFFFF), Color(0x00FFFFFF), Color(0x14000000))
                    )
                )
        )
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(contentPadding),
            contentAlignment = Alignment.Center,
            content = content
        )
    }
}
