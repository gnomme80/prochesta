package com.prochesta.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Main Application class for Prochesta.
 * Annotated with @HiltAndroidApp to enable Hilt dependency injection.
 */
@HiltAndroidApp
class ProchestaApp : Application() {

    override fun onCreate() {
        super.onCreate()
        // Initialize any global app-level configurations here
    }
}
