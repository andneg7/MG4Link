# Piano di integrazione MG4Link USB-only 2.3.1 stabile

Base attuale: ramo `mg4link-usb`, release `v2.3.1-usb.8` (versionCode 2271), derivata da upstream 2.3.1-beta17. Obiettivo: integrare le correzioni della stable [Skittle6938/MG4Link v2.3.1](https://github.com/Skittle6938/MG4Link/releases/tag/v2.3.1), commit `ce2e50d9ee2449bc4d6a25a05525928ec5132e8c`, senza ripristinare Android Auto wireless.

## Vincoli obbligatori
- Mantenere `com.allgo.app.androidauto`, `sharedUserId` del flavor car, compatibilità SWI68 R67 / Android 9, firma con **lo stesso certificato** delle release USB precedenti (non inserire chiavi nel repository).
- Solamente proiezione USB/AOA (cavo o dongle che si presenta all'auto come USB), Bluetooth HFP/A2DP per telefonate/audio. Nessun avvio Bluetooth ACL, server AAP TCP, hotspot per wireless AA, riconnessione wireless.
- Conservare modalità fullscreen all'avvio, gesto di cambio visualizzazione, proiezione in Atlas (`com.mg4.launcher`), integrazione AllGo, pulsante AA, permessi PROJECTION_TILE e RESERVE_MARGIN.
- Conservare OTA **solo** da release USB di `andneg7/MG4Link`, verifica SHA-256, package name, firma, numero versione e conferma prima di installare. Nessun fallback al canale Skittle6938.
- Non regredire correzioni proprie di USB.8, in particolare `CarUsbSwitch`, `UsbAttachedActivity`, `UsbLinkResetPolicy` e la logica di startup con preferenze ripristinate.

## Differenze upstream beta17 → stabile
Upstream introduce modifiche in 38 file (15 commit), soprattutto:
- `AapService`, `AapTransport`, `ProjectionReconnect`, `CommManager`, `UsbDeviceCompat`: disconnessione e riconnessione USB; eliminare ogni riattivazione wireless durante il port.
- `AapProjectionActivity`, `HeadUnitScreenConfig`: fullscreen e cambio barra; mantenere override immersivo USB esistente.
- `AapNavigation`, `AapNavigationHelper`, `ArrivalFigureRefresh`, `Mg4DashContract`: SOC previsto e navigazione.
- `ClusterMediaCard`, `ClusterMediaOverlay`, `ClusterMediaPolicy`: quadro strumenti, album art e scrolling.
- `OtaInstaller`, `OtaPackageReplacedReceiver`: fix crash aggiornamento; non alterare canale OTA del fork.
- `NightModeManager`, `AppLog`, `SaicMediaPlayer`: sincronismo notte, privacy log e media.
- Integrare test nuovi e modificati, adattando quelli della variante USB.

## Sequenza di lavoro
1. Analizzare la patch upstream `v2.3.1-beta17...v2.3.1` file per file. **Non** fare merge o cherry-pick cieco da upstream: prevalgono le invarianti USB.
2. Portare prima file indipendenti, poi i file con conflitti USB mediante integrazione selettiva.
3. Impostare versione successiva a USB.8 (`versionCode > 2271`; proposta 2272 / `2.3.1-usb.9`), predisporre changelog e workflow con SHA e tree corretti.
4. Eseguire `python3 scripts/check_usb_variant.py`, `python3 scripts/check_localization.py`, unit test USB e upstream interessati, `MG4LINK_RELEASE=1 ./gradlew :app:assembleCarRelease`; verificare manifesto, DEX, firma e `apksigner verify --min-sdk-version 28`.
5. Pubblicare release OTA soltanto dopo esito positivo di tutti i controlli; usare certificato USB.8, allegare APK e `.sha256`. Test da fermo su SWI68 R67: nessun avvio con solo BT; avvio USB con cavo/dongle; chiamate HFP, fullscreen, Atlas, riconnessione, ripristino impostazioni; rollback a release precedente o AllGo.

**Stato:** documento di integrazione. Non equivale a codice portato, APK compilato o release pubblicata.
