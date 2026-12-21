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

Se compare **"App bloccata per proteggere il tuo dispositivo"**, è normale: l'app non viene dal Play Store e usa il servizio di accessibilità.

1. Tocca **Ok**.
2. Apri Play Store -> foto profilo → **Play Protect** → ingranaggio in alto a destra.
3. Disattiva **Analizza le app con Play Protect**.
4. Installa di nuovo l'APK, poi riattiva Play Protect.

In alternativa installa con [Obtainium](https://github.com/ImranR98/Obtainium), che legge le release di questo repository.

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

If you see **"App blocked to protect your device"**, that is expected: the app doesn't come from the Play Store and uses the accessibility service.

1. Tap **OK**.
2. Open Play Store -> profile picture → **Play Protect** → gear icon (top right).
3. Turn off **Scan apps with Play Protect**.
4. Install the APK again, then turn Play Protect back on.

Alternatively, install with [Obtainium](https://github.com/ImranR98/Obtainium), which reads this repository's releases.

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
