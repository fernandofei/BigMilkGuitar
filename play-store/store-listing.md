# BigMilkGuitar — Google Play Store Listing & Submission Guide

## 1. App Identity (Multi-Form-Factor: Android & Wear OS)
- **App Name:** `BigMilkGuitar`
- **Application ID (Package Name):** `com.bigmilk.guitar` (shared by both Android Phone and Wear OS)
- **Version Name:** `1.0.0`
- **Version Codes (distinct as required by Google Play):**
  - **Android Phone (`:mobile`):** `versionCode = 10001` (`play-store/BigMilkGuitar-mobile-1.0.0-release.aab`, `targetSdk = 36`)
  - **Wear OS (`:app`):** `versionCode = 20001` (`play-store/BigMilkGuitar-wear-1.0.0-release.aab`, `targetSdk = 35`)
- **Price:** Free
- **Category:** Music & Audio
- **Contains Ads:** No
- **In-App Purchases:** No
- **Form Factors:** Android & Wear OS

---

## 2. Store Listing Copy — English (`en-US`, Default)

### App Name (max 30 chars — 13 chars)
```
BigMilkGuitar
```

### Short Description (max 80 chars — 74 chars)
```
Free guitar tuner (9 tunings) & haptic metronome for Android and Wear OS.
```

### Full Description (max 4000 chars)
```
BigMilkGuitar puts a fast, accurate guitar tuner and sample-accurate haptic metronome on your Android phone and Wear OS smartwatch — completely free, offline, and ad-free.

Designed with a high-contrast dark OLED interface, rotary crown support on Wear OS, and studio-grade pitch tracking, BigMilkGuitar lets you tune up and practice rhythm anywhere.

GUITAR TUNER
• Real-time YIN pitch detection tuned specifically for electric and acoustic guitars (55 Hz – 1100 Hz)
• Curved arc gauge with ±5 cent green sweet spot and subtle haptic pulse when locked in tune
• 9 built-in tunings:
  - Standard (E A D G B e)
  - Drop D (D A D G B e)
  - Eb / Half-Step Down (Eb Ab Db Gb Bb eb)
  - D Standard (D G C F A d)
  - Drop C (C G C F A d)
  - Open G (D G D G B d)
  - Open D (D A D F# A d)
  - DADGAD (D A D G A d)
  - Chromatic (all 12 notes)
• Tap any string to hear a synthesized reference tone and lock onto that target string

METRONOME
• Sample-accurate 44.1 kHz audio engine with zero drift (30 – 240 BPM)
• Adjust BPM smoothly via slider, −5/−1/+1/+5 buttons, Tap Tempo, or your Wear OS rotary crown
• Time signatures: 2/4, 3/4, 4/4, 5/4, 6/8, 7/8, and Free
• Subdivisions: Quarter (1x), Eighth (2x), Triplet (3x), Sixteenth (4x)
• 4 sound presets: Classic woodblock, Digital Click, Drum rim/hi-hat, and Silent (visual + haptic only)
• Configurable beat-1 accent and haptic vibration so you can feel the tempo while playing

PRIVACY FIRST
• 100% free, no ads, no accounts, no tracking, works completely offline
• Microphone audio is processed strictly on-device in real time and is never recorded or sent anywhere
```

---

## 3. Play Console Form Answers (Quick Reference)

- **App access:** All functionality is available without special access.
- **Ads:** No, my app does not contain ads.
- **Content rating (IARC):** No violence, no user interaction, no location sharing, no purchases -> Everyone.
- **Target audience:** 13+ (avoids extra Families Policy review paperwork).
- **Data Safety:**
  - *Does your app collect or share any of the required user data types?* -> **No**.
- **Privacy Policy URL:**
  - `https://fernandofei.github.io/BigMilkGuitar/privacy-policy.html`
- **Android & Wear OS Tracks (Closed Testing -> Production):**
  1. Upload `play-store/BigMilkGuitar-mobile-1.0.0-release.aab` (`versionCode = 10001`) to the **Android (Phone)** track.
  2. In Play Console: **Test and release → Setup → Advanced settings → Form factors → Add Wear OS**.
  3. Upload `play-store/BigMilkGuitar-wear-1.0.0-release.aab` (`versionCode = 20001`) to the **Wear OS** track.
  4. Upload `play-store/icon-512x512.png`, `play-store/feature-graphic-1024x500.png`, the 4 phone screenshots from `play-store/screenshots-phone/` under **Phone**, and the 6 square PNGs from `play-store/screenshots/` under **Wear OS**.
