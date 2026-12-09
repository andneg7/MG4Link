# MG4Link USB per MG4

**2.3.1-usb.2 (2256)** · Variante per l’infotainment, non per il telefono. [English](#english)

## Cosa cambia

- **Android Auto via USB**, con cavo dati oppure con un dongle compatibile. MG4Link non avvia più la proiezione dal Bluetooth dell’auto e non apre il server o l’hotspot per Android Auto wireless.
- **Schermo intero all’avvio** di Android Auto, senza dover fare il gesto. La modifica si applica alla finestra di proiezione, non al launcher.
- **Vivavoce Bluetooth e integrazione con Atlas mantenuti.** Il Wi‑Fi dell’auto per Internet resta separato da Android Auto.
- **Nessun OTA ufficiale** per questa variante, per evitare che un aggiornamento sostituisca la build USB con quella wireless.

## Come provarlo

Usa l’APK per l’infotainment e collega il telefono con un **cavo dati alla porta anteriore sinistra**. L’APK aggiorna il pacchetto Android Auto/AllGo già presente: non si installa accanto. Per tornare ad AllGo di serie, usa **Disinstalla aggiornamenti** nelle impostazioni di sistema dell’app.

**Con un dongle** come smartBox, il telefono si collega in wireless al dongle e il dongle si collega via USB all’auto. Lascia attivi Bluetooth e Wi‑Fi e consenti Android Auto wireless **sul telefono**. Non occorre riattivare il wireless in MG4Link.

USB e dongle confermati sulla MG4 **SWI68 R67** usata per la prova. Build e firma verificate offline per **Android 9**; il fullscreen non è stato verificato separatamente sull’auto. [Istruzioni di compilazione, riferimenti al codice e SHA‑256 dell’APK](docs/BUILD-USB.md).

## English

**MG4Link USB 2.3.1-usb.2 (2256)** runs on the MG4 head unit. It starts Android Auto in fullscreen and accepts projection over USB only. Hands-free Bluetooth and Atlas integration remain available; the upstream OTA channel is disabled for this build.

Use a data cable on the **front-left USB port**, or a compatible USB adapter. With an adapter, enable wireless Android Auto on the **phone**: the adapter still presents a wired USB connection to the head unit. The APK replaces the installed Android Auto/AllGo update rather than installing alongside it. Use **Uninstall updates** in system settings to restore the stock app.

Cable and adapter operation were reported working on one SWI68 R67 unit. The release build and signing certificate were verified offline for Android 9; fullscreen appearance was not separately verified in the car. [Build instructions and verification notes](docs/BUILD-USB.md).

## Origine e licenze / Credits and licenses

Questa variante deriva da [Skittle6938/MG4Link](https://github.com/Skittle6938/MG4Link) e [DiAuto](https://github.com/shihabal3amri/DiAuto). Le licenze originali restano invariate: [AGPL-3.0](LICENSE) e licenza separata per [EVHardware](https://github.com/malys/EVHardware) (PolyForm Noncommercial 1.0.0). La [documentazione originale del fork](https://github.com/andneg7/MG4Link/blob/main/README.md) descrive l’edizione wireless.
