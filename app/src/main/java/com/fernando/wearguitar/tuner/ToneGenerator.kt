package com.fernando.wearguitar.tuner

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * Synthesizes a warm guitar-like plucked reference tone on the watch speaker
 * so the user can also tune by ear or confirm target string pitch.
 */
class ToneGenerator {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var playJob: Job? = null

    fun playNote(frequencyHz: Double, durationMs: Int = 1400) {
        playJob?.cancel()
        playJob = scope.launch {
            val sampleRate = 44100
            val numSamples = (sampleRate * durationMs) / 1000
            val pcm = ShortArray(numSamples)

            val twoPiF = 2.0 * PI * frequencyHz
            val attackSamples = (sampleRate * 0.012).toInt().coerceAtLeast(1)

            for (i in 0 until numSamples) {
                val t = i.toDouble() / sampleRate
                val attack = if (i < attackSamples) i.toDouble() / attackSamples else 1.0
                val decay = exp(-2.2 * t)
                val envelope = attack * decay

                // Fundamental + warm guitar harmonics (2nd, 3rd, 4th)
                val wave = 0.62 * sin(twoPiF * t) +
                    0.24 * sin(2.0 * twoPiF * t) * exp(-1.2 * t) +
                    0.10 * sin(3.0 * twoPiF * t) * exp(-2.4 * t) +
                    0.04 * sin(4.0 * twoPiF * t) * exp(-3.5 * t)

                val sample = (wave * envelope * 0.72 * Short.MAX_VALUE)
                    .toInt()
                    .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                pcm[i] = sample.toShort()
            }

            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(pcm.size * 2)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()

            try {
                track.write(pcm, 0, pcm.size)
                track.play()
                val startMs = System.currentTimeMillis()
                while (isActive && System.currentTimeMillis() - startMs < durationMs + 50) {
                    kotlinx.coroutines.delay(40)
                }
            } finally {
                runCatching {
                    if (track.playState == AudioTrack.PLAYSTATE_PLAYING) {
                        track.stop()
                    }
                    track.release()
                }
            }
        }
    }

    fun stop() {
        playJob?.cancel()
        playJob = null
    }
}
