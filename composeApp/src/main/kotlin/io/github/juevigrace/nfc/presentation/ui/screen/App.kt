package io.github.juevigrace.nfc.presentation.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import io.github.juevigrace.nfc.presentation.events.AppEvents
import io.github.juevigrace.nfc.presentation.ui.components.PermissionRequestComponent
import io.github.juevigrace.nfc.presentation.viewmodel.AppViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun App() {
    val viewModel: AppViewModel = koinViewModel()

    PermissionRequestComponent(

    ) { granted ->
        if (granted) {
            viewModel.onEvent(AppEvents.OnPermissionGranted)
        } else {
            viewModel.onEvent(AppEvents.OnPermissionDenied)
        }
    }

    MaterialTheme {
        Scaffold { innerPadding ->
            Box(
                modifier = Modifier.padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
            }
        }
    }
}
