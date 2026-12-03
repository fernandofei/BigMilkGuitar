package com.fernando.wearguitar

import com.fernando.wearguitar.metronome.MetronomeTiming
import com.fernando.wearguitar.tuner.TuningPresets
import com.fernando.wearguitar.tuner.YinPitchDetector
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.sin

class TunerAndMetronomeTest {

    private val sampleRate = 44100
    private val detector = YinPitchDetector(sampleRate = sampleRate)

    private fun synthesizeGuitarWave(freqHz: Double, numSamples: Int = 4096): FloatArray {
        return FloatArray(numSamples) { i ->
            val t = i.toDouble() / sampleRate
            // Fundamental + 2nd & 3rd guitar-like harmonics
            (0.60 * sin(2.0 * PI * freqHz * t) +
                0.28 * sin(2.0 * PI * 2.0 * freqHz * t) +
                0.12 * sin(2.0 * PI * 3.0 * freqHz * t)).toFloat()
        }
    }

    @Test
    fun yinDetectsAllStandardGuitarStringsAccurately() {
        val standard = TuningPresets.byId("standard")
        for (string in standard.strings) {
            val samples = synthesizeGuitarWave(string.frequencyHz)
            val result = detector.detect(samples)
            assertNotNull("Expected pitch for ${string.noteName}${string.octave}", result)

            val centsError = abs(TuningPresets.centsDifference(result!!.frequencyHz, string.frequencyHz))
            assertTrue(
                "Expected < 3 cents error for ${string.noteName}${string.octave}, got $centsError cents (detected ${result.frequencyHz} vs ${string.frequencyHz})",
                centsError < 3.0
            )

            val match = TuningPresets.match(result.frequencyHz, standard)
            assertEquals(string.number, match.matchedString?.number)
            assertTrue("Expected in-tune match for ${string.noteName}", match.isInTune)
        }
    }

    @Test
    fun yinDetectsLowDropCAndFlatSharpCents() {
        val dropC = TuningPresets.byId("drop_c")
        val lowC = dropC.strings.first() // C2 (~65.41 Hz)
        // Simulate 15 cents flat
        val flatFreq = lowC.frequencyHz * 2.0.pow(-15.0 / 1200.0)
        val result = detector.detect(synthesizeGuitarWave(flatFreq))
        assertNotNull(result)

        val match = TuningPresets.match(result!!.frequencyHz, dropC)
        assertEquals("C", match.targetNoteName)
        assertEquals(2, match.targetOctave)
        assertFalse(match.isInTune)
        assertEquals(-15.0, match.centsOff, 2.5)
    }

    @Test
    fun yinIgnoresSilence() {
        val silence = FloatArray(4096) { 0f }
        assertNull(detector.detect(silence))
    }

    @Test
    fun chromaticModeMatchesConcertA4() {
        val chromatic = TuningPresets.byId("chromatic")
        val match = TuningPresets.match(440.0, chromatic)
        assertEquals("A", match.targetNoteName)
        assertEquals(4, match.targetOctave)
        assertEquals(0.0, match.centsOff, 0.01)
        assertNull(match.matchedString)
    }

    @Test
    fun metronomeTimingAndTapTempoAreExact() {
        // 120 BPM quarter notes at 44100 Hz = 22050 samples per beat
        assertEquals(22050, MetronomeTiming.samplesPerPulse(bpm = 120, pulsesPerBeat = 1, sampleRate = 44100))
        // 120 BPM eighth notes = 11025 samples per pulse
        assertEquals(11025, MetronomeTiming.samplesPerPulse(bpm = 120, pulsesPerBeat = 2, sampleRate = 44100))
        // Tap tempo every 500ms = 120 BPM
        assertEquals(120, MetronomeTiming.calculateTapTempo(listOf(1000L, 1500L, 2000L, 2500L)))
        // Single tap returns null
        assertNull(MetronomeTiming.calculateTapTempo(listOf(1000L)))
    }
}
