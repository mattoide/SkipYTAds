# SkipYTAds

[Italiano](#italiano) · [English](#english)

---

## Italiano

App Android che salta in automatico gli annunci **saltabili** nell'app YouTube e **silenzia** quelli non saltabili. Non richiede root e non modifica YouTube.

<p align="center"><img src="docs/screenshot_it.png" alt="Schermata di Skip Ads YT" width="300"></p>

### Come funziona
Usa un servizio di accessibilità limitato al pacchetto `com.google.android.youtube`. Quando compare il pulsante "Salta annuncio" lo preme; quando rileva un annuncio senza pulsante silenzia l'audio e lo riattiva alla fine.

### Installazione
1. Scarica `SkipYTAds-1.0.apk` dalla pagina [Releases](../../releases).
2. Aprilo e consenti l'installazione da fonti sconosciute.
3. Apri **Skip Ads YT** e tocca il pulsante per andare in Accessibilità.
4. Attiva **Skip Ads YT** e conferma.

Se la voce è in grigio: Impostazioni → App → Skip Ads YT → ⋮ → *Consenti impostazioni limitate*, poi riprova.

### Se Play Protect blocca l'installazione

Se compare **"App bloccata per proteggere il tuo dispositivo"**, spegni Play Protect per il tempo dell'installazione:

1. Apri **Play Store** → tocca la tua foto profilo → **Play Protect**, poi l'ingranaggio in alto a destra.

<p align="center"><img src="docs/playprotect_1.png" alt="Play Protect" width="260"></p>

2. Spegni **Analizza le app con Play Protect**.

<p align="center"><img src="docs/playprotect_2.png" alt="Interruttore Play Protect" width="260"></p>

3. Installa l'APK, poi riaccendi l'interruttore.

*(Gli screenshot sono in inglese: la voce si chiama "Scan apps with Play Protect".)*

### Privacy
- Nessuna connessione a internet: l'app non ha il permesso `INTERNET`.
- Nessun dato raccolto, salvato o inviato.
- Il servizio di accessibilità legge lo schermo solo nell'app YouTube, per cercare il pulsante di salto e l'indicatore di annuncio.
- Il codice è qui sotto: controllalo tu stesso.

### Limiti
- Gli annunci non saltabili non si possono saltare, solo silenziare.
- Se YouTube cambia l'interfaccia, il riconoscimento può smettere di funzionare.
- Android 7.0 o superiore. Non esiste una versione per iPhone.

### Avvertenza
Saltare o silenziare gli annunci va contro i Termini di servizio di YouTube. L'uso è a tua responsabilità. Il progetto non è affiliato a Google o YouTube. Per supportare i creator esiste YouTube Premium.

### Compilare da sorgente
Servono Android Studio (o JDK 17+ e Gradle) e l'SDK Android 35.

```
gradle assembleDebug
```

L'APK compare in `app/build/outputs/apk/debug/`.

---

## English

Android app that automatically skips **skippable** ads in the YouTube app and **mutes** the ones that can't be skipped. No root needed, YouTube is not modified.

<p align="center"><img src="docs/screenshot_en.png" alt="Skip Ads YT screenshot" width="300"></p>

### How it works
It uses an accessibility service limited to the `com.google.android.youtube` package. When the "Skip ad" button appears it taps it; when it detects an ad without that button it mutes the audio and restores it afterwards.

### Install
1. Download `SkipYTAds-1.0.apk` from the [Releases](../../releases) page.
2. Open it and allow installs from unknown sources.
3. Open **Skip Ads YT** and tap the button to go to Accessibility.
4. Turn on **Skip Ads YT** and confirm.

If it is greyed out: Settings → Apps → Skip Ads YT → ⋮ → *Allow restricted settings*, then try again.

### If Play Protect blocks the install

If you see **"App blocked to protect your device"**, turn Play Protect off while you install:

1. Open **Play Store** → tap your profile picture → **Play Protect**, then the gear icon (top right).

<p align="center"><img src="docs/playprotect_1.png" alt="Play Protect" width="260"></p>

2. Turn off **Scan apps with Play Protect**.

<p align="center"><img src="docs/playprotect_2.png" alt="Play Protect switch" width="260"></p>

3. Install the APK, then turn the switch back on.

### Privacy
- No internet access: the app does not request the `INTERNET` permission.
- No data is collected, stored or sent.
- The accessibility service only reads the screen inside the YouTube app, to find the skip button and the ad indicator.
- The source is right here: audit it yourself.

### Limits
- Non-skippable ads can only be muted, not skipped.
- If YouTube changes its interface, detection may stop working.
- Android 7.0+. There is no iPhone version.

### Disclaimer
Skipping or muting ads goes against YouTube's Terms of Service. Use it at your own risk. This project is not affiliated with Google or YouTube. YouTube Premium is the official way to support creators.

### Build from source
Requires Android Studio (or JDK 17+ and Gradle) and the Android 35 SDK.

```
gradle assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/`.

## License
[MIT](LICENSE)
