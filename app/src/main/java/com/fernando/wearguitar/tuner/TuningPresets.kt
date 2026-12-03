package com.fernando.wearguitar.tuner

import kotlin.math.abs
import kotlin.math.ln
import kotlin.math.pow
import kotlin.math.roundToInt

data class GuitarString(
    val number: Int,          // 6 (thickest) down to 1 (thinnest)
    val noteName: String,     // e.g. "E", "Eb", "F#"
    val octave: Int,          // e.g. 2, 3, 4
    val frequencyHz: Double,
    val shortLabel: String = noteName
)

data class GuitarTuning(
    val id: String,
    val name: String,
    val subtitle: String,
    val strings: List<GuitarString>,
    val isChromatic: Boolean = false
)

data class PitchMatch(
    val detectedHz: Double,
    val targetNoteName: String,
    val targetOctave: Int,
    val targetHz: Double,
    val centsOff: Double,
    val matchedString: GuitarString? = null
) {
    val isInTune: Boolean get() = abs(centsOff) <= IN_TUNE_THRESHOLD_CENTS

    companion object {
        const val IN_TUNE_THRESHOLD_CENTS = 5.0
    }
}

object TuningPresets {
    // Equal temperament (A4 = 440 Hz)
    private val NOTE_NAMES = arrayOf(
        "C", "C#", "D", "Eb", "E", "F", "F#", "G", "Ab", "A", "Bb", "B"
    )

    fun midiToFrequency(midi: Int): Double =
        440.0 * 2.0.pow((midi - 69) / 12.0)

    private fun s(number: Int, noteName: String, octave: Int, midi: Int, shortLabel: String = noteName): GuitarString =
        GuitarString(
            number = number,
            noteName = noteName,
            octave = octave,
            frequencyHz = midiToFrequency(midi),
            shortLabel = shortLabel
        )

    val ALL: List<GuitarTuning> = listOf(
        GuitarTuning(
            id = "standard",
            name = "Standard",
            subtitle = "E A D G B e",
            strings = listOf(
                s(6, "E", 2, 40, "E"),
                s(5, "A", 2, 45, "A"),
                s(4, "D", 3, 50, "D"),
                s(3, "G", 3, 55, "G"),
                s(2, "B", 3, 59, "B"),
                s(1, "E", 4, 64, "e")
            )
        ),
        GuitarTuning(
            id = "drop_d",
            name = "Drop D",
            subtitle = "D A D G B e",
            strings = listOf(
                s(6, "D", 2, 38, "D"),
                s(5, "A", 2, 45, "A"),
                s(4, "D", 3, 50, "D"),
                s(3, "G", 3, 55, "G"),
                s(2, "B", 3, 59, "B"),
                s(1, "E", 4, 64, "e")
            )
        ),
        GuitarTuning(
            id = "eb_standard",
            name = "Eb (Half-Step Down)",
            subtitle = "Eb Ab Db Gb Bb eb",
            strings = listOf(
                s(6, "Eb", 2, 39, "Eb"),
                s(5, "Ab", 2, 44, "Ab"),
                s(4, "Db", 3, 49, "Db"),
                s(3, "Gb", 3, 54, "Gb"),
                s(2, "Bb", 3, 58, "Bb"),
                s(1, "Eb", 4, 63, "eb")
            )
        ),
        GuitarTuning(
            id = "d_standard",
            name = "D Standard",
            subtitle = "D G C F A d",
            strings = listOf(
                s(6, "D", 2, 38, "D"),
                s(5, "G", 2, 43, "G"),
                s(4, "C", 3, 48, "C"),
                s(3, "F", 3, 53, "F"),
                s(2, "A", 3, 57, "A"),
                s(1, "D", 4, 62, "d")
            )
        ),
        GuitarTuning(
            id = "drop_c",
            name = "Drop C",
            subtitle = "C G C F A d",
            strings = listOf(
                s(6, "C", 2, 36, "C"),
                s(5, "G", 2, 43, "G"),
                s(4, "C", 3, 48, "C"),
                s(3, "F", 3, 53, "F"),
                s(2, "A", 3, 57, "A"),
                s(1, "D", 4, 62, "d")
            )
        ),
        GuitarTuning(
            id = "open_g",
            name = "Open G",
            subtitle = "D G D G B d",
            strings = listOf(
                s(6, "D", 2, 38, "D"),
                s(5, "G", 2, 43, "G"),
                s(4, "D", 3, 50, "D"),
                s(3, "G", 3, 55, "G"),
                s(2, "B", 3, 59, "B"),
                s(1, "D", 4, 62, "d")
            )
        ),
        GuitarTuning(
            id = "open_d",
            name = "Open D",
            subtitle = "D A D F# A d",
            strings = listOf(
                s(6, "D", 2, 38, "D"),
                s(5, "A", 2, 45, "A"),
                s(4, "D", 3, 50, "D"),
                s(3, "F#", 3, 54, "F#"),
                s(2, "A", 3, 57, "A"),
                s(1, "D", 4, 62, "d")
            )
        ),
        GuitarTuning(
            id = "dadgad",
            name = "DADGAD",
            subtitle = "D A D G A d",
            strings = listOf(
                s(6, "D", 2, 38, "D"),
                s(5, "A", 2, 45, "A"),
                s(4, "D", 3, 50, "D"),
                s(3, "G", 3, 55, "G"),
                s(2, "A", 3, 57, "A"),
                s(1, "D", 4, 62, "d")
            )
        ),
        GuitarTuning(
            id = "chromatic",
            name = "Chromatic",
            subtitle = "All 12 notes",
            strings = emptyList(),
            isChromatic = true
        )
    )

    fun byId(id: String): GuitarTuning = ALL.firstOrNull { it.id == id } ?: ALL.first()

    fun centsDifference(detectedHz: Double, targetHz: Double): Double =
        1200.0 * (ln(detectedHz / targetHz) / ln(2.0))

    fun match(
        frequencyHz: Double,
        tuning: GuitarTuning,
        lockedString: GuitarString? = null
    ): PitchMatch {
        if (lockedString != null) {
            return PitchMatch(
                detectedHz = frequencyHz,
                targetNoteName = lockedString.noteName,
                targetOctave = lockedString.octave,
                targetHz = lockedString.frequencyHz,
                centsOff = centsDifference(frequencyHz, lockedString.frequencyHz),
                matchedString = lockedString
            )
        }

        if (tuning.isChromatic || tuning.strings.isEmpty()) {
            val exactMidi = 69.0 + 12.0 * (ln(frequencyHz / 440.0) / ln(2.0))
            val nearestMidi = exactMidi.roundToInt()
            val noteIndex = ((nearestMidi % 12) + 12) % 12
            val octave = (nearestMidi / 12) - 1
            val targetHz = midiToFrequency(nearestMidi)
            return PitchMatch(
                detectedHz = frequencyHz,
                targetNoteName = NOTE_NAMES[noteIndex],
                targetOctave = octave,
                targetHz = targetHz,
                centsOff = centsDifference(frequencyHz, targetHz),
                matchedString = null
            )
        }

        val closest = tuning.strings.minBy { str ->
            abs(centsDifference(frequencyHz, str.frequencyHz))
        }
        return PitchMatch(
            detectedHz = frequencyHz,
            targetNoteName = closest.noteName,
            targetOctave = closest.octave,
            targetHz = closest.frequencyHz,
            centsOff = centsDifference(frequencyHz, closest.frequencyHz),
            matchedString = closest
        )
    }
}
