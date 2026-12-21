package com.andrerinas.openheadunit.aap

import android.content.Context
import com.andrerinas.openheadunit.App
import com.andrerinas.openheadunit.utils.AppLog

/** Refresh USB projection without invoking Bluetooth pairing or wireless Android Auto. */
object ProjectionReconnect {
    fun reconnect(context: Context, what: String) {
        val manager = App.provide(context.applicationContext).commManager
        if (!manager.isConnected) return
        AppLog.i("ProjectionReconnect: reconnecting USB to apply $what")
        // The service reopens the existing USB link after transport teardown.
        manager.disconnect(
            sendByeBye = true,
            isUserExit = false,
            byeByeReason = com.andrerinas.openheadunit.aap.protocol.proto.Control.ByeByeReason.DEVICE_SWITCH
        )
    }
}
