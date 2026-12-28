package com.bilqoho9.mumfiv.core.ui

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun GlyphIcon(
    res: Int,
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
    description: String? = null
) {
    Icon(
        painter = painterResource(res),
        contentDescription = description,
        tint = tint,
        modifier = modifier.size(size)
    )
}
