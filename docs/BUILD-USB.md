# MG4Link USB 2.3.1-usb.2 (2256)

Variante di prova del fork andneg7/MG4Link, basata su 1f819f0e86f44772beb53facf612b052b78822c7. Mantiene package ID, integrazione AllGo/Atlas, gestione USB/AOA e HFP/A2DP. Nessun avvio automatico da Bluetooth ACL, handshake wireless, hotspot per Android Auto o sessione AAP TCP. Eventuali vecchie richieste di riconnessione provano solo USB. L’opzione Internet Wi-Fi della vettura durante una sessione USB resta separata. Il canale OTA ufficiale non viene interrogato dalla variante; non pubblicare l'APK sull'OTA generale.

La proiezione parte in modalità immersiva, anche se la build precedente aveva memorizzato la barra superiore. Il gesto fullscreen rimane opzionale e la modifica resta confinata alla finestra di Android Auto.

## Compilazione e verifiche

Con JDK e Android SDK (platform 34 e 36, Build Tools 36.0.0, NDK 27.2.12479018, CMake 3.22.1):

```sh
python3 scripts/check_localization.py
python3 scripts/check_usb_variant.py
MG4LINK_RELEASE=1 ./gradlew :app:assembleCarRelease
bash scripts/sign_car_apk.sh 2.3.1-usb.2
```

Il pacchetto aggiornerebbe Android Auto/MG4Link sull'infotainment; non è un’app separata e non è un APK per il telefono. Può essere rimosso tramite **Disinstalla aggiornamenti** per tornare ad AllGo di serie. La rimozione del wireless non dimostra che il precedente crash di caricamento app su R67 sia risolto. Prima prova da fermo: aprire MG4Link USB senza cavo con Bluetooth attivo, poi collegare il cavo dati alla porta anteriore sinistra e verificare immagine, audio e scollegamento.

## Riferimenti delle modifiche
- [Configurazione USB e fullscreen](../app/src/main/java/com/andrerinas/openheadunit/utils/Settings.kt) e [finestra di proiezione](../app/src/main/java/com/andrerinas/openheadunit/aap/AapProjectionActivity.kt).
- [Servizio di proiezione](../app/src/main/java/com/andrerinas/openheadunit/aap/AapService.kt), [trasporto USB/AOA](../app/src/main/java/com/andrerinas/openheadunit/connection/CommManager.kt) e [manifest](../app/src/main/AndroidManifest.xml): niente ricevitore di avvio Bluetooth, server Wi-Fi Android Auto o sessione AAP TCP.
- [Home](../app/src/main/java/com/andrerinas/openheadunit/main/HomeFragment.kt) e [Impostazioni](../app/src/main/java/com/andrerinas/openheadunit/main/DaSettingsActivity.kt): comandi USB e nessuna interrogazione dell’OTA ufficiale.
- [Controllo della variante USB](../scripts/check_usb_variant.py) e [test dei profili](../app/src/test/java/com/andrerinas/openheadunit/utils/PhoneProfilesTest.kt), incluso il caso di una preferenza fullscreen ereditata.

## Dongle e verifiche
Un dongle compatibile può presentarsi all’infotainment via USB. Il tratto wireless rimane tra telefono e dongle: Android Auto wireless deve poter essere attivo **sul telefono**, senza attivarlo nel firmware o in MG4Link USB.

Build `carRelease` e firma di piattaforma verificate offline con Android 9 (API 28). L’utente ha confermato il funzionamento del collegamento USB e del dongle sulla propria SWI68 R67. Non è stato eseguito un test indipendente del fullscreen sull’auto.

SHA-256 dell’APK di prova **2.3.1-usb.2 (2256)**: `3b68c3253c7e1c0d4212d6fe89fb8ab12e7e9d6d8c6f481909ae727410ce71d6`. L’APK non è pubblicato nel canale OTA.
