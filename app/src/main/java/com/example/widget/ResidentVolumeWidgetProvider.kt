package com.example.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.media.AudioManager
import android.os.Build
import android.widget.RemoteViews
import com.example.R
import com.example.audio.VolumeManager
import com.example.resident.ResidentSliderDrawer
import com.example.resident.ResidentWorld
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.max

class ResidentVolumeWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        super.onUpdate(context, appWidgetManager, appWidgetIds)
        val percent = VolumeManager.getExactPercent(context, AudioManager.STREAM_MUSIC)
        WidgetWorldHolder.settleTo(percent)
        for (appWidgetId in appWidgetIds) {
            updateFullAppWidget(context, appWidgetManager, appWidgetId)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        val appWidgetManager = AppWidgetManager.getInstance(context) ?: return
        val widgetIds = appWidgetManager.getAppWidgetIds(
            ComponentName(context, ResidentVolumeWidgetProvider::class.java)
        )

        when (intent.action) {
            ACTION_VOL_UP -> {
                val newPercent = VolumeManager.stepExactPercent(
                    context = context,
                    deltaPercent = 5,
                    streamType = AudioManager.STREAM_MUSIC,
                    flags = AudioManager.FLAG_SHOW_UI
                )
                if (widgetIds.isNotEmpty()) {
                    animateWidgetsToPercent(context, appWidgetManager, widgetIds, newPercent)
                }
            }

            ACTION_VOL_DOWN -> {
                val newPercent = VolumeManager.stepExactPercent(
                    context = context,
                    deltaPercent = -5,
                    streamType = AudioManager.STREAM_MUSIC,
                    flags = AudioManager.FLAG_SHOW_UI
                )
                if (widgetIds.isNotEmpty()) {
                    animateWidgetsToPercent(context, appWidgetManager, widgetIds, newPercent)
                }
            }

            ACTION_SET_POINT -> {
                val targetPercent = intent.getIntExtra(EXTRA_PERCENT, -1)
                if (targetPercent in 0..100) {
                    val newPercent = VolumeManager.setExactPercent(
                        context = context,
                        percent = targetPercent,
                        streamType = AudioManager.STREAM_MUSIC,
                        flags = AudioManager.FLAG_SHOW_UI
                    )
                    if (widgetIds.isNotEmpty()) {
                        animateWidgetsToPercent(context, appWidgetManager, widgetIds, newPercent)
                    }
                }
            }

            "android.media.VOLUME_CHANGED_ACTION",
            Intent.ACTION_BOOT_COMPLETED,
            AppWidgetManager.ACTION_APPWIDGET_UPDATE -> {
                if (widgetIds.isNotEmpty()) {
                    val percent = VolumeManager.getExactPercent(context, AudioManager.STREAM_MUSIC)
                    if (WidgetWorldHolder.hasTargetChanged(percent)) {
                        WidgetWorldHolder.settleTo(percent)
                        for (id in widgetIds) {
                            updateFullAppWidget(context, appWidgetManager, id)
                        }
                    }
                }
            }
        }
    }

    private fun animateWidgetsToPercent(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray,
        targetPercent: Int
    ) {
        WidgetWorldHolder.cancelAnimation()
        val world = WidgetWorldHolder.getOrCreate(targetPercent)
        world.volumePercent = targetPercent.coerceIn(0, 100)
        world.liftTarget = 0f
        world.wobble = max(world.wobble, 0.45f)

        // Immediately push frame 0 full RemoteViews (ensures all click handlers stay fresh)
        world.stepFrame(0.016f)
        for (id in appWidgetIds) {
            updateFullAppWidget(context, appWidgetManager, id)
        }

        // Run a bounded goAsync animation loop (~1.5s @ ~24fps) reusing a single Bitmap & RenderCache
        val pendingResult = goAsync()
        val appContext = context.applicationContext
        val job = WidgetWorldHolder.scope.launch {
            try {
                val frameMs = 42L
                val totalFrames = 36 // ~1.51s, crisp spring + resident transition within BroadcastReceiver limits
                val reusableBmp = Bitmap.createBitmap(SLIDER_BMP_W, SLIDER_BMP_H, Bitmap.Config.ARGB_8888)
                val localCache = ResidentSliderDrawer.RenderCache()
                val partial = RemoteViews(appContext.packageName, R.layout.widget_resident_volume)

                repeat(totalFrames) {
                    delay(frameMs)
                    if (!isActive) return@launch
                    synchronized(WidgetWorldHolder) {
                        world.stepFrame(frameMs / 1000f)
                        ResidentSliderDrawer.renderSliderIntoBitmap(world, reusableBmp, localCache)
                    }
                    partial.setImageViewBitmap(R.id.widget_slider_image, reusableBmp)
                    appWidgetManager.partiallyUpdateAppWidget(appWidgetIds, partial)
                }
            } finally {
                pendingResult.finish()
            }
        }
        WidgetWorldHolder.trackJob(job)
    }

    companion object {
        const val ACTION_VOL_UP = "com.example.widget.ACTION_VOL_UP"
        const val ACTION_VOL_DOWN = "com.example.widget.ACTION_VOL_DOWN"
        const val ACTION_SET_POINT = "com.example.widget.ACTION_SET_POINT"
        const val EXTRA_PERCENT = "extra_percent"

        const val PREFS_NAME = VolumeManager.PREFS_NAME
        const val KEY_THEME = "app_theme_mode"

        private const val SLIDER_BMP_W = 480
        private const val SLIDER_BMP_H = 156
        private const val BUBBLE_BMP_SIZE = 112

        @Volatile
        private var cachedMinusBubble: Bitmap? = null

        @Volatile
        private var cachedPlusBubble: Bitmap? = null

        private val SLICE_IDS = intArrayOf(
            R.id.widget_slice_0, R.id.widget_slice_1, R.id.widget_slice_2, R.id.widget_slice_3,
            R.id.widget_slice_4, R.id.widget_slice_5, R.id.widget_slice_6, R.id.widget_slice_7,
            R.id.widget_slice_8, R.id.widget_slice_9, R.id.widget_slice_10, R.id.widget_slice_11,
            R.id.widget_slice_12, R.id.widget_slice_13, R.id.widget_slice_14, R.id.widget_slice_15,
            R.id.widget_slice_16, R.id.widget_slice_17, R.id.widget_slice_18, R.id.widget_slice_19,
            R.id.widget_slice_20, R.id.widget_slice_21, R.id.widget_slice_22, R.id.widget_slice_23,
            R.id.widget_slice_24, R.id.widget_slice_25, R.id.widget_slice_26, R.id.widget_slice_27,
            R.id.widget_slice_28, R.id.widget_slice_29, R.id.widget_slice_30, R.id.widget_slice_31,
            R.id.widget_slice_32, R.id.widget_slice_33, R.id.widget_slice_34, R.id.widget_slice_35,
            R.id.widget_slice_36, R.id.widget_slice_37, R.id.widget_slice_38, R.id.widget_slice_39,
            R.id.widget_slice_40, R.id.widget_slice_41, R.id.widget_slice_42, R.id.widget_slice_43,
            R.id.widget_slice_44, R.id.widget_slice_45, R.id.widget_slice_46, R.id.widget_slice_47,
            R.id.widget_slice_48, R.id.widget_slice_49, R.id.widget_slice_50
        )

        fun refreshAllWidgets(context: Context) {
            val appWidgetManager = AppWidgetManager.getInstance(context) ?: return
            val thisWidget = ComponentName(context, ResidentVolumeWidgetProvider::class.java)
            val appWidgetIds = appWidgetManager.getAppWidgetIds(thisWidget)
            if (appWidgetIds.isEmpty()) return

            val percent = VolumeManager.getExactPercent(context, AudioManager.STREAM_MUSIC)
            WidgetWorldHolder.settleTo(percent)
            for (id in appWidgetIds) {
                updateFullAppWidget(context, appWidgetManager, id)
            }
        }

        fun updateFullAppWidget(
            context: Context,
            appWidgetManager: AppWidgetManager,
            appWidgetId: Int
        ) {
            val percent = VolumeManager.getExactPercent(context, AudioManager.STREAM_MUSIC)
            val sliderBitmap = synchronized(WidgetWorldHolder) {
                val world = WidgetWorldHolder.getOrCreate(percent)
                ResidentSliderDrawer.renderSliderBitmap(world, SLIDER_BMP_W, SLIDER_BMP_H)
            }

            val minusBubble = cachedMinusBubble ?: ResidentSliderDrawer.renderGlossyBubbleBitmap(
                isPlus = false,
                sizePx = BUBBLE_BMP_SIZE
            ).also { cachedMinusBubble = it }

            val plusBubble = cachedPlusBubble ?: ResidentSliderDrawer.renderGlossyBubbleBitmap(
                isPlus = true,
                sizePx = BUBBLE_BMP_SIZE
            ).also { cachedPlusBubble = it }

            val views = RemoteViews(context.packageName, R.layout.widget_resident_volume).apply {
                setImageViewBitmap(R.id.widget_slider_image, sliderBitmap)
                setImageViewBitmap(R.id.widget_btn_down, minusBubble)
                setImageViewBitmap(R.id.widget_btn_up, plusBubble)
            }

            val piFlags = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            } else {
                PendingIntent.FLAG_UPDATE_CURRENT
            }

            // Left glossy bubble: decrease volume by 5
            val downIntent = Intent(context, ResidentVolumeWidgetProvider::class.java).apply {
                action = ACTION_VOL_DOWN
            }
            views.setOnClickPendingIntent(
                R.id.widget_btn_down,
                PendingIntent.getBroadcast(context, 1001, downIntent, piFlags)
            )

            // Right glossy bubble: increase volume by 5
            val upIntent = Intent(context, ResidentVolumeWidgetProvider::class.java).apply {
                action = ACTION_VOL_UP
            }
            views.setOnClickPendingIntent(
                R.id.widget_btn_up,
                PendingIntent.getBroadcast(context, 1002, upIntent, piFlags)
            )

            // Middle 3x1 slider: clicking any slice maps directly to its corresponding 0..100 point
            val sliceCount = SLICE_IDS.size
            for (i in 0 until sliceCount) {
                val sliceCenterX = ((i + 0.5f) / sliceCount.toFloat()) * SLIDER_BMP_W.toFloat()
                val slicePercent = ResidentSliderDrawer.percentFromX(
                    touchX = sliceCenterX,
                    width = SLIDER_BMP_W.toFloat(),
                    height = SLIDER_BMP_H.toFloat()
                )
                val pointIntent = Intent(context, ResidentVolumeWidgetProvider::class.java).apply {
                    action = ACTION_SET_POINT
                    putExtra(EXTRA_PERCENT, slicePercent)
                }
                views.setOnClickPendingIntent(
                    SLICE_IDS[i],
                    PendingIntent.getBroadcast(context, 2000 + i, pointIntent, piFlags)
                )
            }

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}

private object WidgetWorldHolder {
    val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var world: ResidentWorld? = null
    private var animationJob: Job? = null

    @Synchronized
    fun getOrCreate(initialVolume: Int): ResidentWorld {
        val current = world
        if (current != null) return current
        return ResidentWorld(initialVolume).also { world = it }
    }

    @Synchronized
    fun hasTargetChanged(percent: Int): Boolean {
        val current = world ?: return true
        return current.volumePercent != percent
    }

    @Synchronized
    fun settleTo(percent: Int) {
        val w = getOrCreate(percent)
        if (w.volumePercent != percent || w.x != percent / 100f) {
            w.warmupTo(percent)
        }
    }

    @Synchronized
    fun cancelAnimation() {
        animationJob?.cancel()
        animationJob = null
    }

    @Synchronized
    fun trackJob(job: Job) {
        animationJob = job
    }
}
