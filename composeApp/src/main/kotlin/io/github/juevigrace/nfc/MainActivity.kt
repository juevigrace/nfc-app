package io.github.juevigrace.nfc

import android.content.Intent
import android.nfc.NfcAdapter
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import io.github.juevigrace.nfc.presentation.ui.screen.App
import io.github.juevigrace.nfc.presentation.viewmodel.AppViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {
    private val viewModel: AppViewModel by viewModel()
    private var nfcAdapter: NfcAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            enableEdgeToEdge()
        }

        nfcAdapter = NfcAdapter.getDefaultAdapter(this)

        setContent {
            val shouldRead by viewModel.shouldRead.collectAsState()

            LaunchedEffect(shouldRead) {
                if (shouldRead) {
                    enableForegroundDispatch()
                } else {
                    disableForegroundDispatch()
                }
            }

            App()
        }
    }

    override fun onResume() {
        super.onResume()
        val isNfcEnabled = nfcAdapter?.isEnabled == true
        viewModel.onNfcStateChanged(isNfcEnabled)
    }

    override fun onPause() {
        super.onPause()
        disableForegroundDispatch()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        viewModel.onNfcIntentReceived(intent)
    }

    private fun enableForegroundDispatch() {
        val pendingIntent = android.app.PendingIntent.getActivity(
            this,
            0,
            Intent(this, javaClass).apply {
                addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)
            },
            android.app.PendingIntent.FLAG_MUTABLE
        )
        nfcAdapter?.enableForegroundDispatch(this, pendingIntent, null, null)
    }

    private fun disableForegroundDispatch() {
        nfcAdapter?.disableForegroundDispatch(this)
    }
}
