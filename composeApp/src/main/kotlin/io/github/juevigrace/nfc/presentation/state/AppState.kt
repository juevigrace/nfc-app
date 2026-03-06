package io.github.juevigrace.nfc.presentation.state

data class AppState(
    val hasPermission: Boolean = false,
    val nfcData: String? = null,
    val isReading: Boolean = false,
    val isNfcEnabled: Boolean = false,
    val wasWaitingForNfc: Boolean = false,
    val errorMessage: String? = null
)
