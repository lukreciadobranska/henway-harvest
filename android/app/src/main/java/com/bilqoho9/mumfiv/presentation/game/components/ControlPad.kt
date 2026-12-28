package com.bilqoho9.mumfiv.presentation.game.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.bilqoho9.mumfiv.R
import com.bilqoho9.mumfiv.core.theme.Burlap
import com.bilqoho9.mumfiv.core.theme.Cream
import com.bilqoho9.mumfiv.core.theme.Hemp
import com.bilqoho9.mumfiv.core.theme.Terracotta
import com.bilqoho9.mumfiv.core.theme.TerracottaDeep
import com.bilqoho9.mumfiv.core.theme.TextMuted
import com.bilqoho9.mumfiv.core.theme.TextSecondary
import com.bilqoho9.mumfiv.core.ui.ControlButton
import com.bilqoho9.mumfiv.core.ui.PrimaryButton
import com.bilqoho9.mumfiv.domain.model.Move

@Composable
fun ControlPad(
    nerve: Int,
    whistleReady: Boolean,
    enabled: Boolean,
    onMove: (Move) -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp)
    val whistleState = stringResource(
        if (whistleReady) R.string.sd_whistle_ready else R.string.sd_whistle_locked
    )
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Brush.verticalGradient(listOf(Burlap, Cream)))
            .border(1.5.dp, Hemp, shape)
            .padding(horizontal = 14.dp)
            .padding(top = 14.dp, bottom = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            ControlButton(
                text = stringResource(R.string.ctl_left),
                onClick = { onMove(Move.LEFT) },
                enabled = enabled,
                modifier = Modifier.weight(1f)
            )
            ControlButton(
                text = stringResource(R.string.ctl_up),
                onClick = { onMove(Move.UP) },
                enabled = enabled,
                modifier = Modifier.weight(1f)
            )
            ControlButton(
                text = stringResource(R.string.ctl_down),
                onClick = { onMove(Move.DOWN) },
                enabled = enabled,
                modifier = Modifier.weight(1f)
            )
            ControlButton(
                text = stringResource(R.string.ctl_right),
                onClick = { onMove(Move.RIGHT) },
                enabled = enabled,
                modifier = Modifier.weight(1f)
            )
            ControlButton(
                text = stringResource(R.string.ctl_hold),
                onClick = { onMove(Move.HOLD) },
                enabled = enabled,
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            PrimaryButton(
                text = stringResource(R.string.whistle),
                onClick = { onMove(Move.WHISTLE) },
                iconRes = R.drawable.ic_whistle,
                enabled = enabled && whistleReady,
                gradient = listOf(Terracotta, TerracottaDeep),
                modifier = Modifier
                    .weight(1f)
                    .semantics { stateDescription = whistleState }
            )
            Box(
                modifier = Modifier
                    .width(92.dp)
                    .height(56.dp)
                    .background(Hemp.copy(alpha = 0.55f), RoundedCornerShape(14.dp))
                    .border(1.dp, Hemp, RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.nerve_format, nerve),
                    style = MaterialTheme.typography.labelSmall,
                    color = if (whistleReady) TextSecondary else TextMuted,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
