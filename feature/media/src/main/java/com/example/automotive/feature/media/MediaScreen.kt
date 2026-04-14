package com.example.automotive.feature.media

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun MediaScreen(
    viewModel: MediaViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    MediaContent(
        uiState = uiState,
        onPlayPause = viewModel::playPause,
        onSeek = viewModel::seekTo
    )
}

@Composable
private fun MediaContent(
    uiState: MediaUiState,
    onPlayPause: () -> Unit,
    onSeek: (Float) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Media Player",
            style = MaterialTheme.typography.displayMedium
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Play/Pause Button
        IconButton(
            onClick = onPlayPause,
            modifier = Modifier.size(80.dp)
        ) {
            Icon(
                imageVector = if (uiState.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                contentDescription = if (uiState.isPlaying) "Pause" else "Play",
                modifier = Modifier.size(64.dp)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Progress Slider
        Slider(
            value = uiState.progress,
            onValueChange = onSeek,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 48.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (uiState.isPlaying) "Playing" else "Paused",
            style = MaterialTheme.typography.titleLarge
        )
    }
}
