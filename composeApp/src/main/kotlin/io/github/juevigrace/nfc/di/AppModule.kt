package io.github.juevigrace.nfc.di

import android.nfc.NfcAdapter
import io.github.juevigrace.nfc.data.NfcHandler
import io.github.juevigrace.nfc.data.NfcHandlerImpl
import io.github.juevigrace.nfc.presentation.viewmodel.AppViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

fun appModule(): Module {
    return module {
        single { NfcAdapter.getDefaultAdapter(get()) }

        singleOf(::NfcHandlerImpl) { bind<NfcHandler>() }

        viewModelOf(::AppViewModel)
    }
}
