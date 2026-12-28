package com.bilqoho9.mumfiv.core.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.bilqoho9.mumfiv.core.theme.DisabledFill
import com.bilqoho9.mumfiv.core.theme.Hemp
import com.bilqoho9.mumfiv.core.theme.Linen
import com.bilqoho9.mumfiv.core.theme.TextMuted
import com.bilqoho9.mumfiv.core.theme.TextPrimary
import com.bilqoho9.mumfiv.core.theme.TextSecondary

@Composable
fun SecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconRes: Int? = null,
    enabled: Boolean = true,
    accent: Color = TextSecondary
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val press by animateFloatAsState(
        targetValue = if (pressed) 0.96f else 1f,
        animationSpec = spring(dampingRatio = 0.5f, stiffness = 900f),
        label = "secondaryPress"
    )
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        interactionSource = interaction,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.5.dp, if (enabled) Hemp else DisabledFill),
        contentPadding = PaddingValues(horizontal = 14.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (enabled) Linen else DisabledFill,
            contentColor = TextPrimary,
            disabledContainerColor = DisabledFill,
            disabledContentColor = TextMuted
        ),
        modifier = modifier
            .height(48.dp)
            .scale(press)
    ) {
        if (iconRes != null) {
            GlyphIcon(
                res = iconRes,
                tint = if (enabled) accent else TextMuted,
                size = 24.dp
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = if (enabled) TextPrimary else TextMuted
        )
    }
}
