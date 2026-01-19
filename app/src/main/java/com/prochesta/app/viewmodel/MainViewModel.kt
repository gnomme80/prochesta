package com.prochesta.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the main home screen
 */
@HiltViewModel
class MainViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        loadRecentStreams()
    }

    private fun loadRecentStreams() {
        viewModelScope.launch {
            // TODO: Load recent streams from repository
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                recentStreams = emptyList()
            )
        }
    }

    fun refreshStreams() {
        _uiState.value = _uiState.value.copy(isLoading = true)
        loadRecentStreams()
    }
}

/**
 * UI state for the main screen
 */
data class MainUiState(
    val isLoading: Boolean = true,
    val recentStreams: List<StreamInfo> = emptyList(),
    val error: String? = null
)

/**
 * Data class representing stream information
 */
data class StreamInfo(
    val id: String,
    val title: String,
    val platform: String,
    val timestamp: Long,
    val duration: Long
)
