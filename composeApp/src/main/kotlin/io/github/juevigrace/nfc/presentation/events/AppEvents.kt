package io.github.juevigrace.nfc.presentation.events

sealed interface AppEvents {
    data object OnRead : AppEvents
    data object OnWrite : AppEvents
    data object OnPermissionGranted : AppEvents
    data object OnPermissionDenied : AppEvents
    data object OnOpenNfcSettings : AppEvents
}
