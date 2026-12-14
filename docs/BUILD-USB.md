# MG4Link USB 2.3.1-usb.6 (2265)

Variante di prova del fork andneg7/MG4Link, basata sulla beta11 upstream (1f455dc6510fdc6ef19fae5b126454c1f92d4e80). Mantiene package ID, integrazione AllGo/Atlas, gestione USB/AOA e HFP/A2DP. Nessun avvio automatico da Bluetooth ACL, handshake wireless, hotspot per Android Auto o sessione AAP TCP. Eventuali vecchie richieste di riconnessione provano solo USB. L’opzione Internet Wi-Fi della vettura durante una sessione USB resta separata. La variante non interroga il canale OTA ufficiale: usa solo le release USB del fork.

La proiezione parte in modalità immersiva, anche se la build precedente aveva memorizzato la barra superiore. Il gesto fullscreen rimane opzionale e la modifica resta confinata alla finestra di Android Auto.

## Compilazione e verifiche

Con JDK e Android SDK (platform 34 e 36, Build Tools 36.0.0, NDK 27.2.12479018, CMake 3.22.1):

```sh
python3 scripts/check_localization.py
python3 scripts/check_usb_variant.py
MG4LINK_RELEASE=1 ./gradlew :app:testCarDebugUnitTest :app:assembleCarRelease
bash scripts/sign_car_apk.sh 2.3.1-usb.6
```

Il pacchetto aggiornerebbe Android Auto/MG4Link sull'infotainment; non è un’app separata e non è un APK per il telefono. Può essere rimosso tramite **Disinstalla aggiornamenti** per tornare ad AllGo di serie. La rimozione del wireless non dimostra che il precedente crash di caricamento app su R67 sia risolto. Prima prova da fermo: aprire MG4Link USB senza cavo con Bluetooth attivo, poi collegare il cavo dati alla porta anteriore sinistra e verificare immagine, audio e scollegamento.

## Riferimenti delle modifiche
- [Configurazione USB e fullscreen](../app/src/main/java/com/andrerinas/openheadunit/utils/Settings.kt) e [finestra di proiezione](../app/src/main/java/com/andrerinas/openheadunit/aap/AapProjectionActivity.kt).
- [Servizio di proiezione](../app/src/main/java/com/andrerinas/openheadunit/aap/AapService.kt), [trasporto USB/AOA](../app/src/main/java/com/andrerinas/openheadunit/connection/CommManager.kt) e [manifest](../app/src/main/AndroidManifest.xml): niente ricevitore di avvio Bluetooth, server Wi-Fi Android Auto o sessione AAP TCP.
- [Home](../app/src/main/java/com/andrerinas/openheadunit/main/HomeFragment.kt) e [Impostazioni](../app/src/main/java/com/andrerinas/openheadunit/main/DaSettingsActivity.kt): comandi USB e accesso al canale dedicato, mai all’OTA ufficiale.
- [Controllo della variante USB](../scripts/check_usb_variant.py) e [test dei profili](../app/src/test/java/com/andrerinas/openheadunit/utils/PhoneProfilesTest.kt), incluso il caso di una preferenza fullscreen ereditata.

## Dongle e verifiche
Un dongle compatibile può presentarsi all’infotainment via USB. Il tratto wireless rimane tra telefono e dongle: Android Auto wireless deve poter essere attivo **sul telefono**, senza attivarlo nel firmware o in MG4Link USB.

Nella versione precedente, build `carRelease` e firma di piattaforma verificate offline per Android 9 (API 28). L’utente ha confermato il funzionamento del collegamento USB e del dongle sulla propria SWI68 R67. Non è stato eseguito un test indipendente del fullscreen sull’auto.

SHA-256 della precedente **2.3.1-usb.2 (2256)**: `3b68c3253c7e1c0d4212d6fe89fb8ab12e7e9d6d8c6f481909ae727410ce71d6`. L’APK non è pubblicato nel canale OTA.


## Mappa aggiuntiva in Atlas
Su SWI68, in **MG4Link → Google Maps → Mappa aggiuntiva → Dove mostrarla → Altra app** compare la destinazione anche quando è installato Atlas (`com.mg4.launcher`) al posto di MG4Dash. Non cambia la destinazione già salvata. Se la proiezione è in corso, ricollegare il cavo o il dongle per rinegoziare la seconda superficie. Nella home di Atlas, scegliere Mappa per il riquadro Navigazione; la mappa della scheda Navigazione del quadro e quella della home sono alternative.

## Canale OTA USB
La 2256 non ha un client OTA attivo: aggiornare una volta a una build firmata con client, come la 2258. Il pulsante Aggiornamenti fa riferimento solo a `andneg7/MG4Link`, non a Skittle6938. L’installazione richiede conferma. Non serve Android Auto wireless: la verifica usa la connessione Internet dell’infotainment.

Per ogni pubblicazione autorizzata, usare un versionCode crescente e una GitHub Release del fork con tag `vMAJOR.MINOR.PATCH-usb.N` (es. `v2.3.1-usb.4`). Allegare `MG4Link_M.M.P-usb.N.apk` e l’omonimo file `.apk.sha256`, prodotti da `scripts/sign_car_apk.sh`. Renderla disponibile come release normale (non prerelease; può essere contrassegnata come non-latest). Non usare i workflow o i tag di pubblicazione upstream. Il client verifica i nomi, la versione USB, SHA-256, pacchetto, certificato e codice versione prima di installare.

Nessuna prova di installazione remota sulla MG4 è implicita nella verifica offline dell’APK.

SHA-256 della **2.3.1-usb.3 (2257)**: `a2dfb0fdf8176d92ac43f2ab2e7eedc96601da4c337f7ef9c3bd42e4c3b25325`. Build carRelease arm64, firma su API 28, controlli manifest/DEX e selezione release/asset provati offline.

## Riconnessione USB (2258)

La riconnessione automatica aspetta la chiusura della sessione precedente. Un solo tentativo viene pianificato e Annulla lo cancella. Nessun fallback wireless. La prova fisica con cavo e dongle su SWI68 R67 resta da fare.

## Verifica funzionale beta11

- Su un quadro compatibile, la guida avanzata sostituisce la mappa del quadro, non la destinazione Atlas. La sfumatura è un’opzione avanzata del quadro e non cambia la mappa nella Home di Atlas.
- L’apprendimento dei consumi per Maps è opzionale e spento all’inizio; i primi cinque viaggi guidati qualificati servono a osservare. L’esportazione del modello è manuale.
- Verificare su auto ferma la proiezione, il riquadro Atlas e il display strumenti. Gli aggiornamenti della previsione dei consumi richiedono viaggi reali: la compilazione non li convalida.
