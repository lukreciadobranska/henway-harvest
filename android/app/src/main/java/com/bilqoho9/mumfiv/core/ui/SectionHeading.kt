package com.bilqoho9.mumfiv.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.bilqoho9.mumfiv.core.theme.Sage
import com.bilqoho9.mumfiv.core.theme.TextPrimary

@Composable
fun SectionHeading(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = TextPrimary,
    underline: Color = Sage
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.headlineMedium,
            color = color
        )
        Box(
            modifier = Modifier
                .width(56.dp)
                .height(3.dp)
                .background(underline, RoundedCornerShape(2.dp))
        )
    }
}
