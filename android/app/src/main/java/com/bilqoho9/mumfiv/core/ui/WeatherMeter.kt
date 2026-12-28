package com.bilqoho9.mumfiv.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.bilqoho9.mumfiv.R
import com.bilqoho9.mumfiv.core.theme.HempDeep
import com.bilqoho9.mumfiv.core.theme.Sage
import com.bilqoho9.mumfiv.core.theme.Terracotta
import com.bilqoho9.mumfiv.core.theme.WheatGold

@Composable
fun WeatherMeter(
    charges: Int,
    max: Int,
    modifier: Modifier = Modifier
) {
    val description = stringResource(R.string.cd_weather)
    val low = charges <= 6
    val shape = RoundedCornerShape(5.dp)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(10.dp)
            .clip(shape)
            .background(HempDeep)
            .border(1.dp, if (low) Terracotta else HempDeep.copy(alpha = 0f), shape)
            .padding(horizontal = 2.dp, vertical = 2.dp)
            .semantics { contentDescription = description },
        horizontalArrangement = Arrangement.spacedBy(1.dp)
    ) {
        for (pip in 0 until max) {
            val filled = pip < charges
            val tone = when {
                !filled -> Color(0x33000000)
                low -> Terracotta
                pip > max * 2 / 3 -> WheatGold
                else -> Sage
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(1.dp))
                    .background(tone)
            )
        }
    }
}
