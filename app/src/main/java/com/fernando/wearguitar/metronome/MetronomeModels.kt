package com.fernando.wearguitar.metronome

import kotlin.math.roundToInt

enum class TimeSignature(val label: String, val beatsPerMeasure: Int) {
    TWO_FOUR("2/4", 2),
    THREE_FOUR("3/4", 3),
    FOUR_FOUR("4/4", 4),
    FIVE_FOUR("5/4", 5),
    SIX_EIGHT("6/8", 6),
    SEVEN_EIGHT("7/8", 7),
    FREE("Free", 1);

    fun next(): TimeSignature {
        val values = entries
        return values[(ordinal + 1) % values.size]
    }
}

enum class Subdivision(val label: String, val shortLabel: String, val pulsesPerBeat: Int) {
    QUARTER("Quarter (1x)", "1x", 1),
    EIGHTH("Eighth (2x)", "2x", 2),
    TRIPLET("Triplet (3x)", "3x", 3),
    SIXTEENTH("Sixteenth (4x)", "4x", 4);

    fun next(): Subdivision {
        val values = entries
        return values[(ordinal + 1) % values.size]
    }
}

enum class MetronomeSound(val label: String) {
    CLASSIC("Classic"),
    CLICK("Click"),
    DRUM("Drum"),
    SILENT("Silent");

    fun next(): MetronomeSound {
        val values = entries
        return values[(ordinal + 1) % values.size]
    }
}

data class MetronomeConfig(
    val bpm: Int = 120,
    val timeSignature: TimeSignature = TimeSignature.FOUR_FOUR,
    val subdivision: Subdivision = Subdivision.QUARTER,
    val sound: MetronomeSound = MetronomeSound.CLASSIC,
    val accentFirstBeat: Boolean = true,
    val vibrateOnBeat: Boolean = true
) {
    companion object {
        const val MIN_BPM = 30
        const val MAX_BPM = 240
    }
}

data class MetronomeBeatState(
    val isPlaying: Boolean = false,
    val currentBeat: Int = 0,          // 1..beatsPerMeasure (0 when stopped)
    val currentSubBeat: Int = 0,       // 0..pulsesPerBeat-1
    val pulseCounter: Long = 0L
)

object MetronomeTiming {
    fun samplesPerPulse(bpm: Int, pulsesPerBeat: Int, sampleRate: Int = 44100): Int {
        val safeBpm = bpm.coerceIn(MetronomeConfig.MIN_BPM, MetronomeConfig.MAX_BPM)
        val safeSub = pulsesPerBeat.coerceAtLeast(1)
        return ((sampleRate * 60.0) / (safeBpm * safeSub)).roundToInt().coerceAtLeast(256)
    }

    fun calculateTapTempo(
        timestampsMs: List<Long>,
        minBpm: Int = MetronomeConfig.MIN_BPM,
        maxBpm: Int = MetronomeConfig.MAX_BPM
    ): Int? {
        if (timestampsMs.size < 2) return null
        val intervals = mutableListOf<Long>()
        for (i in 1 until timestampsMs.size) {
            val delta = timestampsMs[i] - timestampsMs[i - 1]
            if (delta in 200L..2500L) {
                intervals.add(delta)
            }
        }
        if (intervals.isEmpty()) return null
        val avgMs = intervals.average()
        val bpm = (60_000.0 / avgMs).roundToInt()
        return bpm.coerceIn(minBpm, maxBpm)
    }
}
