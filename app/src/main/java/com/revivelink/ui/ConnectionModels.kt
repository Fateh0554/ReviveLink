package com.revivelink.ui

enum class ConnectionMode {
    WIFI,
    USB
}

data class StreamQualityPreset(
    val title: String,
    val subtitle: String,
    val badge: String = "",
    val maxSize: Int,
    val bitRate: Int,
    val maxFps: Int,
    val isZeroLag: Boolean = false,
    val codec: String = "h264"
)

val DefaultQualityPresets = listOf(
    StreamQualityPreset(
        title = "Low Latency",
        subtitle = "720p • 60 FPS • H.264",
        badge = "⚡ FAST",
        maxSize = 720,
        bitRate = 4_000_000,
        maxFps = 60,
        isZeroLag = true,
        codec = "h264"
    ),
    StreamQualityPreset(
        title = "Balanced",
        subtitle = "1080p • 30 FPS • H.264",
        badge = "⚖ BALANCED",
        maxSize = 1080,
        bitRate = 6_000_000,
        maxFps = 30,
        codec = "h264"
    ),
    StreamQualityPreset(
        title = "High Quality",
        subtitle = "1080p • 60 FPS • H.265",
        badge = "🎥 QUALITY",
        maxSize = 1080,
        bitRate = 8_000_000,
        maxFps = 60,
        codec = "h265"
    ),
    StreamQualityPreset(
        title = "Custom",
        subtitle = "Manual stream settings",
        badge = "⚙ CUSTOM",
        maxSize = 1280,
        bitRate = 8_000_000,
        maxFps = 30,
        codec = "h264"
    )
)
