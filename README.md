# MG4Link USB per MG4

**2.3.1-usb.9 (2276)** · Variante per l’infotainment, non per il telefono. [English](#english)

## Cosa cambia

- **Android Auto via USB**, con cavo dati oppure con un dongle compatibile. MG4Link non avvia più la proiezione dal Bluetooth dell’auto e non apre il server o l’hotspot per Android Auto wireless.
- **Schermo intero all’avvio** di Android Auto, senza dover fare il gesto. La modifica si applica alla finestra di proiezione, non al launcher.
- **Vivavoce Bluetooth e integrazione con Atlas mantenuti.** Il Wi‑Fi dell’auto per Internet resta separato da Android Auto.
- **Atlas:** in **Google Maps → Mappa aggiuntiva → Dove mostrarla** è disponibile **Altra app** anche senza MG4Dash. Ricollega il cavo o il dongle dopo aver cambiato la destinazione.
- **OTA separato**: gli aggiornamenti arrivano solo dalle release USB del fork e si installano con conferma. Dalla 2257 puoi aggiornare via OTA; la 2256 richiede un primo aggiornamento manuale perché non ha il client attivo.

## Base stabile 2.3.1

Basata su [MG4Link 2.3.1 stabile](https://github.com/Skittle6938/MG4Link/releases/tag/v2.3.1). Include il ridimensionamento live della proiezione, la chiusura pulita della sessione USB, correzioni di protocollo, quadro strumenti, modalità notte e OTA. Mappa Atlas e richiesta di lasciare una pagina del quadro restano riservate ai client con la stessa firma e permesso PROJECTION_TILE. Nessuna prova fisica sulla MG4 per questa versione.

## Come provarlo

Usa l’APK per l’infotainment e collega il telefono con un **cavo dati alla porta anteriore sinistra**. L’APK aggiorna il pacchetto Android Auto/AllGo già presente: non si installa accanto. Per tornare ad AllGo di serie, usa **Disinstalla aggiornamenti** nelle impostazioni di sistema dell’app.

**Con un dongle** come smartBox, il telefono si collega in wireless al dongle e il dongle si collega via USB all’auto. Lascia attivi Bluetooth e Wi‑Fi e consenti Android Auto wireless **sul telefono**. Non occorre riattivare il wireless in MG4Link.

USB e dongle confermati sulla MG4 **SWI68 R67** usata per la prova. Per le versioni precedenti, build e firma verificate offline per **Android 9**; il fullscreen non è stato verificato separatamente sull’auto. [Istruzioni di compilazione, riferimenti al codice e SHA‑256 dell’APK](docs/BUILD-USB.md).

## English

**MG4Link USB 2.3.1-usb.9 (2276)** runs on the MG4 head unit. It starts Android Auto in fullscreen and accepts projection over USB only. Hands-free Bluetooth remains available. Select **Google Maps → Extra map → Show the extra map → Other app** for the Atlas navigation tile. Updates come only from the fork’s USB release channel and require confirmation. 2257 can update over the air; 2256 needs one manual update to enable the updater.

Use a data cable on the **front-left USB port**, or a compatible USB adapter. With an adapter, enable wireless Android Auto on the **phone**: the adapter still presents a wired USB connection to the head unit. The APK replaces the installed Android Auto/AllGo update rather than installing alongside it. Use **Uninstall updates** in system settings to restore the stock app.

Cable and adapter operation were reported working on one SWI68 R67 unit. Earlier release builds and signing certificates were verified offline for Android 9; fullscreen appearance was not separately verified in the car. [Build instructions and verification notes](docs/BUILD-USB.md).

## Origine e licenze / Credits and licenses

Questa variante deriva da [Skittle6938/MG4Link](https://github.com/Skittle6938/MG4Link) e [DiAuto](https://github.com/shihabal3amri/DiAuto). Le licenze originali restano invariate: [AGPL-3.0](LICENSE) e licenza separata per [EVHardware](https://github.com/malys/EVHardware) (PolyForm Noncommercial 1.0.0). La [documentazione originale del fork](https://github.com/andneg7/MG4Link/blob/main/README.md) descrive l’edizione wireless.
