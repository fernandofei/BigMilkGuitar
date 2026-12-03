package com.fernando.wearguitar

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.wear.compose.navigation.SwipeDismissableNavHost
import androidx.wear.compose.navigation.composable
import androidx.wear.compose.navigation.rememberSwipeDismissableNavController
import com.fernando.wearguitar.theme.WearGuitarTheme
import com.fernando.wearguitar.ui.AboutScreen
import com.fernando.wearguitar.ui.HomeScreen
import com.fernando.wearguitar.ui.MetronomeOptionsScreen
import com.fernando.wearguitar.ui.MetronomeScreen
import com.fernando.wearguitar.ui.TunerScreen
import com.fernando.wearguitar.ui.TuningPickerScreen

private object Routes {
    const val HOME = "home"
    const val TUNER = "tuner"
    const val TUNING_PICKER = "tuning_picker"
    const val METRONOME = "metronome"
    const val METRONOME_OPTIONS = "metronome_options"
    const val ABOUT = "about"
}

class MainActivity : ComponentActivity() {
    private val viewModel: WearGuitarViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            WearGuitarTheme {
                WearGuitarApp(
                    viewModel = viewModel,
                    onKeepScreenOnChanged = { keepOn ->
                        if (keepOn) {
                            window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
                        } else {
                            window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
                        }
                    }
                )
            }
        }
    }

    override fun onStop() {
        super.onStop()
        viewModel.stopTuner()
        viewModel.stopMetronome()
    }
}

@Composable
private fun WearGuitarApp(
    viewModel: WearGuitarViewModel,
    onKeepScreenOnChanged: (Boolean) -> Unit
) {
    val navController = rememberSwipeDismissableNavController()
    val tunerUiState by viewModel.tunerUiState.collectAsState()
    val tunerAudioReading by viewModel.tunerAudioReading.collectAsState()
    val metronomeConfig by viewModel.metronomeConfig.collectAsState()
    val metronomeBeatState by viewModel.metronomeBeatState.collectAsState()

    val shouldKeepAwake = tunerAudioReading.isListening || metronomeBeatState.isPlaying
    LaunchedEffect(shouldKeepAwake) {
        onKeepScreenOnChanged(shouldKeepAwake)
    }

    SwipeDismissableNavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                currentTuningName = tunerUiState.selectedTuning.name,
                currentBpm = metronomeConfig.bpm,
                currentTimeSignature = metronomeConfig.timeSignature.label,
                isMetronomePlaying = metronomeBeatState.isPlaying,
                onOpenTuner = { navController.navigate(Routes.TUNER) },
                onOpenMetronome = { navController.navigate(Routes.METRONOME) },
                onOpenAbout = { navController.navigate(Routes.ABOUT) }
            )
        }

        composable(Routes.ABOUT) {
            AboutScreen()
        }

        composable(Routes.TUNER) {
            val pitchMatch = viewModel.matchPitch(tunerAudioReading, tunerUiState)
            TunerScreen(
                uiState = tunerUiState,
                audioReading = tunerAudioReading,
                pitchMatch = pitchMatch,
                onStartListening = { viewModel.startTuner() },
                onStopListening = { viewModel.stopTuner() },
                onPlayReferenceString = { viewModel.playReferenceString(it) },
                onToggleLockString = { viewModel.toggleLockString(it) },
                onClearLockedString = { viewModel.clearLockedString() },
                onOpenTuningPicker = { navController.navigate(Routes.TUNING_PICKER) },
                onInTuneHaptic = { viewModel.triggerInTuneHaptic() }
            )
        }

        composable(Routes.TUNING_PICKER) {
            TuningPickerScreen(
                selectedTuning = tunerUiState.selectedTuning,
                onSelectTuning = { tuning ->
                    viewModel.selectTuning(tuning)
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.METRONOME) {
            MetronomeScreen(
                config = metronomeConfig,
                beatState = metronomeBeatState,
                onTogglePlay = { viewModel.toggleMetronome() },
                onAdjustBpm = { viewModel.adjustBpm(it) },
                onTapTempo = { viewModel.onTapTempo() },
                onOpenOptions = { navController.navigate(Routes.METRONOME_OPTIONS) }
            )
        }

        composable(Routes.METRONOME_OPTIONS) {
            MetronomeOptionsScreen(
                config = metronomeConfig,
                onCycleTimeSignature = { viewModel.cycleTimeSignature() },
                onCycleSubdivision = { viewModel.cycleSubdivision() },
                onCycleSound = { viewModel.cycleSound() },
                onToggleAccent = { viewModel.toggleAccentFirstBeat() },
                onToggleVibrate = { viewModel.toggleVibrateOnBeat() }
            )
        }
    }
}
