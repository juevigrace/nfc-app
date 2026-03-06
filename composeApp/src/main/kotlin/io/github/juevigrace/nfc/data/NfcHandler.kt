package io.github.juevigrace.nfc.data

import android.nfc.NfcAdapter

interface NfcHandler {
}

class NfcHandlerImpl(
    private val adapter: NfcAdapter
) : NfcHandler {

}
