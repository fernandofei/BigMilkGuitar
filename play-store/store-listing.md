# BigMilkGuitar — Google Play Store Listing & Submission Guide

## 1. App Identity (Multi-Form-Factor: Android Phone + Wear OS)
- **App Name:** `BigMilkGuitar`
- **Application ID (Package Name):** `com.bigmilk.guitar` (shared by BOTH Phone & Wear OS!)
- **Version Name:** `1.0.0`
- **Version Codes (distinct as required by Google Play):**
  - **Android Phone (`:mobile`):** `versionCode = 10001` (`play-store/BigMilkGuitar-mobile-1.0.0-release.aab`, `targetSdk = 36`)
  - **Wear OS (`:app`):** `versionCode = 20001` (`play-store/BigMilkGuitar-wear-1.0.0-release.aab`, `targetSdk = 35`)
- **Price:** Free
- **Category:** Music & Audio
- **Contains Ads:** No
- **In-App Purchases:** No
- **Form Factors:** Android Phone + Wear OS (Standalone)

---

## 2. Store Listing Copy — English (`en-US`, Default)

### App Name (max 30 chars — 13 chars)
```
BigMilkGuitar
```

### Short Description (max 80 chars — 74 chars)
```
Standalone Wear OS guitar tuner with 9 tunings and haptic watch metronome.
```

### Full Description (max 4000 chars)
```
BigMilkGuitar puts a fast, accurate guitar tuner and sample-accurate metronome right on your Wear OS smartwatch — no phone required.

Designed for round OLED watch displays with rotary crown control and wrist haptics, BigMilkGuitar lets you tune up and practice rhythm anywhere.

GUITAR TUNER
• Real-time YIN pitch detection tuned specifically for electric and acoustic guitars (55 Hz – 1100 Hz)
• Curved bezel arc gauge with ±5 cent sweet spot and gentle haptic pulse when locked in tune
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
• Tap any string to hear a synthesized reference tone on your watch speaker and lock onto that target string

METRONOME
• Sample-accurate 44.1 kHz audio engine with zero drift (30 – 240 BPM)
• Adjust BPM smoothly using your watch's rotary crown, −/+ buttons, or Tap Tempo
• Time signatures: 2/4, 3/4, 4/4, 5/4, 6/8, 7/8, and Free
• Subdivisions: Quarter (1x), Eighth (2x), Triplet (3x), Sixteenth (4x)
• 4 sound presets: Classic woodblock, Digital Click, Drum rim/hi-hat, and Silent (visual + wrist haptic only)
• Configurable beat-1 accent and wrist vibration so you can feel the tempo while playing

PRIVACY FIRST
• 100% free, no ads, no accounts, no tracking, works completely offline
• Microphone audio is processed strictly on-device in real time and is never recorded or sent anywhere
```

---

## 3. Store Listing Copy — Português (`pt-BR`, Opcional)

### Nome do app
```
BigMilkGuitar
```

### Descrição curta (76 chars)
```
Afinador de guitarra (9 afinações) e metrônomo com vibração para Wear OS.
```

### Descrição completa
```
O BigMilkGuitar coloca um afinador de guitarra preciso e um metrônomo completo direto no seu relógio Wear OS — 100% independente, sem precisar do celular.

Projetado para telas redondas OLED com suporte à coroa giratória e vibração no pulso.

AFINADOR DE GUITARRA
• Detecção de afinação em tempo real (algoritmo YIN, 55 Hz – 1100 Hz)
• Indicador curvo na borda circular com zona central verde (±5 cents) e pulso háptico ao afinar
• 9 afinações disponíveis: Standard, Drop D, Eb (½ tom abaixo), D Standard, Drop C, Open G, Open D, DADGAD e Cromático
• Toque em qualquer corda para ouvir o tom de referência e travar o alvo naquela corda

METRÔNOMO
• Motor de áudio preciso (30 a 240 BPM) sem variação de tempo
• Ajuste de BPM pela coroa giratória do relógio, botões −/+ ou Tap Tempo
• Compassos: 2/4, 3/4, 4/4, 5/4, 6/8, 7/8 e Livre
• Subdivisões: Semínima (1x), Colcheia (2x), Tercina (3x) e Semicolcheia (4x)
• 4 sons: Clássico, Click, Bateria e Silencioso (apenas visual + vibração)
• Acento no 1º tempo e vibração no pulso configuráveis

PRIVACIDADE
• Gratuito, sem anúncios, sem rastreamento e 100% offline
• O áudio do microfone é analisado apenas localmente em tempo real e nunca é gravado ou enviado
```

---

## 4. Play Console Form Answers (Quick Reference)

- **App access:** All functionality is available without special access.
- **Ads:** No, my app does not contain ads.
- **Content rating (IARC):** No violence, no user interaction, no location sharing, no purchases -> Everyone / Livre.
- **Target audience:** 13+ (or All Ages; choosing 13+ avoids extra Families Policy review paperwork).
- **Data Safety:**
  - *Does your app collect or share any of the required user data types?* -> **No**.
- **Privacy Policy URL:**
  1. Push this repo to GitHub.
  2. Go to **GitHub Repo → Settings → Pages → Deploy from branch (`main`, `/docs`)**.
  3. Paste `https://<seu-usuario>.github.io/<nome-do-repo>/privacy-policy.html` into Play Console.
- **Android Phone + Wear OS Tracks (Closed Testing -> Production):**
  1. Upload `play-store/BigMilkGuitar-mobile-1.0.0-release.aab` (`versionCode = 10001`) to the **Android (Phone)** Closed Testing track (any friend/family with an Android phone can join as one of the 12 testers!).
  2. In Play Console: **Test and release → Setup → Advanced settings → Form factors → Add Wear OS**.
  3. Upload `play-store/BigMilkGuitar-wear-1.0.0-release.aab` (`versionCode = 20001`) to the **Wear OS** Closed Testing track.
  4. Upload `play-store/icon-512x512.png`, `play-store/feature-graphic-1024x500.png`, the 4 phone screenshots from `play-store/screenshots-phone/` under **Phone**, and the 6 square PNGs from `play-store/screenshots/` under **Wear OS**.
