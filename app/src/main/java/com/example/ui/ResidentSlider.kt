package com.example.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.example.resident.ResidentSliderDrawer
import com.example.resident.ResidentWorld
import kotlinx.coroutines.isActive
import kotlin.math.roundToInt

@Composable
fun ResidentSlider(
    volumePercent: Int,
    onVolumeChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val haptic = LocalHapticFeedback.current
    val latestVolume by rememberUpdatedState(volumePercent)
    val latestOnVolumeChange by rememberUpdatedState(onVolumeChange)

    val world = remember { ResidentWorld(initialVolume = volumePercent) }
    val renderCache = remember { ResidentSliderDrawer.RenderCache() }

    LaunchedEffect(volumePercent) {
        world.volumePercent = volumePercent.coerceIn(0, 100)
    }

    // Display-synced frame loop: invalidates Compose Draw phase only when spring moves or 30Hz world renders
    var frameTickNanos by remember { mutableLongStateOf(0L) }
    LaunchedEffect(Unit) {
        var lastNanos = 0L
        while (isActive) {
            withFrameNanos { now ->
                val dt = if (lastNanos == 0L) 1f / 60f else ((now - lastNanos) / 1_000_000_000f)
                lastNanos = now
                if (world.stepFrame(dt)) {
                    frameTickNanos = now
                }
            }
        }
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(2.85f)
            .testTag("resident_volume_slider")
            .semantics {
                contentDescription = "Resident volume slider: $volumePercent percent, ${world.currentMode.title}"
            }
    ) {
        val totalWidth = constraints.maxWidth.toFloat()
        val totalHeight = constraints.maxHeight.toFloat()
        val trackBounds = remember(totalWidth, totalHeight) {
            ResidentSliderDrawer.computeMetrics(totalWidth, totalHeight)
        }
        var dragPointerX by remember { mutableFloatStateOf(0f) }
        var isDragging by remember { mutableStateOf(false) }

        Canvas(
            modifier = Modifier
                .matchParentSize()
                .pointerInput(enabled, trackBounds) {
                    if (!enabled) return@pointerInput
                    detectTapGestures(
                        onPress = { offset ->
                            world.liftTarget = 1f
                            val released = tryAwaitRelease()
                            if (!isDragging) {
                                world.liftTarget = 0f
                            }
                            if (released) {
                                val newPct = ResidentSliderDrawer.percentFromX(offset.x, totalWidth, totalHeight)
                                if (newPct != latestVolume) {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    world.volumePercent = newPct
                                    latestOnVolumeChange(newPct)
                                }
                            }
                        }
                    )
                }
                .pointerInput(enabled, trackBounds) {
                    if (!enabled) return@pointerInput
                    detectDragGestures(
                        onDragStart = { offset ->
                            isDragging = true
                            world.liftTarget = 1f
                            dragPointerX = offset.x.coerceIn(trackBounds.minThumbX, trackBounds.maxThumbX)
                            val newPct = ResidentSliderDrawer.percentFromX(dragPointerX, totalWidth, totalHeight)
                            if (newPct != latestVolume) {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                world.volumePercent = newPct
                                latestOnVolumeChange(newPct)
                            }
                        },
                        onDragEnd = {
                            isDragging = false
                            world.liftTarget = 0f
                        },
                        onDragCancel = {
                            isDragging = false
                            world.liftTarget = 0f
                        },
                        onDrag = { change, dragAmount ->
                            change.consume()
                            dragPointerX = (dragPointerX + dragAmount.x).coerceIn(
                                trackBounds.minThumbX,
                                trackBounds.maxThumbX
                            )
                            val norm = (dragPointerX - trackBounds.minThumbX) / trackBounds.travel
                            val newPct = (norm * 100f).roundToInt().coerceIn(0, 100)
                            if (newPct != latestVolume) {
                                if (newPct == 0 || newPct == 100 || newPct % 10 == 0) {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                }
                                world.volumePercent = newPct
                                latestOnVolumeChange(newPct)
                            }
                        }
                    )
                }
        ) {
            // Read frame tick strictly inside Draw scope so Composition/Layout never re-run at 60-120Hz
            @Suppress("UNUSED_VARIABLE")
            val tick = frameTickNanos
            ResidentSliderDrawer.drawSlider(
                canvas = drawContext.canvas.nativeCanvas,
                world = world,
                width = size.width,
                height = size.height,
                cache = renderCache
            )
        }
    }
}
