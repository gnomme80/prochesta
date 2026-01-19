package com.prochesta.app.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Binder
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.pedro.rtmp.utils.ConnectCheckerRtmp
import com.pedro.rtplibrary.rtmp.RtmpDisplay
import com.prochesta.app.MainActivity
import com.prochesta.app.R
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Foreground service responsible for handling media projection and streaming.
 * Implements ConnectCheckerRtmp to receive streaming callbacks from RootEncoder.
 */
@AndroidEntryPoint
class StreamService : Service(), ConnectCheckerRtmp {

    private var rtmpDisplay: RtmpDisplay? = null
    private val binder = LocalBinder()

    private val _streamState = MutableStateFlow(StreamState.IDLE)
    val streamState: StateFlow<StreamState> = _streamState.asStateFlow()

    private val _connectionStatus = MutableStateFlow<String>("")
    val connectionStatus: StateFlow<String> = _connectionStatus.asStateFlow()

    inner class LocalBinder : Binder() {
        fun getService(): StreamService = this@StreamService
    }

    override fun onBind(intent: Intent?): IBinder = binder

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
        // Initialize RtmpDisplay here when we add MediaProjection support
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val notification = createForegroundNotification()
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            startForeground(
                NOTIFICATION_ID,
                notification,
                ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PROJECTION or
                        ServiceInfo.FOREGROUND_SERVICE_TYPE_MICROPHONE
            )
        } else {
            startForeground(NOTIFICATION_ID, notification)
        }

        return START_NOT_STICKY
    }

    /**
     * Prepares and starts streaming to the provided RTMP endpoint
     */
    fun startStreaming(endpoint: String, streamKey: String) {
        val fullUrl = if (streamKey.isNotEmpty()) "$endpoint/$streamKey" else endpoint
        
        // TODO: Implement actual streaming logic with RtmpDisplay
        // This requires MediaProjection permission and setup
        _streamState.value = StreamState.CONNECTING
        _connectionStatus.value = "Connecting to $fullUrl"
        
        // Placeholder for actual implementation
        // rtmpDisplay?.startStream(fullUrl)
    }

    /**
     * Stops the current stream
     */
    fun stopStreaming() {
        rtmpDisplay?.stopStream()
        _streamState.value = StreamState.IDLE
        _connectionStatus.value = "Stream stopped"
    }

    /**
     * Starts recording to a local file
     */
    fun startRecording(path: String) {
        // TODO: Implement recording logic
        // rtmpDisplay?.startRecord(path)
    }

    /**
     * Stops recording
     */
    fun stopRecording() {
        // TODO: Implement recording logic
        // rtmpDisplay?.stopRecord()
    }

    override fun onDestroy() {
        super.onDestroy()
        stopStreaming()
        rtmpDisplay?.release()
    }

    // ConnectCheckerRtmp implementation
    override fun onAuthErrorRtmp() {
        _streamState.value = StreamState.ERROR
        _connectionStatus.value = "Authentication error"
    }

    override fun onAuthSuccessRtmp() {
        _streamState.value = StreamState.STREAMING
        _connectionStatus.value = "Authenticated successfully"
    }

    override fun onConnectionFailedRtmp(reason: String) {
        _streamState.value = StreamState.ERROR
        _connectionStatus.value = "Connection failed: $reason"
    }

    override fun onConnectionStartedRtmp(rtmpUrl: String) {
        _streamState.value = StreamState.CONNECTING
        _connectionStatus.value = "Connection started: $rtmpUrl"
    }

    override fun onConnectionSuccessRtmp() {
        _streamState.value = StreamState.STREAMING
        _connectionStatus.value = "Connected successfully"
    }

    override fun onDisconnectRtmp() {
        _streamState.value = StreamState.IDLE
        _connectionStatus.value = "Disconnected"
    }

    override fun onNewBitrateRtmp(bitrate: Long) {
        // Update bitrate information
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Stream Service",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Prochesta streaming service"
            }
            
            val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    private fun createForegroundNotification(): Notification {
        val intent = Intent(this, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Prochesta")
            .setContentText("Stream service is running")
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentIntent(pendingIntent)
            .setOngoing(true)
            .build()
    }

    companion object {
        private const val CHANNEL_ID = "prochesta_stream_channel"
        private const val NOTIFICATION_ID = 1001
    }
}

/**
 * Enum representing the current state of the stream
 */
enum class StreamState {
    IDLE,
    CONNECTING,
    STREAMING,
    ERROR
}
