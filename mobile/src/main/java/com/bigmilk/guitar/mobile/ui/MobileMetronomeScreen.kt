package com.bigmilk.guitar.mobile.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bigmilk.guitar.mobile.theme.MobileColors
import com.fernando.wearguitar.metronome.MetronomeBeatState
import com.fernando.wearguitar.metronome.MetronomeConfig
import com.fernando.wearguitar.metronome.MetronomeSound
import com.fernando.wearguitar.metronome.Subdivision
import com.fernando.wearguitar.metronome.TimeSignature
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MobileMetronomeScreen(
    config: MetronomeConfig,
    beatState: MetronomeBeatState,
    onTogglePlay: () -> Unit,
    onAdjustBpm: (Int) -> Unit,
    onSetBpm: (Int) -> Unit,
    onTapTempo: () -> Unit,
    onSelectTimeSignature: (TimeSignature) -> Unit,
    onSelectSubdivision: (Subdivision) -> Unit,
    onSelectSound: (MetronomeSound) -> Unit,
    onToggleAccent: () -> Unit,
    onToggleVibrate: () -> Unit
) {
    var flashTarget by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(beatState.pulseCounter) {
        if (beatState.isPlaying && beatState.pulseCounter > 0) {
            flashTarget = if (beatState.currentSubBeat == 0) 1f else 0.4f
            delay(85)
            flashTarget = 0f
        } else {
            flashTarget = 0f
        }
    }
    val flashAlpha by animateFloatAsState(
        targetValue = flashTarget,
        animationSpec = tween(durationMillis = 90),
        label = "mobile_beat_flash"
    )

    val isAccentNow = beatState.isPlaying &&
        beatState.currentBeat == 1 &&
        config.accentFirstBeat &&
        config.timeSignature.beatsPerMeasure > 1

    val pulseAccentColor = if (isAccentNow) MobileColors.CandyAppleRed else MobileColors.TuneAmber

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF1F0A10), MobileColors.Background)
                )
            )
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Main Tempo & Visualizer Card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MobileColors.SurfaceDark,
            shape = RoundedCornerShape(26.dp),
            border = BorderStroke(
                width = if (flashAlpha > 0.05f) 2.dp else 1.dp,
                color = if (flashAlpha > 0.05f) {
                    pulseAccentColor.copy(alpha = 0.4f + 0.6f * flashAlpha)
                } else {
                    MobileColors.BorderSubtle
                }
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Beat dots visualizer
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val totalBeats = config.timeSignature.beatsPerMeasure
                    for (beat in 1..totalBeats) {
                        val active = beatState.isPlaying && beatState.currentBeat == beat
                        val isFirst = beat == 1 && config.accentFirstBeat && totalBeats > 1
                        val dotColor = when {
                            active && isFirst -> MobileColors.CandyAppleRed
                            active -> MobileColors.TuneAmber
                            isFirst -> MobileColors.CandyAppleRed.copy(alpha = 0.35f)
                            else -> Color(0xFF323240)
                        }
                        Box(
                            modifier = Modifier
                                .size(if (active) 16.dp else 12.dp)
                                .clip(CircleShape)
                                .background(dotColor)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // BPM display + fine adjustments
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        StepButton(label = "-5") { onAdjustBpm(-5) }
                        StepIconButton(icon = Icons.Rounded.Remove, desc = "Decrease BPM") {
                            onAdjustBpm(-1)
                        }
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = config.bpm.toString(),
                            color = MobileColors.TextPrimary,
                            fontSize = 58.sp,
                            fontWeight = FontWeight.ExtraBold,
                            lineHeight = 60.sp
                        )
                        Text(
                            text = "BPM",
                            color = MobileColors.MapleWarm,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        StepIconButton(icon = Icons.Rounded.Add, desc = "Increase BPM") {
                            onAdjustBpm(1)
                        }
                        StepButton(label = "+5") { onAdjustBpm(5) }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Slider(
                    value = config.bpm.toFloat(),
                    onValueChange = { onSetBpm(it.roundToInt()) },
                    valueRange = MetronomeConfig.MIN_BPM.toFloat()..MetronomeConfig.MAX_BPM.toFloat(),
                    colors = SliderDefaults.colors(
                        thumbColor = MobileColors.CandyAppleRed,
                        activeTrackColor = MobileColors.CandyAppleRed,
                        inactiveTrackColor = MobileColors.SurfaceElevated
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Primary action row: TAP TEMPO + PLAY/STOP
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = onTapTempo,
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MobileColors.SurfaceElevated,
                            contentColor = MobileColors.MapleWarm
                        )
                    ) {
                        Text("TAP TEMPO", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }

                    Button(
                        onClick = onTogglePlay,
                        modifier = Modifier
                            .weight(1.35f)
                            .height(52.dp),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (beatState.isPlaying) {
                                MobileColors.SurfaceElevated
                            } else {
                                MobileColors.CandyAppleRed
                            },
                            contentColor = if (beatState.isPlaying) {
                                MobileColors.CrimsonGlow
                            } else {
                                Color.White
                            }
                        )
                    ) {
                        Icon(
                            imageVector = if (beatState.isPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (beatState.isPlaying) "STOP" else "PLAY",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }

        // Options Card: Time Signature, Subdivision, Sound, Toggles
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MobileColors.SurfaceDark,
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, MobileColors.BorderSubtle)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OptionSection(title = "Time Signature") {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        TimeSignature.entries.forEach { ts ->
                            SelectablePill(
                                label = ts.label,
                                selected = config.timeSignature == ts,
                                onClick = { onSelectTimeSignature(ts) }
                            )
                        }
                    }
                }

                OptionSection(title = "Subdivision") {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Subdivision.entries.forEach { sub ->
                            SelectablePill(
                                label = sub.label,
                                selected = config.subdivision == sub,
                                onClick = { onSelectSubdivision(sub) }
                            )
                        }
                    }
                }

                OptionSection(title = "Sound") {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        MetronomeSound.entries.forEach { snd ->
                            SelectablePill(
                                label = snd.label,
                                selected = config.sound == snd,
                                onClick = { onSelectSound(snd) }
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Accent Beat 1",
                            color = MobileColors.TextPrimary,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "Higher pitch & pulse on the first beat",
                            color = MobileColors.TextSecondary,
                            fontSize = 11.sp
                        )
                    }
                    Switch(
                        checked = config.accentFirstBeat,
                        onCheckedChange = { onToggleAccent() },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = MobileColors.CandyAppleRed
                        )
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Haptic Vibration",
                            color = MobileColors.TextPrimary,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "Vibrate on each main beat",
                            color = MobileColors.TextSecondary,
                            fontSize = 11.sp
                        )
                    }
                    Switch(
                        checked = config.vibrateOnBeat,
                        onCheckedChange = { onToggleVibrate() },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = MobileColors.CandyAppleRed
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun OptionSection(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = title.uppercase(),
            color = MobileColors.MapleWarm,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
        content()
    }
}

@Composable
private fun SelectablePill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .background(if (selected) MobileColors.CandyAppleRed else MobileColors.Background)
            .border(
                1.dp,
                if (selected) MobileColors.CandyAppleRed else MobileColors.BorderSubtle,
                RoundedCornerShape(14.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 7.dp)
    ) {
        Text(
            text = label,
            color = if (selected) Color.White else MobileColors.TextPrimary,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun StepButton(label: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(38.dp)
            .clip(CircleShape)
            .background(MobileColors.Background)
            .border(1.dp, MobileColors.BorderSubtle, CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = MobileColors.TextSecondary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun StepIconButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    desc: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(MobileColors.SurfaceElevated)
            .border(1.dp, MobileColors.BorderSubtle, CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = desc,
            tint = MobileColors.TextPrimary,
            modifier = Modifier.size(20.dp)
        )
    }
}
