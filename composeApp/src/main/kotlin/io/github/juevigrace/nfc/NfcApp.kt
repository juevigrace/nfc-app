package io.github.juevigrace.nfc

import android.app.Application
import io.github.juevigrace.nfc.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class NfcApp : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@NfcApp)
            androidLogger()
            modules(appModule())
        }
    }
}
