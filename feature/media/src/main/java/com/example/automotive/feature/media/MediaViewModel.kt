package com.example.automotive.feature.media

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

data class MediaUiState(
    val isPlaying: Boolean = false,
    val currentTrack: String = "",
    val progress: Float = 0f,
    val isLoading: Boolean = false
)

@HiltViewModel
class MediaViewModel @Inject constructor(
    // Inject use cases here
) : ViewModel() {

    private val _uiState = MutableStateFlow(MediaUiState())
    val uiState: StateFlow<MediaUiState> = _uiState.asStateFlow()

    init {
        Timber.d("MediaViewModel initialized")
    }

    fun playPause() {
        viewModelScope.launch {
            val currentState = _uiState.value
            _uiState.value = currentState.copy(isPlaying = !currentState.isPlaying)
            Timber.d("Play/Pause toggled: ${_uiState.value.isPlaying}")
        }
    }

    fun seekTo(position: Float) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(progress = position)
            Timber.d("Seek to: $position")
        }
    }
}
