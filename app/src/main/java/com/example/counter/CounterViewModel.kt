package com.example.counter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * CounterState data class:
 * Defines all UI states for the counter.
 */
data class CounterState(
    val count: Int = 0,
    val isAutoMode: Boolean = false,
    val interval: Long = 3000L
)

/**
 * CounterViewModel:
 * The core logic layer of the application, responsible for:
 * - Managing the counter state (+1 / -1 / Reset)
 * - Handling auto-increment logic (implemented via coroutines)
 * - Maintaining unidirectional data flow (StateFlow)
 */
class CounterViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CounterState())
    val uiState: StateFlow<CounterState> = _uiState

    private var autoJobRunning = false

    // +1
    fun increment() {
        _uiState.value = _uiState.value.copy(count = _uiState.value.count + 1)
    }

    // -1
    fun decrement() {
        _uiState.value = _uiState.value.copy(count = _uiState.value.count - 1)
    }

    // Reset
    fun reset() {
        _uiState.value = _uiState.value.copy(count = 0)
    }

    // Switch to automatic mode
    fun toggleAutoMode() {
        val current = _uiState.value
        val newState = current.copy(isAutoMode = !current.isAutoMode)
        _uiState.value = newState

        if (newState.isAutoMode && !autoJobRunning) startAutoIncrement()
    }

    // Start the background coroutine, automatically add 1 every interval
    private fun startAutoIncrement() {
        autoJobRunning = true
        viewModelScope.launch {
            while (_uiState.value.isAutoMode) {
                delay(_uiState.value.interval)
                _uiState.value = _uiState.value.copy(count = _uiState.value.count + 1)
            }
            autoJobRunning = false
        }
    }

    // Update the auto-acceleration interval (from the settings page)
    fun updateInterval(newInterval: Long) {
        _uiState.value = _uiState.value.copy(interval = newInterval)
    }
}
