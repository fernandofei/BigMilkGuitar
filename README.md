<p align="center">
  <img src="play-store/feature-graphic-1024x500.png" alt="BigMilkGuitar — Guitar Tuner & Metronome for Wear OS" width="820" />
</p>

<h1 align="center">BigMilkGuitar</h1>

<p align="center">
  <strong>Standalone Guitar Tuner &amp; Haptic Metronome for Wear OS</strong><br/>
  100% Free · Open Source · No Ads · 100% Offline
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Wear%20OS-3.0%2B%20(API%2030%2B)-2EE57D?style=flat-square&logo=wearos&logoColor=white" alt="Wear OS" />
  <img src="https://img.shields.io/badge/Version-1.0.0-D91E3A?style=flat-square" alt="Version 1.0.0" />
  <img src="https://img.shields.io/badge/License-MIT-blue?style=flat-square" alt="MIT License" />
  <img src="https://img.shields.io/badge/Offline-100%25%20Private-16161B?style=flat-square" alt="Offline" />
</p>

---

**BigMilkGuitar** is a free, lightweight (~2.5 MB), standalone Wear OS smartwatch app built with Kotlin and Jetpack Compose for Wear OS. Designed for round OLED displays like the **Google Pixel Watch**, it gives you an accurate guitar tuner and a sample-accurate haptic metronome right on your wrist — no phone required.

## Screenshots

| Home | Tuner | Tunings |
| :---: | :---: | :---: |
| <img src="play-store/screenshots/01-home.png" width="180" /> | <img src="play-store/screenshots/02-tuner.png" width="180" /> | <img src="play-store/screenshots/03-tunings.png" width="180" /> |

| Metronome | Options | About |
| :---: | :---: | :---: |
| <img src="play-store/screenshots/04-metronome.png" width="180" /> | <img src="play-store/screenshots/05-metronome-options.png" width="180" /> | <img src="play-store/screenshots/06-about.png" width="180" /> |

---

## Features

### Guitar Tuner
- **YIN Pitch Detection Engine (`44.1 kHz`, 55 Hz – 1100 Hz):** Fast, stable fundamental frequency detection tailored for electric and acoustic guitars with median filtering and needle smoothing.
- **Curved Bezel Arc Gauge:** Hugs the circular watch face (`-50¢` to `+50¢`) with a glowing emerald-green `±5¢` sweet spot and a subtle haptic pulse when locked in tune.
- **9 Built-in Tunings:**
  - **Standard** (`E A D G B e`)
  - **Drop D** (`D A D G B e`)
  - **Eb / Half-Step Down** (`Eb Ab Db Gb Bb eb`)
  - **D Standard** (`D G C F A d`)
  - **Drop C** (`C G C F A d`)
  - **Open G** (`D G D G B d`)
  - **Open D** (`D A D F# A d`)
  - **DADGAD** (`D A D G A d`)
  - **Chromatic** (all 12 notes)
- **Reference Tone + String Lock:** Tap any string button to hear a synthesized guitar reference tone on the watch speaker and lock onto that target string (tap `Auto ×` to return to auto-detection).

### Metronome
- **Sample-Accurate PCM Audio Engine (`44.1 kHz`):** Streams audio frames directly via `AudioTrack` for zero drift from **30 to 240 BPM**.
- **Pixel Watch Rotary Crown Control:** Turn the crown to dial BPM smoothly, or use `−` / `+` and **Tap Tempo (`TAP`)**.
- **Time Signatures:** `2/4`, `3/4`, `4/4`, `5/4`, `6/8`, `7/8`, and `Free`.
- **Subdivisions:** Quarter (`1x`), Eighth (`2x`), Triplet (`3x`), and Sixteenth (`4x`).
- **4 Sound Presets:** `Classic` (woodblock), `Click`, `Drum` (rimshot / hi-hat), and `Silent` (visual + wrist vibration only).
- **Beat-1 Accent & Wrist Haptics:** Feel the tempo right on your wrist while playing.

---

## How to Install (Free)

Download the latest signed APK (`BigMilkGuitar-v1.0.0.apk`) from the **[Releases](https://github.com/fernandofei/BigMilkGuitar/releases/latest)** tab, then install it on your Wear OS watch using either method:

### Option 1: From your Android Phone (No Computer Needed)
1. Download `BigMilkGuitar-v1.0.0.apk` on your phone from **[Releases](https://github.com/fernandofei/BigMilkGuitar/releases/latest)**.
2. On your watch, enable **Developer Options**:
   - Go to **Settings → System → About → Versions** and tap **Build number** 7 times.
   - Go to **Settings → Developer options** and turn on **ADB debugging** and **Wireless debugging**.
3. Use a free Wear OS sideload app on your phone (such as **Wear Installer 2** or **Bugjaeger**) to send the APK over Wi-Fi to your watch.

### Option 2: From Mac / Linux / Windows (ADB Wi-Fi)
Make sure your watch and computer are on the same Wi-Fi network, enable **Wireless debugging** on the watch, and run:

```bash
# 1. Pair once (Settings -> Developer options -> Wireless debugging -> Pair new device)
adb pair <WATCH_IP>:<PAIR_PORT> <6_DIGIT_CODE>

# 2. Connect (use IP:PORT shown on the Wireless debugging screen)
adb connect <WATCH_IP>:<CONNECT_PORT>

# 3. Install BigMilkGuitar
adb -s <WATCH_IP>:<CONNECT_PORT> install -r BigMilkGuitar-v1.0.0.apk
```

---

## Build from Source

Requirements: JDK 17 or 21 and Android SDK (API 36).

```bash
# Run unit tests (YIN pitch accuracy, tunings, metronome timing)
./gradlew testDebugUnitTest

# Build debug APK
./gradlew assembleDebug
```

---

## Privacy

BigMilkGuitar works **100% offline** with zero ads, zero analytics, and zero data collection. Microphone audio (`RECORD_AUDIO`) is analyzed exclusively on-device in real time and is never recorded or transmitted. See the full [Privacy Policy](docs/privacy-policy.html).

## Author & License

Created by **Fernando Morgado Leitao**.  
Released under the [MIT License](LICENSE).
