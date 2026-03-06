package io.github.juevigrace.nfc.presentation.viewmodel

import android.content.Intent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.juevigrace.nfc.data.NfcHandler
import io.github.juevigrace.nfc.presentation.events.AppEvents
import io.github.juevigrace.nfc.presentation.state.AppState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AppViewModel(
    private val nfcHandler: NfcHandler
) : ViewModel() {
    private val _state = MutableStateFlow(AppState())
    val state: StateFlow<AppState> = _state.asStateFlow()

    private var timeoutJob: Job? = null

    val shouldRead: StateFlow<Boolean> = MutableStateFlow(false)

    fun onNfcIntentReceived(intent: Intent) {
        timeoutJob?.cancel()
        val nfcData = nfcHandler.parseNfcIntent(intent)
        _state.update { state ->
            state.copy(
                nfcData = nfcData,
                isReading = false,
                wasWaitingForNfc = false,
                errorMessage = if (nfcData == null) "No NFC data found" else null
            )
        }
    }

    fun onNfcStateChanged(isEnabled: Boolean) {
        val wasWaiting = _state.value.wasWaitingForNfc
        _state.update { state ->
            state.copy(
                isNfcEnabled = isEnabled,
                errorMessage = if (!isEnabled && state.isReading) "NFC is disabled" else null
            )
        }

        if (wasWaiting && isEnabled && _state.value.hasPermission) {
            _state.update { state ->
                state.copy(isReading = true, wasWaitingForNfc = false)
            }
            startReading()
        }
    }

    fun onEvent(event: AppEvents) {
        when (event) {
            AppEvents.OnPermissionGranted -> {
                _state.update { state ->
                    state.copy(
                        hasPermission = true,
                        errorMessage = null
                    )
                }
            }
            AppEvents.OnPermissionDenied -> {
                _state.update { state ->
                    state.copy(
                        isReading = true,
                        nfcData = null,
                        errorMessage = null,
                        wasWaitingForNfc = false
                    )
                }
            }
            AppEvents.OnRead -> {
                _state.update { state ->
                    state.copy(
                        isReading = true,
                        nfcData = null,
                        errorMessage = null,
                        wasWaitingForNfc = false
                    )
                }
                startReading()
            }
            AppEvents.OnOpenNfcSettings -> {
                _state.update { state ->
                    state.copy(
                        wasWaitingForNfc = true,
                        isReading = false,
                    )
                }
            }
            AppEvents.OnWrite -> {}
        }
    }

    private fun startReading() {
        (shouldRead as MutableStateFlow).value = true
        timeoutJob?.cancel()
        timeoutJob = viewModelScope.launch {
            delay(10000)
            _state.update { state ->
                state.copy(
                    isReading = false,
                    wasWaitingForNfc = false,
                    errorMessage = "No NFC tag found"
                )
            }
        }
    }

    fun onReturnFromSettings() {
        if (_state.value.isReading || _state.value.wasWaitingForNfc) {
            _state.update { state ->
                state.copy(
                    isReading = false,
                    wasWaitingForNfc = state.isReading
                )
            }
        }
    }
}
