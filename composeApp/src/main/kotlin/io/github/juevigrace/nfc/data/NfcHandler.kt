package io.github.juevigrace.nfc.data

import android.content.Intent
import android.nfc.NfcAdapter
import android.nfc.Tag
import android.os.Build

interface NfcHandler {
    fun parseNfcIntent(intent: Intent): String?
}

class NfcHandlerImpl : NfcHandler {

    override fun parseNfcIntent(intent: Intent): String? {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
            return null
        }

        if (intent.action != NfcAdapter.ACTION_TAG_DISCOVERED &&
            intent.action != NfcAdapter.ACTION_TECH_DISCOVERED &&
            intent.action != NfcAdapter.ACTION_NDEF_DISCOVERED
        ) {
            return null
        }

        val tag: Tag = intent.getParcelableExtra(NfcAdapter.EXTRA_TAG, Tag::class.java)
            ?: return "No tag found"

        val tagId = tag.id.joinToString("") { "%02x".format(it) }.uppercase()
        val techList = tag.techList.joinToString(", ")

        return "Tag ID: $tagId\nTech: $techList"
    }
}
