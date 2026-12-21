from pathlib import Path
import xml.etree.ElementTree as ET
root=Path(__file__).resolve().parents[1]
src=root/'app/src/main/java/com/andrerinas/openheadunit'
def read(p): return (src/p).read_text(encoding='utf-8')
ns='{http://schemas.android.com/apk/res/android}'
manifest=ET.parse(root/'app/src/main/AndroidManifest.xml').getroot()
app=manifest.find('application')
names={e.get(ns+'name') for e in app if e.tag in {'activity','activity-alias','service','receiver'}}
assert '.app.AutoStartReceiver' not in names
assert not any('android.bluetooth.device.action.ACL_' in (e.get(ns+'name') or '') for e in app.iter('action'))
assert {'com.allgo.app.androidauto.ProjectionActivity','com.allgo.app.androidauto.AndroidAutoMainService','.app.UsbAttachedActivity','.aap.ProjectionTileService','.aap.SideMarginReceiver'} <= names
service=read('aap/AapService.kt')
assert 'fun wirelessEnabled(): Boolean = false' in service
assert 'nativeAaHandshakeManager = NativeAaHandshakeManager(' not in service
assert 'softApCredentialsProvider = SoftApCredentialsProvider(' not in service
assert 'ACTION_BT_AUTO_START, ACTION_BT_PHONE_LEFT -> Unit' in service
assert 'checkAlreadyConnectedUsb(force = true)' in service
comm=read('connection/CommManager.kt')
assert 'connect(device: UsbDevice)' in comm
sock=comm.split('fun connect(socket: Socket)',1)[1].split('// Transport lifecycle',1)[0]
assert 'socket.close()' in sock and 'SocketAccessoryConnection(' not in sock
settings=read('utils/Settings.kt')
assert 'get() = setOf(ConnectionMode.USB)' in settings
assert 'fun showsUsb(): Boolean = true' in settings
assert 'fun showsWifi(): Boolean = false' in settings
for n in ('HomeFragment.kt','DaSettingsActivity.kt'):
 ui=read('main/'+n)
 assert 'checkOrDownload()' in ui
ds=read('main/DaSettingsActivity.kt')
assert 'val tile = mapTileHostInstalled()' in ds
assert 'listOf("app.mg4dash", "com.mg4.launcher")' in ds
assert {'app.mg4dash','com.mg4.launcher'} <= {p.get(ns+'name') for p in manifest.find('queries').findall('package')}
assert 'REPO = "andneg7/MG4Link"' in read('ota/OtaUrls.java')
assert 'OtaUrls.isUsbTag(candidate.optString("tag_name"))' in read('ota/OtaReleaseFetcher.java')
assert '!OtaUrls.isUsbVersion(info.versionName)' in read('ota/OtaInstaller.java')
assert 'ACTION_CHECK_USB' in read('main/HomeFragment.kt')
mode=settings.split("var fullscreenMode: FullscreenMode",1)[1].split("@Deprecated",1)[0]
assert '"usb-fullscreen-mode", FullscreenMode.IMMERSIVE.value' in mode
assert 'NAV_ONLY' not in mode and '"fullscreen-mode"' not in mode
projection=read("aap/AapProjectionActivity.kt")
method=projection.split("private fun setFullscreen()",1)[1].split("SystemUI.apply(window, container, mode)",1)[0]
assert "FLAG_FULLSCREEN" in method and "window.addFlags(fullscreenFlag)" in method
assert "window.clearFlags(fullscreenFlag)" in method
tile_perm = 'com.allgo.app.androidauto.permission.PROJECTION_TILE'
assert next(p for p in manifest.findall('permission') if p.get(ns+'name') == tile_perm).get(ns+'protectionLevel') == 'signature'
assert next(p for p in app.findall('service') if p.get(ns+'name') == '.aap.ProjectionTileService').get(ns+'permission') == tile_perm
yield_receiver = service.split('IntentFilter(com.andrerinas.openheadunit.hud.ClusterYield.ACTION),', 1)[1].split(')', 1)[0]
assert 'ProjectionTileService.PERMISSION' in yield_receiver
assert 'CarUsbSwitch.goesFirst(this)' in read('app/UsbAttachedActivity.kt')
assert 'USB_ATTACH_FALLBACK_DELAY_MS = 2000L' in service
assert 'if (shuttingDown || state.suppressReconnect) return' in service
assert 'commManager.awaitDisconnectComplete()' in service
reconnect=read('aap/ProjectionReconnect.kt')
assert 'ByeByeReason.DEVICE_SWITCH' in reconnect
assert 'ACTION_NATIVE_AA_POKE' not in reconnect and 'BluetoothHelper' not in reconnect
assert 'suppressReconnect = true' in service
assert 'disconnectForLinkLoss(CLOSE_SESSION_MS, Control.ByeByeReason.DEVICE_SWITCH, true)' in read('ota/OtaPackageReplacedReceiver.java')
print('USB-only source checks passed: manifest, USB/TCP entry points, Atlas components, preferences and OTA UI')
