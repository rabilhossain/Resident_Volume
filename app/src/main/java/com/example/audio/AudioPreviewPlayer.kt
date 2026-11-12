package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioManager
import android.media.MediaPlayer
import android.util.Log
import com.example.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

/**
 * Plays the bundled "Lost Woods" audio clip (res/raw/lost_woods.m4a) in a seamless loop
 * on the selected Android audio stream so the user can audition volume levels smoothly.
 */
class AudioPreviewPlayer {

    private val lock = Any()
    @Volatile
    private var mediaPlayer: MediaPlayer? = null
    private var playbackJob: Job? = null
    @Volatile
    private var isPlaying = false
    private var activeStream: AudioStreamType = AudioStreamType.MUSIC

    fun start(
        context: Context,
        streamType: AudioStreamType = AudioStreamType.MUSIC,
        scope: CoroutineScope
    ) {
        synchronized(lock) {
            if (isPlaying && activeStream == streamType) return
            stopLocked()
            isPlaying = true
            activeStream = streamType
        }

        val appContext = context.applicationContext
        playbackJob = scope.launch(Dispatchers.IO) {
            var player: MediaPlayer? = null
            try {
                val attrs = buildAudioAttributes(streamType)
                val afd = appContext.resources.openRawResourceFd(R.raw.lost_woods)
                    ?: throw IllegalStateException("Missing R.raw.lost_woods")

                val mp = MediaPlayer()
                player = mp
                mp.setAudioAttributes(attrs)
                afd.use {
                    mp.setDataSource(it.fileDescriptor, it.startOffset, it.length)
                }
                mp.isLooping = true
                mp.setVolume(1f, 1f)
                mp.prepare()

                synchronized(lock) {
                    if (!isPlaying || !isActive) {
                        mp.release()
                        return@launch
                    }
                    mediaPlayer = mp
                    mp.start()
                }
            } catch (e: Exception) {
                Log.e("AudioPreviewPlayer", "Lost Woods playback error", e)
                try {
                    player?.release()
                } catch (_: Exception) {}
                synchronized(lock) {
                    if (mediaPlayer === player) mediaPlayer = null
                    isPlaying = false
                }
            }
        }
    }

    fun switchStreamIfPlaying(
        context: Context,
        streamType: AudioStreamType,
        scope: CoroutineScope
    ) {
        val shouldRestart = synchronized(lock) {
            isPlaying && activeStream != streamType
        }
        if (shouldRestart) {
            start(context, streamType, scope)
        }
    }

    fun stop() {
        synchronized(lock) {
            stopLocked()
        }
    }

    private fun stopLocked() {
        isPlaying = false
        playbackJob?.cancel()
        playbackJob = null
        val mp = mediaPlayer
        mediaPlayer = null
        if (mp != null) {
            try {
                if (mp.isPlaying) {
                    mp.stop()
                }
            } catch (_: Exception) {}
            try {
                mp.release()
            } catch (_: Exception) {}
        }
    }

    fun isCurrentlyPlaying(): Boolean = isPlaying

    private fun buildAudioAttributes(stream: AudioStreamType): AudioAttributes {
        val builder = AudioAttributes.Builder()
        when (stream) {
            AudioStreamType.MUSIC -> builder
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
            AudioStreamType.RING -> builder
                .setUsage(AudioAttributes.USAGE_NOTIFICATION_RINGTONE)
                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
            AudioStreamType.ALARM -> builder
                .setUsage(AudioAttributes.USAGE_ALARM)
                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
            AudioStreamType.NOTIFICATION -> builder
                .setUsage(AudioAttributes.USAGE_NOTIFICATION)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            AudioStreamType.VOICE_CALL -> builder
                .setUsage(AudioAttributes.USAGE_VOICE_COMMUNICATION)
                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
            AudioStreamType.SYSTEM -> builder
                .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
        }
        return builder.build()
    }
}
