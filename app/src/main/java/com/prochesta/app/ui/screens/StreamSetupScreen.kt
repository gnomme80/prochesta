package com.prochesta.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.prochesta.app.R

/**
 * Stream setup screen - configure streaming platform and settings
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamSetupScreen(
    onNavigateBack: () -> Unit
) {
    var selectedPlatform by remember { mutableStateOf("YouTube") }
    var streamTitle by remember { mutableStateOf("") }
    var streamDescription by remember { mutableStateOf("") }
    var rtmpUrl by remember { mutableStateOf("") }
    var streamKey by remember { mutableStateOf("") }
    
    val platforms = listOf("YouTube", "Twitch", "Kick", "Custom RTMP")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.stream_setup_title)) },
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
            Text(
                text = stringResource(R.string.select_platform),
                style = MaterialTheme.typography.titleMedium
            )
            
            // Platform selection chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                platforms.forEach { platform ->
                    FilterChip(
                        selected = selectedPlatform == platform,
                        onClick = { selectedPlatform = platform },
                        label = { Text(platform) }
                    )
                }
            }
            
            Divider()
            
            // Stream configuration
            OutlinedTextField(
                value = streamTitle,
                onValueChange = { streamTitle = it },
                label = { Text(stringResource(R.string.stream_title)) },
                modifier = Modifier.fillMaxWidth()
            )
            
            OutlinedTextField(
                value = streamDescription,
                onValueChange = { streamDescription = it },
                label = { Text(stringResource(R.string.stream_description)) },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )
            
            // Show RTMP fields for custom platform or all platforms
            if (selectedPlatform == "Custom RTMP" || selectedPlatform != "YouTube") {
                OutlinedTextField(
                    value = rtmpUrl,
                    onValueChange = { rtmpUrl = it },
                    label = { Text(stringResource(R.string.rtmp_url)) },
                    placeholder = { Text("rtmp://...") },
                    modifier = Modifier.fillMaxWidth()
                )
                
                OutlinedTextField(
                    value = streamKey,
                    onValueChange = { streamKey = it },
                    label = { Text(stringResource(R.string.stream_key)) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            Button(
                onClick = { 
                    // TODO: Start streaming
                    onNavigateBack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = when (selectedPlatform) {
                    "YouTube" -> streamTitle.isNotBlank()
                    "Custom RTMP" -> rtmpUrl.isNotBlank() && streamKey.isNotBlank()
                    else -> rtmpUrl.isNotBlank() && streamKey.isNotBlank()
                }
            ) {
                Text(
                    text = stringResource(R.string.start_stream),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}
