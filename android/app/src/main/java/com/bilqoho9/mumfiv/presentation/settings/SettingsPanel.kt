package com.bilqoho9.mumfiv.presentation.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bilqoho9.mumfiv.R
import com.bilqoho9.mumfiv.core.di.ServiceLocator
import com.bilqoho9.mumfiv.core.theme.Burlap
import com.bilqoho9.mumfiv.core.theme.Cream
import com.bilqoho9.mumfiv.core.theme.Hemp
import com.bilqoho9.mumfiv.core.theme.Linen
import com.bilqoho9.mumfiv.core.theme.Sage
import com.bilqoho9.mumfiv.core.theme.Terracotta
import com.bilqoho9.mumfiv.core.theme.TextMuted
import com.bilqoho9.mumfiv.core.theme.TextPrimary
import com.bilqoho9.mumfiv.core.theme.TextSecondary
import com.bilqoho9.mumfiv.core.ui.PlankCard
import com.bilqoho9.mumfiv.core.ui.ScreenBackground
import com.bilqoho9.mumfiv.core.ui.SecondaryButton
import com.bilqoho9.mumfiv.core.ui.SectionHeading
import com.bilqoho9.mumfiv.domain.model.StormPace
import com.bilqoho9.mumfiv.presentation.dialog.ConfirmResetDialog

@Composable
fun SettingsPanel(onMenu: () -> Unit) {
    val viewModel: SettingsViewModel = viewModel(factory = ServiceLocator.factory)
    val state by viewModel.state.collectAsStateWithLifecycle()
    SettingsContent(
        state = state,
        onPace = viewModel::choosePace,
        onGuideTrail = viewModel::toggleGuideTrail,
        onBoldSheaves = viewModel::toggleBoldSheaves,
        onAskReset = viewModel::askReset,
        onDismissReset = viewModel::dismissReset,
        onConfirmReset = viewModel::confirmReset,
        onMenu = onMenu
    )
}

@Composable
private fun SettingsContent(
    state: SettingsUiState,
    onPace: (StormPace) -> Unit,
    onGuideTrail: (Boolean) -> Unit,
    onBoldSheaves: (Boolean) -> Unit,
    onAskReset: () -> Unit,
    onDismissReset: () -> Unit,
    onConfirmReset: () -> Unit,
    onMenu: () -> Unit
) {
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
            SectionHeading(text = stringResource(R.string.settings_title))
            Spacer(modifier = Modifier.height(16.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OptionCard(
                    title = stringResource(R.string.set_pace_title),
                    body = stringResource(R.string.set_pace_body)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        val gentleState = stringResource(
                            if (state.pace == StormPace.GENTLE) R.string.sd_pace_selected else R.string.sd_off
                        )
                        val steadyState = stringResource(
                            if (state.pace == StormPace.STEADY) R.string.sd_pace_selected else R.string.sd_off
                        )
                        SecondaryButton(
                            text = stringResource(R.string.set_pace_gentle),
                            onClick = { onPace(StormPace.GENTLE) },
                            iconRes = if (state.pace == StormPace.GENTLE) R.drawable.ic_check else null,
                            accent = Sage,
                            modifier = Modifier
                                .weight(1f)
                                .semantics { stateDescription = gentleState }
                        )
                        SecondaryButton(
                            text = stringResource(R.string.set_pace_steady),
                            onClick = { onPace(StormPace.STEADY) },
                            iconRes = if (state.pace == StormPace.STEADY) R.drawable.ic_check else null,
                            accent = Sage,
                            modifier = Modifier
                                .weight(1f)
                                .semantics { stateDescription = steadyState }
                        )
                    }
                }
                OptionCard(
                    title = stringResource(R.string.set_trail_title),
                    body = stringResource(R.string.set_trail_body)
                ) {
                    HarvestSwitch(checked = state.guideTrail, onChange = onGuideTrail)
                }
                OptionCard(
                    title = stringResource(R.string.set_bold_title),
                    body = stringResource(R.string.set_bold_body)
                ) {
                    HarvestSwitch(checked = state.boldSheaves, onChange = onBoldSheaves)
                }
                OptionCard(
                    title = stringResource(R.string.set_records_title),
                    body = stringResource(R.string.set_records_body)
                ) {
                    SecondaryButton(
                        text = stringResource(R.string.set_records_action),
                        onClick = onAskReset,
                        accent = Terracotta,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            SecondaryButton(
                text = stringResource(R.string.menu),
                onClick = onMenu,
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (state.confirmReset) {
            ConfirmResetDialog(onConfirm = onConfirmReset, onDismiss = onDismissReset)
        }
    }
}

@Composable
private fun OptionCard(
    title: String,
    body: String,
    control: @Composable () -> Unit
) {
    PlankCard(
        modifier = Modifier.fillMaxWidth(),
        radius = 18.dp,
        border = Hemp,
        elevation = 8.dp,
        contentPadding = 14.dp
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = body,
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            control()
        }
    }
}

@Composable
private fun HarvestSwitch(checked: Boolean, onChange: (Boolean) -> Unit) {
    val label = stringResource(if (checked) R.string.sd_on else R.string.sd_off)
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End
    ) {
        Switch(
            checked = checked,
            onCheckedChange = onChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Cream,
                checkedTrackColor = Sage,
                uncheckedThumbColor = Cream,
                uncheckedTrackColor = TextMuted
            ),
            modifier = Modifier.semantics { stateDescription = label }
        )
    }
}
