package com.prochesta.app.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

/**
 * Repository for managing app and stream settings using DataStore
 */
@Singleton
class SettingsRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val dataStore = context.dataStore

    companion object {
        // Video Settings
        val RESOLUTION = stringPreferencesKey("resolution")
        val BITRATE = intPreferencesKey("bitrate")
        val FPS = intPreferencesKey("fps")

        // Audio Settings
        val ENABLE_MICROPHONE = booleanPreferencesKey("enable_microphone")
        val MIC_VOLUME = floatPreferencesKey("mic_volume")
        val GAME_AUDIO_VOLUME = floatPreferencesKey("game_audio_volume")

        // Stream Settings
        val RTMP_URL = stringPreferencesKey("rtmp_url")
        val STREAM_KEY = stringPreferencesKey("stream_key")
        val LAST_PLATFORM = stringPreferencesKey("last_platform")
    }

    // Video Settings
    val resolution: Flow<String> = dataStore.data.map { preferences ->
        preferences[RESOLUTION] ?: "1080p"
    }

    suspend fun setResolution(value: String) {
        dataStore.edit { preferences ->
            preferences[RESOLUTION] = value
        }
    }

    val bitrate: Flow<Int> = dataStore.data.map { preferences ->
        preferences[BITRATE] ?: 4500
    }

    suspend fun setBitrate(value: Int) {
        dataStore.edit { preferences ->
            preferences[BITRATE] = value
        }
    }

    val fps: Flow<Int> = dataStore.data.map { preferences ->
        preferences[FPS] ?: 30
    }

    suspend fun setFps(value: Int) {
        dataStore.edit { preferences ->
            preferences[FPS] = value
        }
    }

    // Audio Settings
    val enableMicrophone: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[ENABLE_MICROPHONE] ?: true
    }

    suspend fun setEnableMicrophone(value: Boolean) {
        dataStore.edit { preferences ->
            preferences[ENABLE_MICROPHONE] = value
        }
    }

    val micVolume: Flow<Float> = dataStore.data.map { preferences ->
        preferences[MIC_VOLUME] ?: 0.8f
    }

    suspend fun setMicVolume(value: Float) {
        dataStore.edit { preferences ->
            preferences[MIC_VOLUME] = value
        }
    }

    val gameAudioVolume: Flow<Float> = dataStore.data.map { preferences ->
        preferences[GAME_AUDIO_VOLUME] ?: 0.7f
    }

    suspend fun setGameAudioVolume(value: Float) {
        dataStore.edit { preferences ->
            preferences[GAME_AUDIO_VOLUME] = value
        }
    }

    // Stream Settings
    val rtmpUrl: Flow<String> = dataStore.data.map { preferences ->
        preferences[RTMP_URL] ?: ""
    }

    suspend fun setRtmpUrl(value: String) {
        dataStore.edit { preferences ->
            preferences[RTMP_URL] = value
        }
    }

    val streamKey: Flow<String> = dataStore.data.map { preferences ->
        preferences[STREAM_KEY] ?: ""
    }

    suspend fun setStreamKey(value: String) {
        dataStore.edit { preferences ->
            preferences[STREAM_KEY] = value
        }
    }

    val lastPlatform: Flow<String> = dataStore.data.map { preferences ->
        preferences[LAST_PLATFORM] ?: "YouTube"
    }

    suspend fun setLastPlatform(value: String) {
        dataStore.edit { preferences ->
            preferences[LAST_PLATFORM] = value
        }
    }
}
