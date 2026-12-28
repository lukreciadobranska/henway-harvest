package com.bilqoho9.mumfiv.presentation.rules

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.bilqoho9.mumfiv.R
import com.bilqoho9.mumfiv.core.theme.Burlap
import com.bilqoho9.mumfiv.core.theme.Cream
import com.bilqoho9.mumfiv.core.theme.Hemp
import com.bilqoho9.mumfiv.core.theme.Linen
import com.bilqoho9.mumfiv.core.theme.Sage
import com.bilqoho9.mumfiv.core.theme.Terracotta
import com.bilqoho9.mumfiv.core.theme.TextPrimary
import com.bilqoho9.mumfiv.core.theme.TextSecondary
import com.bilqoho9.mumfiv.core.theme.WheatGold
import com.bilqoho9.mumfiv.core.ui.GlyphIcon
import com.bilqoho9.mumfiv.core.ui.PlankCard
import com.bilqoho9.mumfiv.core.ui.ScreenBackground
import com.bilqoho9.mumfiv.core.ui.SecondaryButton
import com.bilqoho9.mumfiv.core.ui.SectionHeading

@Composable
fun RulesPanel(onMenu: () -> Unit) {
    ScreenBackground(
        overlay = listOf(
            Burlap.copy(alpha = 0.94f),
            Cream.copy(alpha = 0.92f),
            Linen.copy(alpha = 0.95f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionHeading(text = stringResource(R.string.rules_title))
            Spacer(modifier = Modifier.height(16.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                RuleCard(
                    iconRes = R.drawable.ic_storm,
                    accent = Terracotta,
                    title = stringResource(R.string.rules_beat_title),
                    body = stringResource(R.string.rules_beat_body)
                )
                RuleCard(
                    iconRes = R.drawable.ic_sprout,
                    accent = Sage,
                    title = stringResource(R.string.rules_ripe_title),
                    body = stringResource(R.string.rules_ripe_body)
                )
                RuleCard(
                    iconRes = R.drawable.ic_whistle,
                    accent = WheatGold,
                    title = stringResource(R.string.rules_nerve_title),
                    body = stringResource(R.string.rules_nerve_body)
                )
                RuleCard(
                    iconRes = R.drawable.ic_basket,
                    accent = Terracotta,
                    title = stringResource(R.string.rules_door_title),
                    body = stringResource(R.string.rules_door_body)
                )
            }
            Spacer(modifier = Modifier.height(14.dp))
            SecondaryButton(
                text = stringResource(R.string.menu),
                onClick = onMenu,
                iconRes = R.drawable.ic_book,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun RuleCard(iconRes: Int, accent: Color, title: String, body: String) {
    PlankCard(
        modifier = Modifier.fillMaxWidth(),
        radius = 18.dp,
        border = Hemp,
        elevation = 8.dp,
        contentPadding = 14.dp
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(accent.copy(alpha = 0.16f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                GlyphIcon(res = iconRes, tint = accent, size = 24.dp)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }
        }
    }
}
