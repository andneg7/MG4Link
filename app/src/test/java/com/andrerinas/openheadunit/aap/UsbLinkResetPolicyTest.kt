package com.andrerinas.openheadunit.aap

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UsbLinkResetPolicyTest {
    @Test
    fun `unexpected USB disconnect retries`() {
        assertTrue(UsbLinkResetPolicy.shouldRetry(lastWasUsb = true, userExit = false))
    }

    @Test
    fun `explicit exit does not retry`() {
        assertFalse(UsbLinkResetPolicy.shouldRetry(lastWasUsb = true, userExit = true))
    }

    @Test
    fun `legacy wireless profile does not retry`() {
        assertFalse(UsbLinkResetPolicy.shouldRetry(lastWasUsb = false, userExit = false))
    }

    @Test
    fun `the first failure resets the link`() {
        assertTrue(UsbLinkResetPolicy.mayReset(nowMs = 5_000, lastResetMs = 0))
    }

    @Test
    fun `a failure right after a reset does not reset again`() {
        assertFalse(UsbLinkResetPolicy.mayReset(nowMs = 100_000, lastResetMs = 90_000))
    }

    @Test
    fun `a minute later it may`() {
        assertTrue(UsbLinkResetPolicy.mayReset(nowMs = 160_000, lastResetMs = 100_000))
    }
}
