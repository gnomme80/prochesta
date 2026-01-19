package com.prochesta.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.prochesta.app.R

/**
 * Settings screen - configure app and stream settings
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit
) {
    var selectedResolution by remember { mutableStateOf("1080p") }
    var bitrate by remember { mutableStateOf("4500") }
    var fps by remember { mutableStateOf("30") }
    var enableMicrophone by remember { mutableStateOf(true) }
    var micVolume by remember { mutableStateOf(0.8f) }
    var gameAudioVolume by remember { mutableStateOf(0.7f) }
    
    val resolutions = listOf("720p", "1080p", "1440p", "4K")
    val fpsOptions = listOf("30", "60")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.settings_title)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Video Settings Section
            Text(
                text = stringResource(R.string.video_settings),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Resolution
                    Column {
                        Text(
                            text = stringResource(R.string.resolution),
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            resolutions.forEach { resolution ->
                                FilterChip(
                                    selected = selectedResolution == resolution,
                                    onClick = { selectedResolution = resolution },
                                    label = { Text(resolution) }
                                )
                            }
                        }
                    }
                    
                    // Bitrate
                    OutlinedTextField(
                        value = bitrate,
                        onValueChange = { bitrate = it },
                        label = { Text(stringResource(R.string.bitrate)) },
                        suffix = { Text("kbps") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    
                    // FPS
                    Column {
                        Text(
                            text = stringResource(R.string.fps),
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            fpsOptions.forEach { fpsOption ->
                                FilterChip(
                                    selected = fps == fpsOption,
                                    onClick = { fps = fpsOption },
                                    label = { Text("$fpsOption fps") }
                                )
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Audio Settings Section
            Text(
                text = stringResource(R.string.audio_settings),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Enable Microphone
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(R.string.enable_microphone),
                            style = MaterialTheme.typography.titleMedium
                        )
                        Switch(
                            checked = enableMicrophone,
                            onCheckedChange = { enableMicrophone = it }
                        )
                    }
                    
                    // Mic Volume
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = stringResource(R.string.mic_volume),
                                style = MaterialTheme.typography.bodyLarge
                            )
                            Text(
                                text = "${(micVolume * 100).toInt()}%",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Slider(
                            value = micVolume,
                            onValueChange = { micVolume = it },
                            enabled = enableMicrophone
                        )
                    }
                    
                    // Game Audio Volume
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = stringResource(R.string.game_audio_volume),
                                style = MaterialTheme.typography.bodyLarge
                            )
                            Text(
                                text = "${(gameAudioVolume * 100).toInt()}%",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Slider(
                            value = gameAudioVolume,
                            onValueChange = { gameAudioVolume = it }
                        )
                    }
                }
            }
        }
    }
}
