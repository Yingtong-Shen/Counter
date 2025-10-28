package com.example.counter

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * CounterScreen is the main interface of the app, displaying the counter value, automatic mode status, action buttons, and settings entry.
 * Using Compose's responsive UI architecture, ViewModel manages all state.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CounterScreen(
    viewModel: CounterViewModel = viewModel(),
    onOpenSettings: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Counter++") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Count: ${uiState.count}", style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(16.dp))
            Text("Auto Mode: ${if (uiState.isAutoMode) "ON" else "OFF"}")

            Spacer(modifier = Modifier.height(32.dp))

            // Action buttons
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = { viewModel.decrement() }) { Text("-1") }
                Button(onClick = { viewModel.reset() }) { Text("Reset") }
                Button(onClick = { viewModel.increment() }) { Text("+1") }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Automatic mode button
            Button(onClick = { viewModel.toggleAutoMode() }) {
                Text(if (uiState.isAutoMode) "Stop Auto" else "Start Auto")
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Settings Button
            OutlinedButton(onClick = onOpenSettings) {
                Text("Settings (Interval: ${uiState.interval / 1000}s)")
            }
        }
    }
}
