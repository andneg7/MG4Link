# MG4Link USB — Android Auto per MG4

**Variante USB-only per l'infotainment MG4**, derivata da MG4Link 2.3.1 stabile. Progettata per chi preferisce Android Auto via cavo dati o tramite dongle USB, senza attivare la proiezione wireless nativa dell'auto.

**Ultima versione USB: [2.3.1-usb.9 (2276)](https://github.com/andneg7/MG4Link/releases/tag/v2.3.1-usb.9)** · [Scarica APK](https://github.com/andneg7/MG4Link/releases/download/v2.3.1-usb.9/MG4Link_2.3.1-usb.9.apk) · [SHA-256](https://github.com/andneg7/MG4Link/releases/download/v2.3.1-usb.9/MG4Link_2.3.1-usb.9.apk.sha256) · [English](#english)

> [!NOTE]
> Questa pagina descrive l'edizione USB-only attualmente distribuita da questo fork. Il codice USB aggiornato è nel ramo **[mg4link-usb](https://github.com/andneg7/MG4Link/tree/mg4link-usb)**; il ramo `main` conserva il codice della precedente base wireless e non va usato per compilare la variante USB.

## Caratteristiche

### Connessione USB-only

- Android Auto tramite cavo dati USB o adattatore wireless compatibile collegato alla porta USB dell'auto.
- Avvio quando viene rilevato un dispositivo USB compatibile; riconnessione USB dopo la chiusura della sessione precedente, senza fallback wireless.
- Niente avvio della proiezione tramite Bluetooth dell'auto, server AAP TCP, handshake wireless nativo o hotspot dedicato ad Android Auto.
- Vivavoce Bluetooth (HFP), gestione audio Bluetooth (A2DP) e accesso Internet tramite Wi-Fi dell'infotainment mantenuti separati dalla proiezione.
- La versione USB.9 migliora la procedura di chiusura del collegamento e impedisce i tentativi di riconnessione USB durante lo spegnimento o il riavvio OTA.

### Schermo e integrazione con l'auto

- Android Auto a schermo intero all'avvio come impostazione predefinita, con possibilità di mantenere la barra superiore del veicolo.
- Gesto a due dita per alternare le modalità; ridimensionamento in tempo reale quando la risoluzione negoziata lo consente, altrimenti riconnessione USB.
- La modalità fullscreen riguarda solo la finestra Android Auto, non modifica globalmente il launcher.
- Visualizzazione musicale sul quadro strumenti compatibile: copertina, album, artista, titolo scorrevole e stato di pausa.
- Mappa aggiuntiva e navigazione avanzata sul quadro compatibile; le due modalità di navigazione del quadro sono alternative.
- Modalità giorno/notte, sincronizzata con MG4 Dash quando disponibile e configurata.

### Google Maps, batteria e ricarica

- Integrazione dei dati del veicolo con Google Maps: stato di carica, autonomia e previsioni della batteria all'arrivo e alle soste di ricarica.
- Margini di carica configurabili per destinazione e soste; impostazioni per telefono.
- Apprendimento dei consumi sui viaggi guidati, separato tra Google Maps e altre app di navigazione.
- Supporto al True SOC di MG4 Dash quando attivo.
- Preriscaldamento batteria prima della ricarica, ove supportato dal veicolo e dal firmware e previa attivazione dell'opzione.
- Integrazione facoltativa ABRP e registrazione dei viaggi quando abilitate.
- Esportazione dei viaggi su USB e backup/ripristino di impostazioni, profili e dati appresi. Il backup può contenere dati dei telefoni e il token ABRP: conservarlo privatamente.

### Integrazione con Atlas Launcher e MG4 Dash

MG4Link USB può fornire una seconda superficie cartografica a un'app compatibile.

Per **Atlas Launcher** (`com.mg4.launcher`):

1. Aprire **MG4Link → Google Maps → Mappa aggiuntiva → Dove mostrarla**.
2. Scegliere **Altra app** (disponibile anche senza MG4 Dash installato).
3. Ricollegare il cavo o il dongle per rinegoziare la superficie.
4. Selezionare **Mappa** nel riquadro di navigazione di Atlas.

La mappa aggiuntiva sul quadro e quella nell'app sono destinazioni alternative. L'accesso alla superficie e alle richieste di cessione del quadro richiede un client compatibile con la stessa firma e il permesso `PROJECTION_TILE`.

## Compatibilità

| Caratteristica | Stato |
| --- | --- |
| MG4 SWI68 R67 | Collegamento via cavo e dongle confermato su versioni USB precedenti |
| Android infotainment | Android 9 (API 28) minimo previsto |
| Altri firmware MG4 | Compatibilità non verificata su tutte le unità |
| Android Auto wireless nativo | Non supportato deliberatamente |
| Dongle wireless USB | Supportato se riconosciuto dall'infotainment come dispositivo Android Auto USB |
| Quadro strumenti avanzato e preriscaldamento | Dipendono dalla versione del veicolo e del firmware |

> [!IMPORTANT]
> L'APK è destinato all'infotainment, non al telefono. Aggiorna il pacchetto Android Auto/AllGo già presente (`com.allgo.app.androidauto`), non è un'app installata in parallelo. La versione USB.9 è stata compilata e verificata dalla CI, ma la prova fisica di questa specifica build sulla MG4 resta da effettuare.

## Installazione e utilizzo

1. Scaricare l'[APK della versione USB.9](https://github.com/andneg7/MG4Link/releases/download/v2.3.1-usb.9/MG4Link_2.3.1-usb.9.apk) e installarlo sull'infotainment compatibile a veicolo fermo.
2. Collegare il telefono con un cavo dati alla porta USB anteriore sinistra.
3. In alternativa, collegare un adattatore USB compatibile e associare il telefono all'adattatore secondo le sue istruzioni.

Con un dongle, abilitare Bluetooth, Wi-Fi e Android Auto wireless **sul telefono**. Il collegamento tra adattatore e auto rimane USB; non è necessario riattivare il wireless nativo nell'infotainment.

### Aggiornamenti OTA

Chi usa già una versione USB con updater attivo può verificare l'aggiornamento dall'app tramite **Aggiornamenti**. Serve una connessione Internet dell'infotainment, non Android Auto wireless.

- Il canale OTA consulta esclusivamente le release USB di `andneg7/MG4Link`, non le release wireless di upstream.
- Il client verifica versione, pacchetto, SHA-256 e certificato prima dell'installazione, che richiede conferma.
- La vecchia build 2256 richiede un primo aggiornamento manuale a una versione con updater attivo.

### Ripristino dell'Android Auto originale

A veicolo fermo, scollegare il cavo/dongle e utilizzare **Disinstalla aggiornamenti** nelle impostazioni di sistema dell'app Android Auto/AllGo per tornare alla versione originale dell'infotainment.

## Verifiche e sorgenti

- Versione: **2.3.1-usb.9**, versionCode **2276**.
- Base: [MG4Link 2.3.1 stabile](https://github.com/Skittle6938/MG4Link/releases/tag/v2.3.1).
- [Build CI completata](https://github.com/andneg7/MG4Link/actions/runs/50914390129): controllo USB-only e localizzazione, test Gradle selezionati, compilazione carRelease, verifica della firma e checksum superati.
- SHA-256 APK: `7ea960e08a7254aae813a00f5faccb837e2d66e1865961a2b1a411d8cdd3c68b`.
- [Changelog USB](https://github.com/andneg7/MG4Link/blob/mg4link-usb/CHANGELOG.md) · [Istruzioni di compilazione](https://github.com/andneg7/MG4Link/blob/mg4link-usb/docs/BUILD-USB.md) · [Sorgenti USB-only](https://github.com/andneg7/MG4Link/tree/mg4link-usb).

I controlli software non sostituiscono le verifiche di funzionamento sull'auto; provare cavo, dongle, fullscreen, audio e mappa Atlas a veicolo fermo.

## English

**MG4Link USB** is the dedicated USB-only edition of MG4Link for the MG4 head unit. Current release: **[2.3.1-usb.9 (2276)](https://github.com/andneg7/MG4Link/releases/tag/v2.3.1-usb.9)**, based on the upstream 2.3.1 stable release.

- Android Auto via a data cable or compatible USB adapter; no native wireless projection, Bluetooth auto-start, AAP TCP server or Android Auto hotspot.
- Hands-free Bluetooth, Bluetooth audio and car Wi-Fi internet remain available independently.
- Fullscreen by default; optional car top bar and live height switching where supported.
- Atlas Launcher / MG4 Dash extra map integration; compatible instrument-cluster music and navigation displays.
- Google Maps battery and charging forecasts, charging margins, consumption learning, optional battery preheat on supported cars, ABRP, trip recording and USB backup.
- Dedicated USB OTA channel with package, version, certificate and SHA-256 validation; confirmation is required.

Install the APK on the **head unit**, not the phone. Use the front-left USB data port. With an adapter, enable wireless Android Auto on the phone; the car still receives projection via USB. Restore the stock AllGo application via **Uninstall updates** in system settings.

Cable and dongle operation were confirmed on an SWI68 R67 unit with earlier USB builds. USB.9 passed the automated build, selected tests and signing checks; the specific version still needs in-car testing. Other firmware versions and vehicle-dependent features are not universally verified.

## Origine e licenze / Credits and licenses

Fork indipendente basato su [Skittle6938/MG4Link](https://github.com/Skittle6938/MG4Link), derivato da [DiAuto](https://github.com/shihabal3amri/DiAuto) tramite [merthankaraman/DiAuto-MG4](https://github.com/merthankaraman/DiAuto-MG4).

Licenze originali invariate: [AGPL-3.0](https://github.com/andneg7/MG4Link/blob/mg4link-usb/LICENSE) e licenza separata per [EVHardware](https://github.com/malys/EVHardware) (PolyForm Noncommercial 1.0.0). Documentazione precedente dell'edizione wireless: [archivio README](https://github.com/andneg7/MG4Link/blob/4df7e46b737a54ad15fb502d14f221f5216314ed/README.md).
