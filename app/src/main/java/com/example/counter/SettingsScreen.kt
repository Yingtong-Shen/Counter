package com.example.counter

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * SettingsScreen is the "settings screen" interface.
 * The user can modify the auto-increment interval (in milliseconds).
 * When the "Save & Back" button is clicked, the interval value in the ViewModel is updated and the main interface is returned.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: CounterViewModel = viewModel(),
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    var newInterval by remember { mutableStateOf(uiState.interval.toString()) }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Settings") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Set Auto Increment Interval (ms):")
            OutlinedTextField(
                value = newInterval,
                onValueChange = { newInterval = it },
                label = { Text("Interval in milliseconds") }
            )

            Button(onClick = {
                newInterval.toLongOrNull()?.let {
                    viewModel.updateInterval(it)
                    onBack()
                }
            }) {
                Text("Save & Back")
            }
        }
    }
}
