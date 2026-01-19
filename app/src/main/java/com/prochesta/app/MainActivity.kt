package com.prochesta.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.prochesta.app.ui.navigation.ProchestaNavigation
import com.prochesta.app.ui.theme.ProchestaTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main Activity for Prochesta app.
 * Sets up Jetpack Compose UI and navigation.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ProchestaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ProchestaNavigation()
                }
            }
        }
    }
}
