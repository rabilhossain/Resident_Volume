package com.example.audio

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.database.ContentObserver
import android.media.AudioManager
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.roundToInt

data class VolumeState(
    val streamType: AudioStreamType = AudioStreamType.MUSIC,
    val currentVolume: Int = 0,
    val minVolume: Int = 0,
    val maxVolume: Int = 15,
    val percent: Int = 0, // 0 - 100 (100 precision steps)
    val isMuted: Boolean = false
)

class VolumeManager(private val context: Context) {

    private val audioManager = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager

    private val _volumeState = MutableStateFlow(VolumeState())
    val volumeState: StateFlow<VolumeState> = _volumeState.asStateFlow()

    private var activeStream = AudioStreamType.MUSIC
    private var lastNonZeroPercent = 50

    private val contentObserver = object : ContentObserver(Handler(Looper.getMainLooper())) {
        override fun onChange(selfChange: Boolean) {
            super.onChange(selfChange)
            refreshCurrentVolume()
        }
    }

    private val volumeReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            refreshCurrentVolume()
        }
    }

    private var isObserving = false

    init {
        refreshCurrentVolume()
    }

    fun startListening() {
        if (isObserving) return
        isObserving = true

        try {
            context.contentResolver.registerContentObserver(
                Settings.System.CONTENT_URI,
                true,
                contentObserver
            )
        } catch (_: Exception) {}

        try {
            val filter = IntentFilter().apply {
                addAction("android.media.VOLUME_CHANGED_ACTION")
                addAction(AudioManager.RINGER_MODE_CHANGED_ACTION)
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                context.registerReceiver(volumeReceiver, filter, Context.RECEIVER_NOT_EXPORTED)
            } else {
                context.registerReceiver(volumeReceiver, filter)
            }
        } catch (_: Exception) {}

        refreshCurrentVolume()
    }

    fun stopListening() {
        if (!isObserving) return
        isObserving = false

        try {
            context.contentResolver.unregisterContentObserver(contentObserver)
        } catch (_: Exception) {}

        try {
            context.unregisterReceiver(volumeReceiver)
        } catch (_: Exception) {}
    }

    fun selectStream(streamType: AudioStreamType) {
        activeStream = streamType
        refreshCurrentVolume()
    }

    fun getActiveStream(): AudioStreamType = activeStream

    fun refreshCurrentVolume() {
        val stream = activeStream.streamType
        val max = audioManager.getStreamMaxVolume(stream).coerceAtLeast(1)
        val min = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            audioManager.getStreamMinVolume(stream)
        } else {
            0
        }
        val current = audioManager.getStreamVolume(stream)
        val percent = readPreservedPercent(context, audioManager, stream, min, max, current)

        if (percent > 0) {
            lastNonZeroPercent = percent
        }

        val isMuted = percent == 0 || (current == min && percent == 0)

        _volumeState.value = VolumeState(
            streamType = activeStream,
            currentVolume = current,
            minVolume = min,
            maxVolume = max,
            percent = percent,
            isMuted = isMuted
        )
    }

    fun setVolumePercent(percent: Int, flags: Int = 0) {
        val clampedPercent = percent.coerceIn(0, 100)
        val stream = activeStream.streamType
        val max = audioManager.getStreamMaxVolume(stream).coerceAtLeast(1)
        val min = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            audioManager.getStreamMinVolume(stream)
        } else {
            0
        }
        val targetVolume = writeExactPercent(context, audioManager, stream, min, max, clampedPercent, flags)

        if (clampedPercent > 0) {
            lastNonZeroPercent = clampedPercent
        }

        _volumeState.value = VolumeState(
            streamType = activeStream,
            currentVolume = targetVolume,
            minVolume = min,
            maxVolume = max,
            percent = clampedPercent,
            isMuted = clampedPercent == 0
        )
    }

    fun stepVolumePercent(deltaPercent: Int, flags: Int = 0) {
        val target = (_volumeState.value.percent + deltaPercent).coerceIn(0, 100)
        setVolumePercent(target, flags)
    }

    fun toggleMute() {
        val current = _volumeState.value
        if (current.isMuted) {
            setVolumePercent(if (lastNonZeroPercent > 0) lastNonZeroPercent else 50)
        } else {
            setVolumePercent(0)
        }
    }

    fun stepVolume(deltaSteps: Int) {
        val stream = activeStream.streamType
        val max = audioManager.getStreamMaxVolume(stream).coerceAtLeast(1)
        val min = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            audioManager.getStreamMinVolume(stream)
        } else {
            0
        }
        val current = audioManager.getStreamVolume(stream)
        val next = (current + deltaSteps).coerceIn(min, max)
        val range = (max - min).coerceAtLeast(1)
        val nextPercent = (((next - min).toFloat() / range) * 100f).roundToInt().coerceIn(0, 100)
        try {
            audioManager.setStreamVolume(stream, next, 0)
        } catch (_: Exception) {}
        saveExactPercent(context, stream, nextPercent, next)
        refreshCurrentVolume()
    }

    companion object {
        const val PREFS_NAME = "resident_volume_prefs"
        private const val KEY_EXACT_PCT_PREFIX = "exact_percent_"
        private const val KEY_HW_STEP_PREFIX = "mapped_hw_step_"

        fun getExactPercent(context: Context, streamType: Int = AudioManager.STREAM_MUSIC): Int {
            val audioManager = context.getSystemService(Context.AUDIO_SERVICE) as? AudioManager ?: return 50
            val max = audioManager.getStreamMaxVolume(streamType).coerceAtLeast(1)
            val min = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                audioManager.getStreamMinVolume(streamType)
            } else {
                0
            }
            val current = audioManager.getStreamVolume(streamType)
            return readPreservedPercent(context, audioManager, streamType, min, max, current)
        }

        fun setExactPercent(
            context: Context,
            percent: Int,
            streamType: Int = AudioManager.STREAM_MUSIC,
            flags: Int = 0
        ): Int {
            val audioManager = context.getSystemService(Context.AUDIO_SERVICE) as? AudioManager ?: return percent.coerceIn(0, 100)
            val max = audioManager.getStreamMaxVolume(streamType).coerceAtLeast(1)
            val min = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                audioManager.getStreamMinVolume(streamType)
            } else {
                0
            }
            val clamped = percent.coerceIn(0, 100)
            writeExactPercent(context, audioManager, streamType, min, max, clamped, flags)
            return clamped
        }

        fun stepExactPercent(
            context: Context,
            deltaPercent: Int,
            streamType: Int = AudioManager.STREAM_MUSIC,
            flags: Int = 0
        ): Int {
            val cur = getExactPercent(context, streamType)
            val next = (cur + deltaPercent).coerceIn(0, 100)
            return setExactPercent(context, next, streamType, flags)
        }

        private val lastKnownHw = java.util.concurrent.ConcurrentHashMap<Int, Int>()

        private fun readPreservedPercent(
            context: Context,
            audioManager: AudioManager,
            stream: Int,
            min: Int,
            max: Int,
            currentHw: Int
        ): Int {
            lastKnownHw[stream] = currentHw
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val savedExact = prefs.getInt(KEY_EXACT_PCT_PREFIX + stream, -1)
            val savedHw = prefs.getInt(KEY_HW_STEP_PREFIX + stream, -1)
            if (savedExact in 0..100 && savedHw == currentHw) {
                return savedExact
            }
            val range = (max - min).coerceAtLeast(1)
            val derived = (((currentHw - min).toFloat() / range) * 100f).roundToInt().coerceIn(0, 100)
            saveExactPercent(context, stream, derived, currentHw)
            return derived
        }

        private fun writeExactPercent(
            context: Context,
            audioManager: AudioManager,
            stream: Int,
            min: Int,
            max: Int,
            clampedPercent: Int,
            flags: Int
        ): Int {
            val range = (max - min).coerceAtLeast(1)
            val targetHw = if (clampedPercent == 0) {
                min
            } else {
                val scaled = min + ((clampedPercent / 100f) * range).roundToInt()
                scaled.coerceIn((min + 1).coerceAtMost(max), max)
            }

            // Persist exact 0..100 BEFORE calling setStreamVolume so the immediate system
            // VOLUME_CHANGED_ACTION broadcast reads the preserved 100-step value cleanly.
            saveExactPercent(context, stream, clampedPercent, targetHw)

            // Only issue Binder IPC setStreamVolume when hardware step actually changes (or flags != 0)
            val prevHw = lastKnownHw[stream]
            if (prevHw != targetHw || flags != 0) {
                lastKnownHw[stream] = targetHw
                try {
                    audioManager.setStreamVolume(stream, targetHw, flags)
                    val actualHw = audioManager.getStreamVolume(stream)
                    lastKnownHw[stream] = actualHw
                    if (actualHw != targetHw) {
                        saveExactPercent(
                            context,
                            stream,
                            if (actualHw == min && clampedPercent > 0) 0 else clampedPercent,
                            actualHw
                        )
                        return actualHw
                    }
                } catch (_: Exception) {}
            }

            return targetHw
        }

        private fun saveExactPercent(context: Context, stream: Int, percent: Int, hwStep: Int) {
            val clamped = percent.coerceIn(0, 100)
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            if (prefs.getInt(KEY_EXACT_PCT_PREFIX + stream, -1) == clamped &&
                prefs.getInt(KEY_HW_STEP_PREFIX + stream, -1) == hwStep
            ) {
                return
            }
            prefs.edit()
                .putInt(KEY_EXACT_PCT_PREFIX + stream, clamped)
                .putInt(KEY_HW_STEP_PREFIX + stream, hwStep)
                .apply()
        }
    }
}
