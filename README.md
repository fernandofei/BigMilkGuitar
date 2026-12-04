<p align="center">
  <img src="play-store/feature-graphic-1024x500.png" alt="BigMilkGuitar — Guitar Tuner & Metronome for Android & Wear OS" width="820" />
</p>

<h1 align="center">BigMilkGuitar</h1>

<p align="center">
  <strong>Guitar Tuner &amp; Haptic Metronome for Android Phones &amp; Wear OS Watches</strong><br/>
  100% Free · Open Source · No Ads · 100% Offline
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-8.0%2B%20(API%2026%2B)-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android" />
  <img src="https://img.shields.io/badge/Wear%20OS-3.0%2B%20(API%2030%2B)-2EE57D?style=flat-square&logo=wearos&logoColor=white" alt="Wear OS" />
  <img src="https://img.shields.io/badge/Version-1.0.0-D91E3A?style=flat-square" alt="Version 1.0.0" />
  <img src="https://img.shields.io/badge/License-MIT-blue?style=flat-square" alt="MIT License" />
</p>

---

**BigMilkGuitar** is a free, lightweight, open-source guitar tuner and sample-accurate haptic metronome built with Kotlin & Jetpack Compose for both **Android Phones** (Material 3, ~1.5 MB) and **Wear OS Smartwatches** (Compose for Wear OS, ~2.5 MB), sharing a single pure-Kotlin DSP engine (`:shared`).

## Android Phone Screenshots

| Tuner | 9 Tunings | Metronome | About |
| :---: | :---: | :---: | :---: |
| <img src="play-store/screenshots-phone/01-phone-tuner.png" width="175" /> | <img src="play-store/screenshots-phone/02-phone-tunings.png" width="175" /> | <img src="play-store/screenshots-phone/03-phone-metronome.png" width="175" /> | <img src="play-store/screenshots-phone/04-phone-about.png" width="175" /> |

## Wear OS Watch Screenshots

| Home | Tuner | Tunings |
| :---: | :---: | :---: |
| <img src="play-store/screenshots/01-home.png" width="175" /> | <img src="play-store/screenshots/02-tuner.png" width="175" /> | <img src="play-store/screenshots/03-tunings.png" width="175" /> |

| Metronome | Options | About |
| :---: | :---: | :---: |
| <img src="play-store/screenshots/04-metronome.png" width="175" /> | <img src="play-store/screenshots/05-metronome-options.png" width="175" /> | <img src="play-store/screenshots/06-about.png" width="175" /> |

---

## Features

### Guitar Tuner
- **YIN Pitch Detection Engine (`44.1 kHz`, 55 Hz – 1100 Hz):** Fast, stable fundamental frequency detection tailored for electric and acoustic guitars with median filtering and needle smoothing.
- **Curved Arc Gauge:** Smooth `-50¢` to `+50¢` visual gauge with a glowing emerald-green `±5¢` sweet spot and haptic pulse when locked in tune.
- **9 Built-in Tunings:** Standard (`E A D G B e`), Drop D, Eb / Half-Step Down, D Standard, Drop C, Open G, Open D, DADGAD, and Chromatic.
- **Reference Tone + String Lock:** Tap any string to hear a synthesized guitar reference tone and lock onto that target string.

### Metronome
- **Sample-Accurate PCM Audio Engine (`44.1 kHz`):** Streams audio directly via `AudioTrack` for zero drift from **30 to 240 BPM**.
- **Flexible Controls:** BPM slider, `−5/−1/+1/+5`, **Tap Tempo**, plus Pixel Watch **rotary crown** BPM control on Wear OS.
- **Time Signatures:** `2/4`, `3/4`, `4/4`, `5/4`, `6/8`, `7/8`, and `Free`.
- **Subdivisions:** Quarter (`1x`), Eighth (`2x`), Triplet (`3x`), and Sixteenth (`4x`).
- **4 Sound Presets:** `Classic` (woodblock), `Click`, `Drum` (rimshot / hi-hat), and `Silent` (visual + haptic only).
- **Beat-1 Accent & Haptic Pulse:** Feel the tempo while playing.

---

## How to Install (Free)

Download the signed APK for your device from **[Releases](https://github.com/fernandofei/BigMilkGuitar/releases/latest)**:

### Android Phone (`BigMilkGuitar-phone-v1.0.0.apk`)
1. Download **`BigMilkGuitar-phone-v1.0.0.apk`** on your Android phone from **[Releases](https://github.com/fernandofei/BigMilkGuitar/releases/latest)**.
2. Tap the APK to install (allow "Install unknown apps" for your browser/files app if prompted).

### Wear OS Watch (`BigMilkGuitar-wear-v1.0.0.apk`)
- **From your Android Phone (No PC):** Download `BigMilkGuitar-wear-v1.0.0.apk`, enable **Wireless debugging** on your watch, and send it with **Wear Installer 2** or **Bugjaeger**.
- **From Mac / Linux / Windows (ADB Wi-Fi):**
  ```bash
  adb pair <WATCH_IP>:<PAIR_PORT> <6_DIGIT_CODE>
  adb connect <WATCH_IP>:<CONNECT_PORT>
  adb -s <WATCH_IP>:<CONNECT_PORT> install -r BigMilkGuitar-wear-v1.0.0.apk
  ```

---

## Project Structure & Build

- `:shared` — Shared YIN pitch detector, tuning presets, tone generator, sample-accurate metronome engine, ViewModel, and unit tests.
- `:mobile` — Android Phone app (Material 3 Compose, `com.bigmilk.guitar`, `versionCode = 10001`).
- `:app` — Wear OS Watch app (Compose for Wear OS, `com.bigmilk.guitar`, `versionCode = 20001`).

```bash
# Run shared unit tests
./gradlew :shared:testDebugUnitTest

# Build Phone + Wear OS debug APKs
./gradlew :mobile:assembleDebug :app:assembleDebug
```

---

## Privacy

BigMilkGuitar works **100% offline** with zero ads, zero analytics, and zero data collection. Microphone audio (`RECORD_AUDIO`) is analyzed exclusively on-device in real time and is never recorded or transmitted. See the [Privacy Policy](https://fernandofei.github.io/BigMilkGuitar/privacy-policy.html).

## Author & License

Created by **Fernando Morgado Leitao**.  
Released under the [MIT License](LICENSE).
