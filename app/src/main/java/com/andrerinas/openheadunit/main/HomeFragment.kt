package com.andrerinas.openheadunit.main

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.andrerinas.openheadunit.App
import com.andrerinas.openheadunit.BuildConfig
import com.andrerinas.openheadunit.R
import com.andrerinas.openheadunit.aap.AapProjectionActivity
import com.andrerinas.openheadunit.aap.AapService
import com.andrerinas.openheadunit.connection.CommManager
import com.andrerinas.openheadunit.ota.OtaController
import com.andrerinas.openheadunit.utils.Settings
import kotlinx.coroutines.launch

/** Standby screen for Android Auto over a data USB cable. */
class HomeFragment : Fragment() {
    private val app get() = App.provide(requireContext())
    private var ota: OtaController? = null
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?): View =
        inflater.inflate(R.layout.da_home, container, false)

    override fun onViewCreated(view: View, state: Bundle?) {
        view.findViewById<TextView>(R.id.home_version).text =
            BuildConfig.VERSION_NAME.removeSuffix("-debug").removeSuffix("-phone")
        view.findViewById<View>(R.id.home_main_button).setOnClickListener {
            if (app.commManager.isConnected) openProjection() else connectUsb()
        }
        view.findViewById<View>(R.id.home_settings).setOnClickListener {
            startActivity(DaSettingsActivity.intent(requireContext()))
        }
        view.findViewById<View>(R.id.home_trip).setOnClickListener {
            TripDialogs.toggle(requireActivity()) { showTripTile() }
        }
        val updateHint = view.findViewById<TextView>(R.id.home_update_hint)
        ota = OtaController(requireActivity()).also { controller ->
            controller.setStateListener { status -> updateHint.text = updateText(requireContext(), status) }
        }
        view.findViewById<View>(R.id.home_update).setOnClickListener { ota?.checkOrDownload() }
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                app.commManager.connectionState.collect { state ->
                    val connected = state is CommManager.ConnectionState.TransportStarted
                    val phone = app.settings.autoStartBluetoothDeviceName
                    view.findViewById<TextView>(R.id.home_state).text = when {
                        connected && phone.isNotBlank() -> getString(R.string.dhome_connected, phone)
                        connected -> getString(R.string.dhome_connected_generic)
                        state is CommManager.ConnectionState.Disconnected -> getString(R.string.dhome_waiting)
                        else -> getString(R.string.dhome_connecting)
                    }
                    view.findViewById<TextView>(R.id.home_state_hint).setText(
                        if (connected) R.string.dhome_connected_hint else R.string.usb_waiting_hint)
                    view.findViewById<TextView>(R.id.home_main_label).setText(
                        if (app.commManager.isConnected) R.string.da_open else R.string.usb_connect)
                    showTripTile()
                }
            }
        }
        if (Settings.startsWithCar(requireContext())) {
            ContextCompat.startForegroundService(requireContext(), Intent(requireContext(), AapService::class.java))
        }
    }

    private fun showTripTile() {
        val view = view ?: return
        // Nothing to record while no phone is connected.
        val app = App.provide(requireContext())
        val on = app.settings.tripRecording && app.commManager.isConnected
        view.findViewById<View>(R.id.home_trip).visibility = if (on) View.VISIBLE else View.GONE
        if (on) view.findViewById<TextView>(R.id.home_trip_label).setText(TripDialogs.buttonLabel(requireActivity()))
    }

    private fun openProjection() {
        startActivity(AapProjectionActivity.intent(requireContext()).apply {
            putExtra(AapProjectionActivity.EXTRA_FOCUS, true)
        })
    }

    private fun connectUsb() {
        Toast.makeText(requireContext(), R.string.usb_waiting_hint, Toast.LENGTH_SHORT).show()
        ContextCompat.startForegroundService(requireContext(), Intent(requireContext(), AapService::class.java).apply {
            action = AapService.ACTION_CHECK_USB
        })
    }

    override fun onResume() {
        super.onResume()
        if ((activity as? MainActivity)?.takeDashConnect() == true && !app.commManager.isConnected) connectUsb()
        showTripTile()
        ota?.checkOnStartup()
    }

    override fun onDestroyView() {
        ota?.stop()
        ota = null
        super.onDestroyView()
    }
}

/** The update tile's line: the version to install when one is offered, else where things stand. */
internal fun updateText(context: android.content.Context, status: OtaController.Status): String {
    val version = BuildConfig.VERSION_NAME.removeSuffix("-debug").removeSuffix("-phone")
    if (status.state == OtaController.State.AVAILABLE) {
        return context.getString(R.string.da_update_install, status.latestVersion)
    }
    return when (status.state) {
        OtaController.State.CHECKING -> context.getString(R.string.da_update_hint_checking)
        OtaController.State.AVAILABLE -> context.getString(
            if (status.prerelease) R.string.da_update_hint_available_beta else R.string.da_update_hint_available)
        OtaController.State.UP_TO_DATE -> context.getString(
            if (status.allowBeta) R.string.da_update_hint_up_to_date_beta else R.string.da_update_hint_up_to_date,
            version)
        OtaController.State.FAILED -> context.getString(R.string.da_update_hint_failed, version)
        else -> context.getString(R.string.da_update_hint_current, version)
    }
}
