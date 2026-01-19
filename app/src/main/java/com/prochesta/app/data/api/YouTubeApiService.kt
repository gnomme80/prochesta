package com.prochesta.app.data.api

import retrofit2.http.*

/**
 * Retrofit interface for YouTube Data API v3
 * Documentation: https://developers.google.com/youtube/v3/live/docs
 */
interface YouTubeApiService {

    /**
     * List live broadcasts
     */
    @GET("youtube/v3/liveBroadcasts")
    suspend fun getBroadcasts(
        @Query("part") part: String = "snippet,status,contentDetails",
        @Query("broadcastStatus") status: String = "all",
        @Query("maxResults") maxResults: Int = 10
    ): BroadcastListResponse

    /**
     * Create a new live broadcast
     */
    @POST("youtube/v3/liveBroadcasts")
    suspend fun createBroadcast(
        @Query("part") part: String = "snippet,status,contentDetails",
        @Body broadcast: BroadcastRequest
    ): Broadcast

    /**
     * Create a new live stream
     */
    @POST("youtube/v3/liveStreams")
    suspend fun createStream(
        @Query("part") part: String = "snippet,cdn",
        @Body stream: StreamRequest
    ): LiveStream

    /**
     * Bind a broadcast to a stream
     */
    @POST("youtube/v3/liveBroadcasts/bind")
    suspend fun bindBroadcast(
        @Query("id") broadcastId: String,
        @Query("part") part: String = "id,contentDetails",
        @Query("streamId") streamId: String
    ): Broadcast

    /**
     * Transition broadcast status (e.g., to "live")
     */
    @POST("youtube/v3/liveBroadcasts/transition")
    suspend fun transitionBroadcast(
        @Query("broadcastStatus") status: String,
        @Query("id") broadcastId: String,
        @Query("part") part: String = "id,status"
    ): Broadcast
}

// Data models for YouTube API
data class BroadcastListResponse(
    val items: List<Broadcast>
)

data class Broadcast(
    val id: String,
    val snippet: BroadcastSnippet?,
    val status: BroadcastStatus?,
    val contentDetails: ContentDetails?
)

data class BroadcastSnippet(
    val title: String,
    val description: String?,
    val scheduledStartTime: String?
)

data class BroadcastStatus(
    val lifeCycleStatus: String,
    val privacyStatus: String
)

data class ContentDetails(
    val boundStreamId: String?
)

data class BroadcastRequest(
    val snippet: BroadcastSnippet,
    val status: BroadcastStatus
)

data class LiveStream(
    val id: String,
    val snippet: StreamSnippet?,
    val cdn: CdnSettings?
)

data class StreamSnippet(
    val title: String,
    val description: String?
)

data class CdnSettings(
    val ingestionInfo: IngestionInfo?
)

data class IngestionInfo(
    val streamName: String?,
    val ingestionAddress: String?
)

data class StreamRequest(
    val snippet: StreamSnippet,
    val cdn: CdnSettingsRequest
)

data class CdnSettingsRequest(
    val frameRate: String = "30fps",
    val resolution: String = "1080p",
    val ingestionType: String = "rtmp"
)
