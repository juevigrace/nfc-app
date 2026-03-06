package io.github.juevigrace.nfc.presentation.viewmodel

import androidx.lifecycle.ViewModel
import io.github.juevigrace.nfc.presentation.events.AppEvents
import io.github.juevigrace.nfc.presentation.state.AppState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AppViewModel : ViewModel(){
    private val _state = MutableStateFlow(AppState())
    val state: StateFlow<AppState> =  _state.asStateFlow()

    fun onEvent(event: AppEvents){
        when(event){
            AppEvents.OnPermissionGranted -> TODO()
            AppEvents.OnRead -> TODO()
            AppEvents.OnWrite -> TODO()
        }
    }
}
