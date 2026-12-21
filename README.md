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

Se la voce è in grigio o compare **"All'app è stato negato l'accesso"** (impostazione con restrizioni, normale per le app installate da fuori dal Play Store):

1. Tocca **Chiudi**.
2. Vai in Impostazioni → **App** → **Skip Ads YT** → **⋮** (in alto a destra) → **Consenti impostazioni con restrizioni**, e conferma con PIN o impronta.
3. Torna in Accessibilità e attiva **Skip Ads YT**.

### Se Play Protect blocca l'installazione

Se compare **"App bloccata per proteggere il tuo dispositivo"**, spegni Play Protect per il tempo dell'installazione:

1. Apri **Play Store** → tocca la tua foto profilo → **Play Protect**, poi l'ingranaggio in alto a destra.

<p align="center"><img src="docs/playprotect_1.png" alt="Play Protect" width="260"></p>

2. Spegni **Analizza le app con Play Protect**.

<p align="center"><img src="docs/playprotect_it_2.png" alt="Interruttore Play Protect" width="260"></p>

3. Installa l'APK, poi riaccendi l'interruttore.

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

If the entry is greyed out or you see an "access denied" message (a restricted setting, normal for apps installed from outside the Play Store):

1. Tap **Close**.
2. Go to Settings → **Apps** → **Skip Ads YT** → **⋮** (top right) → **Allow restricted settings**, and confirm with your PIN or fingerprint.
3. Go back to Accessibility and turn on **Skip Ads YT**.

### If Play Protect blocks the install

If you see **"App blocked to protect your device"**, turn Play Protect off while you install:

1. Open **Play Store** → tap your profile picture → **Play Protect**, then the gear icon (top right).

<p align="center"><img src="docs/playprotect_1.png" alt="Play Protect" width="260"></p>

2. Turn off **Scan apps with Play Protect**.

<p align="center"><img src="docs/playprotect_en_2.png" alt="Play Protect switch" width="260"></p>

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

## Play Protect: other languages / altri idiomas

<details><summary>Español</summary>

Si aparece **«Aplicación bloqueada para proteger tu dispositivo»**, desactiva Play Protect mientras instalas:

1. Abre **Play Store** → toca tu foto de perfil → **Play Protect** y pulsa el engranaje (arriba a la derecha).

<p align="center"><img src="docs/playprotect_1.png" alt="Play Protect" width="260"></p>

2. Desactiva **Analizar aplicaciones con Play Protect**.

<p align="center"><img src="docs/playprotect_es_2.png" alt="Ajustes de Play Protect" width="260"></p>

3. Instala el APK y vuelve a activar el interruptor.

---

Si la opción aparece en gris o ves un aviso de acceso denegado (ajuste restringido, normal en apps instaladas fuera de Play Store): Ajustes → **Aplicaciones** → **Skip Ads YT** → **⋮** (arriba a la derecha) → **Permitir ajustes restringidos**, confirma con tu PIN o huella y activa **Skip Ads YT** en Accesibilidad.

</details>

<details><summary>Français</summary>

Si vous voyez **« Application bloquée pour protéger votre appareil »**, désactivez Play Protect le temps de l'installation :

1. Ouvrez **Play Store** → touchez votre photo de profil → **Play Protect**, puis l'engrenage (en haut à droite).

<p align="center"><img src="docs/playprotect_1.png" alt="Play Protect" width="260"></p>

2. Désactivez **Analyser les applications avec Play Protect**.

<p align="center"><img src="docs/playprotect_en_2.png" alt="Play Protect settings" width="260"></p>

3. Installez l'APK, puis réactivez l'interrupteur.

*(Capture en anglais : l'option s'appelle « Scan apps with Play Protect ».)*

---

Si l'option est grisée ou si un message d'accès refusé s'affiche (paramètre restreint, normal pour une app installée hors du Play Store) : Paramètres → **Applications** → **Skip Ads YT** → **⋮** (en haut à droite) → **Autoriser les paramètres restreints**, confirmez avec votre code ou empreinte, puis activez **Skip Ads YT** dans Accessibilité.

</details>

<details><summary>Deutsch</summary>

Wenn **„App zum Schutz deines Geräts blockiert“** erscheint, schalte Play Protect für die Installation aus:

1. Öffne den **Play Store** → tippe auf dein Profilbild → **Play Protect**, dann auf das Zahnrad (oben rechts).

<p align="center"><img src="docs/playprotect_1.png" alt="Play Protect" width="260"></p>

2. Deaktiviere **Apps mit Play Protect scannen**.

<p align="center"><img src="docs/playprotect_de_2.png" alt="Play Protect-Einstellungen" width="260"></p>

3. Installiere die APK und aktiviere den Schalter danach wieder.

---

Wenn der Eintrag ausgegraut ist oder eine Meldung "Zugriff verweigert" erscheint (eingeschränkte Einstellung, normal bei Apps außerhalb des Play Store): Einstellungen → **Apps** → **Skip Ads YT** → **⋮** (oben rechts) → **Eingeschränkte Einstellungen zulassen**, mit PIN oder Fingerabdruck bestätigen und dann **Skip Ads YT** in den Bedienungshilfen aktivieren.

</details>

<details><summary>Português</summary>

Se aparecer **"App bloqueado para proteger seu dispositivo"**, desative o Play Protect durante a instalação:

1. Abra a **Play Store** → toque na foto do perfil → **Play Protect** e depois na engrenagem (canto superior direito).

<p align="center"><img src="docs/playprotect_1.png" alt="Play Protect" width="260"></p>

2. Desative **Verificar apps com o Play Protect**.

<p align="center"><img src="docs/playprotect_pt_2.png" alt="Configurações do Play Protect" width="260"></p>

3. Instale o APK e reative o interruptor.

---

Se a opção estiver acinzentada ou aparecer um aviso de acesso negado (configuração restrita, normal em apps instalados fora da Play Store): Configurações → **Apps** → **Skip Ads YT** → **⋮** (canto superior direito) → **Permitir configurações restritas**, confirme com PIN ou digital e ative **Skip Ads YT** em Acessibilidade.

</details>
## License
[MIT](LICENSE)
