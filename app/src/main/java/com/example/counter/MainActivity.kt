package com.example.counter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * It is responsible for loading the interface in the Compose environment, managing page switching (main page and settings page),
 * and maintaining a shared CounterViewModel instance.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: CounterViewModel = viewModel()
            var showSettings by remember { mutableStateOf(false) }

            if (showSettings) {
                SettingsScreen(
                    viewModel = viewModel,
                    onBack = { showSettings = false }
                )
            } else {
                CounterScreen(
                    viewModel = viewModel,
                    onOpenSettings = { showSettings = true }
                )
            }
        }
    }
}
