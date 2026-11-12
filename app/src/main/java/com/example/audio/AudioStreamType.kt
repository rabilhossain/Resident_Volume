package com.example.audio

import android.media.AudioManager
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.RingVolume
import androidx.compose.ui.graphics.vector.ImageVector

enum class AudioStreamType(
    val streamType: Int,
    val label: String,
    val icon: ImageVector,
    val description: String
) {
    MUSIC(
        streamType = AudioManager.STREAM_MUSIC,
        label = "Media",
        icon = Icons.Default.MusicNote,
        description = "Music, videos, games & web audio"
    ),
    RING(
        streamType = AudioManager.STREAM_RING,
        label = "Ringtone",
        icon = Icons.Default.RingVolume,
        description = "Incoming call ringtone"
    ),
    ALARM(
        streamType = AudioManager.STREAM_ALARM,
        label = "Alarm",
        icon = Icons.Default.Alarm,
        description = "Clock and timer alarms"
    ),
    NOTIFICATION(
        streamType = AudioManager.STREAM_NOTIFICATION,
        label = "Notifications",
        icon = Icons.Default.Notifications,
        description = "Message and alert notifications"
    ),
    VOICE_CALL(
        streamType = AudioManager.STREAM_VOICE_CALL,
        label = "Call",
        icon = Icons.Default.Phone,
        description = "Voice call earpiece & speaker"
    ),
    SYSTEM(
        streamType = AudioManager.STREAM_SYSTEM,
        label = "System",
        icon = Icons.AutoMirrored.Filled.VolumeUp,
        description = "Touch sounds and keyboard feedback"
    )
}
