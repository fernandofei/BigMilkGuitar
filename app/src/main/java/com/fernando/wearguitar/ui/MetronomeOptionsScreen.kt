package com.fernando.wearguitar.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.scrollBy
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.input.rotary.onRotaryScrollEvent
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.rememberScalingLazyListState
import androidx.wear.compose.material.Chip
import androidx.wear.compose.material.ChipDefaults
import androidx.wear.compose.material.Icon
import androidx.wear.compose.material.ListHeader
import androidx.wear.compose.material.PositionIndicator
import androidx.wear.compose.material.Scaffold
import androidx.wear.compose.material.Switch
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import androidx.wear.compose.material.ToggleChip
import androidx.wear.compose.material.ToggleChipDefaults
import androidx.wear.compose.material.Vignette
import androidx.wear.compose.material.VignettePosition
import com.fernando.wearguitar.metronome.MetronomeConfig
import com.fernando.wearguitar.theme.WearGuitarColors
import kotlinx.coroutines.launch

@Composable
fun MetronomeOptionsScreen(
    config: MetronomeConfig,
    onCycleTimeSignature: () -> Unit,
    onCycleSubdivision: () -> Unit,
    onCycleSound: () -> Unit,
    onToggleAccent: () -> Unit,
    onToggleVibrate: () -> Unit
) {
    val listState = rememberScalingLazyListState()
    val focusRequester = remember { FocusRequester() }
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    Scaffold(
        timeText = { TimeText() },
        vignette = { Vignette(vignettePosition = VignettePosition.TopAndBottom) },
        positionIndicator = { PositionIndicator(scalingLazyListState = listState) }
    ) {
        ScalingLazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .background(WearGuitarColors.OledBlack)
                .onRotaryScrollEvent {
                    coroutineScope.launch {
                        listState.scrollBy(it.verticalScrollPixels)
                    }
                    true
                }
                .focusRequester(focusRequester)
                .focusable()
        ) {
            item {
                ListHeader {
                    Text(
                        text = "Metronome Options",
                        color = WearGuitarColors.MapleWarm,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            item {
                Chip(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp),
                    onClick = onCycleTimeSignature,
                    label = {
                        Text(
                            text = "Time Signature",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    },
                    secondaryLabel = {
                        Text(
                            text = config.timeSignature.label,
                            fontSize = 11.sp,
                            color = WearGuitarColors.TuneAmber
                        )
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Rounded.MusicNote,
                            contentDescription = "Time Signature",
                            tint = WearGuitarColors.CandyAppleRed
                        )
                    },
                    colors = ChipDefaults.chipColors(
                        backgroundColor = WearGuitarColors.SurfaceDark,
                        contentColor = WearGuitarColors.TextPrimary
                    )
                )
            }

            item {
                Chip(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp),
                    onClick = onCycleSubdivision,
                    label = {
                        Text(
                            text = "Subdivision",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    },
                    secondaryLabel = {
                        Text(
                            text = config.subdivision.label,
                            fontSize = 11.sp,
                            color = WearGuitarColors.TuneAmber,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Rounded.Speed,
                            contentDescription = "Subdivision",
                            tint = WearGuitarColors.CandyAppleRed
                        )
                    },
                    colors = ChipDefaults.chipColors(
                        backgroundColor = WearGuitarColors.SurfaceDark,
                        contentColor = WearGuitarColors.TextPrimary
                    )
                )
            }

            item {
                Chip(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp),
                    onClick = onCycleSound,
                    label = {
                        Text(
                            text = "Sound",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    },
                    secondaryLabel = {
                        Text(
                            text = config.sound.label,
                            fontSize = 11.sp,
                            color = WearGuitarColors.TuneAmber
                        )
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Rounded.GraphicEq,
                            contentDescription = "Sound",
                            tint = WearGuitarColors.CandyAppleRed
                        )
                    },
                    colors = ChipDefaults.chipColors(
                        backgroundColor = WearGuitarColors.SurfaceDark,
                        contentColor = WearGuitarColors.TextPrimary
                    )
                )
            }

            item {
                ToggleChip(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp),
                    checked = config.accentFirstBeat,
                    onCheckedChange = { onToggleAccent() },
                    label = {
                        Text(
                            text = "Accent beat 1",
                            fontSize = 12.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    toggleControl = {
                        Switch(checked = config.accentFirstBeat)
                    },
                    colors = ToggleChipDefaults.toggleChipColors(
                        checkedStartBackgroundColor = WearGuitarColors.SurfaceDark,
                        checkedEndBackgroundColor = WearGuitarColors.CandyAppleRedDark.copy(alpha = 0.55f),
                        uncheckedStartBackgroundColor = WearGuitarColors.SurfaceDark,
                        uncheckedEndBackgroundColor = WearGuitarColors.SurfaceDark
                    )
                )
            }

            item {
                ToggleChip(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp),
                    checked = config.vibrateOnBeat,
                    onCheckedChange = { onToggleVibrate() },
                    label = {
                        Text(
                            text = "Wrist haptic",
                            fontSize = 12.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    toggleControl = {
                        Switch(checked = config.vibrateOnBeat)
                    },
                    colors = ToggleChipDefaults.toggleChipColors(
                        checkedStartBackgroundColor = WearGuitarColors.SurfaceDark,
                        checkedEndBackgroundColor = WearGuitarColors.CandyAppleRedDark.copy(alpha = 0.55f),
                        uncheckedStartBackgroundColor = WearGuitarColors.SurfaceDark,
                        uncheckedEndBackgroundColor = WearGuitarColors.SurfaceDark
                    )
                )
            }
        }
    }
}
