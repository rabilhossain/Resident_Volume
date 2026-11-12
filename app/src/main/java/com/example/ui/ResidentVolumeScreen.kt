package com.example.ui

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Build
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import kotlinx.coroutines.delay
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.AudioPreviewPlayer
import com.example.audio.AudioStreamType
import com.example.audio.VolumeManager
import com.example.resident.ResidentMode
import com.example.ui.theme.AppThemeMode
import com.example.widget.ResidentVolumeWidgetProvider

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResidentVolumeScreen(
    currentTheme: AppThemeMode,
    onThemeSelected: (AppThemeMode) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val haptic = LocalHapticFeedback.current

    val volumeManager = remember { VolumeManager(context) }
    val audioPreviewPlayer = remember { AudioPreviewPlayer() }

    val volumeState by volumeManager.volumeState.collectAsState()
    var isPreviewPlaying by remember { mutableStateOf(false) }
    var showGuideDialog by remember { mutableStateOf(false) }
    var showWidgetDialog by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        volumeManager.startListening()
        onDispose {
            volumeManager.stopListening()
            audioPreviewPlayer.stop()
        }
    }

    LaunchedEffect(volumeState.streamType) {
        audioPreviewPlayer.switchStreamIfPlaying(context, volumeState.streamType, coroutineScope)
    }

    // Sync volume changes to Home Screen Widgets (debounced so 100-step dragging stays silky smooth)
    LaunchedEffect(volumeState.percent) {
        delay(120)
        ResidentVolumeWidgetProvider.refreshAllWidgets(context)
    }

    val residentMode = when {
        volumeState.percent == 0 -> ResidentMode.SLEEP
        volumeState.percent <= 30 -> ResidentMode.READ
        volumeState.percent <= 62 -> ResidentMode.TAP
        volumeState.percent < 98 -> ResidentMode.DANCE
        else -> ResidentMode.WILD
    }

    // Dynamic accent color based on theme
    val moodColor by animateColorAsState(
        targetValue = when (currentTheme) {
            AppThemeMode.MONOCHROME -> Color(0xFFFFFFFF)
            AppThemeMode.COZY_AMBER -> when (residentMode) {
                ResidentMode.SLEEP -> Color(0xFF9E8DBF)
                ResidentMode.READ -> Color(0xFFFFB347)
                ResidentMode.TAP -> Color(0xFF4ECCA3)
                ResidentMode.DANCE -> Color(0xFFFF7B3A)
                ResidentMode.WILD -> Color(0xFFFF3366)
            }
            AppThemeMode.CYBERPUNK -> when (residentMode) {
                ResidentMode.SLEEP -> Color(0xFF4A6B82)
                ResidentMode.READ -> Color(0xFF00F0FF)
                ResidentMode.TAP -> Color(0xFF00FF99)
                ResidentMode.DANCE -> Color(0xFFFF0055)
                ResidentMode.WILD -> Color(0xFFFFEE00)
            }
            AppThemeMode.GAMEBOY -> Color(0xFF9BBC0F)
        },
        animationSpec = tween(durationMillis = 300),
        label = "moodColor"
    )

    val pulseScale = if (isPreviewPlaying) {
        val infiniteTransition = rememberInfiniteTransition(label = "pulse")
        infiniteTransition.animateFloat(
            initialValue = 1f,
            targetValue = 1.2f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 550),
                repeatMode = RepeatMode.Reverse
            ),
            label = "pulseScale"
        ).value
    } else {
        1f
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = moodColor.copy(alpha = 0.2f),
                            modifier = Modifier.size(36.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.GraphicEq,
                                    contentDescription = null,
                                    tint = moodColor,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Column {
                            Text(
                                text = "Resident Volume",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Text(
                                text = "${volumeState.streamType.label} • ${residentMode.title}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                actions = {
                    // Add Widget Button
                    IconButton(
                        onClick = {
                            requestAddWidget(context) {
                                showWidgetDialog = true
                            }
                        },
                        modifier = Modifier.testTag("add_widget_top_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Widgets,
                            contentDescription = "Add Widget to Home Screen",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    // Preview Tone Button
                    IconButton(
                        onClick = {
                            if (isPreviewPlaying) {
                                audioPreviewPlayer.stop()
                                isPreviewPlaying = false
                            } else {
                                audioPreviewPlayer.start(context, volumeState.streamType, coroutineScope)
                                isPreviewPlaying = true
                            }
                        },
                        modifier = Modifier.testTag("preview_audio_button")
                    ) {
                        Icon(
                            imageVector = if (isPreviewPlaying) Icons.Default.Stop else Icons.Default.MusicNote,
                            contentDescription = if (isPreviewPlaying) "Stop audio test" else "Play audio test",
                            tint = if (isPreviewPlaying) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.scale(if (isPreviewPlaying) pulseScale else 1f)
                        )
                    }

                    // Info / Guide Dialog Button
                    IconButton(
                        onClick = { showGuideDialog = true },
                        modifier = Modifier.testTag("guide_dialog_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "Show resident guide",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 560.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                // Stream Selector Chips
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(horizontal = 4.dp)
                ) {
                    items(AudioStreamType.entries) { stream ->
                        val isSelected = stream == volumeState.streamType
                        FilterChip(
                            selected = isSelected,
                            onClick = { volumeManager.selectStream(stream) },
                            label = { Text(stream.label) },
                            leadingIcon = {
                                Icon(
                                    imageVector = stream.icon,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                    }
                }

                // Volume Level Banner
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp, bottom = 12.dp, start = 16.dp, end = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = volumeState.streamType.icon,
                                    contentDescription = null,
                                    tint = moodColor,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = volumeState.streamType.label.uppercase(),
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        letterSpacing = 1.2.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = moodColor.copy(alpha = 0.15f)
                            ) {
                                Text(
                                    text = "${volumeState.percent} / 100 steps",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = moodColor,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Large Volume Percentage Display
                        Row(
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "${volumeState.percent}",
                                style = MaterialTheme.typography.displayLarge.copy(
                                    fontWeight = FontWeight.Black,
                                    fontSize = 68.sp
                                ),
                                color = moodColor
                            )
                            Text(
                                text = "%",
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                color = moodColor.copy(alpha = 0.7f),
                                modifier = Modifier.padding(bottom = 12.dp, start = 2.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // THE RESIDENT SLIDER! (No white shade behind it, authentic colorful resident)
                        val onSliderVolumeChange = remember(volumeManager) {
                            { newPercent: Int -> volumeManager.setVolumePercent(newPercent) }
                        }
                        ResidentSlider(
                            volumePercent = volumeState.percent,
                            onVolumeChange = onSliderVolumeChange,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Resident Story / Status Bubble
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = when (residentMode) {
                                        ResidentMode.SLEEP -> "💤"
                                        ResidentMode.READ -> "📖"
                                        ResidentMode.TAP -> "🎵"
                                        ResidentMode.DANCE -> "🪩"
                                        ResidentMode.WILD -> "💥"
                                    },
                                    fontSize = 22.sp
                                )
                                Column {
                                    Text(
                                        text = residentMode.title,
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = moodColor
                                    )
                                    Text(
                                        text = residentMode.quote,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }

                // THEME SELECTOR SECTION (3 to 4 themes: Monochrome Noir, Cozy Amber, Cyber Neon, 8-Bit Matrix)
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Palette,
                                contentDescription = null,
                                tint = moodColor,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "THEMES (${AppThemeMode.entries.size} STYLES)",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp
                                ),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = currentTheme.title,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = moodColor
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AppThemeMode.entries.forEach { theme ->
                            val isSelected = theme == currentTheme
                            Surface(
                                onClick = { onThemeSelected(theme) },
                                shape = RoundedCornerShape(16.dp),
                                color = if (isSelected) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface,
                                border = if (isSelected) {
                                    androidx.compose.foundation.BorderStroke(2.dp, moodColor)
                                } else {
                                    androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(72.dp)
                                    .testTag("theme_chip_${theme.id}")
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(6.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.SpaceBetween
                                ) {
                                    // 3-dot color preview
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        theme.previewColors.forEach { color ->
                                            Box(
                                                modifier = Modifier
                                                    .size(10.dp)
                                                    .clip(CircleShape)
                                                    .background(color)
                                                    .border(0.5.dp, Color.White.copy(alpha = 0.3f), CircleShape)
                                            )
                                        }
                                    }
                                    Text(
                                        text = when (theme) {
                                            AppThemeMode.MONOCHROME -> "Mono"
                                            AppThemeMode.COZY_AMBER -> "Amber"
                                            AppThemeMode.CYBERPUNK -> "Cyber"
                                            AppThemeMode.GAMEBOY -> "8-Bit"
                                        },
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                        ),
                                        color = if (isSelected) moodColor else MaterialTheme.colorScheme.onSurface,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }

                // HOME SCREEN WIDGET BANNER
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            requestAddWidget(context) {
                                showWidgetDialog = true
                            }
                        }
                        .testTag("add_widget_card"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = moodColor.copy(alpha = 0.15f),
                                modifier = Modifier.size(40.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Default.Widgets,
                                        contentDescription = null,
                                        tint = moodColor,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                            Column {
                                Text(
                                    text = "Home Screen Widget",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                                )
                                Text(
                                    text = "4x1 Widget • Glossy -/+ bubbles & tap-to-set slider",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        FilledTonalButton(
                            onClick = {
                                requestAddWidget(context) {
                                    showWidgetDialog = true
                                }
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("add_widget_action_btn")
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Add")
                        }
                    }
                }

                // Quick Presets Row
                Text(
                    text = "QUICK PRESETS",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val presets = remember {
                        listOf(
                            Triple(0, "0%", "Sleep"),
                            Triple(25, "25%", "Cozy"),
                            Triple(50, "50%", "Groove"),
                            Triple(75, "75%", "Dance"),
                            Triple(100, "100%", "Max!")
                        )
                    }
                    presets.forEach { (pct, label, subtitle) ->
                        val isCurrent = volumeState.percent == pct
                        Surface(
                            onClick = { volumeManager.setVolumePercent(pct) },
                            shape = RoundedCornerShape(14.dp),
                            color = if (isCurrent) moodColor else MaterialTheme.colorScheme.surface,
                            modifier = Modifier
                                .weight(1f)
                                .height(56.dp)
                                .testTag("preset_$pct")
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = if (isCurrent) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = subtitle,
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                    color = if (isCurrent) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                // Step Adjust & Mute Controls
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Step Down Button (-5%)
                    FilledTonalButton(
                        onClick = { volumeManager.stepVolumePercent(-5) },
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("volume_step_down")
                    ) {
                        Icon(Icons.Default.Remove, contentDescription = "Decrease volume by 5")
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("-5")
                    }

                    // Mute / Restore Toggle Button
                    Button(
                        onClick = { volumeManager.toggleMute() },
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (volumeState.isMuted) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primaryContainer,
                            contentColor = if (volumeState.isMuted) MaterialTheme.colorScheme.onError else MaterialTheme.colorScheme.onPrimaryContainer
                        ),
                        modifier = Modifier
                            .weight(1.3f)
                            .height(52.dp)
                            .testTag("mute_toggle_button")
                    ) {
                        Icon(
                            imageVector = if (volumeState.isMuted) Icons.AutoMirrored.Filled.VolumeOff else Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = if (volumeState.isMuted) "Unmute" else "Mute"
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (volumeState.isMuted) "Unmute" else "Mute")
                    }

                    // Step Up Button (+5%)
                    FilledTonalButton(
                        onClick = { volumeManager.stepVolumePercent(5) },
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("volume_step_up")
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Increase volume by 5")
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("+5")
                    }
                }

                // Audition Preview Audio Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isPreviewPlaying) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f) else MaterialTheme.colorScheme.surface
                    ),
                    border = if (isPreviewPlaying) {
                        androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
                    } else null
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = if (isPreviewPlaying) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier.size(44.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = if (isPreviewPlaying) Icons.Default.GraphicEq else Icons.Default.MusicNote,
                                        contentDescription = null,
                                        tint = if (isPreviewPlaying) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Column {
                                Text(
                                    text = "Lost Woods Theme",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                                )
                                Text(
                                    text = if (isPreviewPlaying) "Playing Lost Woods • Adjust slider to hear volume!" else "Test sound level with Lost Woods audio",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Button(
                            onClick = {
                                if (isPreviewPlaying) {
                                    audioPreviewPlayer.stop()
                                    isPreviewPlaying = false
                                } else {
                                    audioPreviewPlayer.start(context, volumeState.streamType, coroutineScope)
                                    isPreviewPlaying = true
                                }
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("audition_toggle_button")
                        ) {
                        Icon(
                            imageVector = if (isPreviewPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (isPreviewPlaying) "Stop" else "Audition")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

    // Guide Dialog
    if (showGuideDialog) {
        AlertDialog(
            onDismissRequest = { showGuideDialog = false },
            title = {
                Text("About Resident Volume", fontWeight = FontWeight.Bold)
            },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Inside your volume slider rail lives a tiny pixel-art resident who reacts dynamically as you change your device's audio:",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    GuideItem(
                        icon = "💤",
                        title = "0% • Sound Asleep",
                        desc = "The resident sleeps under the blanket on the sofa. Snooze bubbles and floating Z's drift up into the night."
                    )
                    GuideItem(
                        icon = "📖",
                        title = "1% - 30% • Cozy Reading",
                        desc = "Sitting comfortably with headphones on, reading a book in warm lamplight with occasional page turns."
                    )
                    GuideItem(
                        icon = "🎵",
                        title = "31% - 62% • Grooving Along",
                        desc = "Nodding along and tapping feet to 108 BPM rhythm as sound waves radiate from the Hi-Fi speaker."
                    )
                    GuideItem(
                        icon = "🪩",
                        title = "63% - 97% • Disco Fever",
                        desc = "The resident jumps up and dances! A disco mirror ball descends from the ceiling with sweeping party lights."
                    )
                    GuideItem(
                        icon = "💥",
                        title = "98% - 100% • MAX VOLUME!",
                        desc = "Extreme party! The room shakes, dust falls, and the annoyed neighbor next door bangs furiously on the wall!"
                    )

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Themes & Widgets:",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "• 4 unique themes: Monochrome Noir, Cozy Amber, Cyber Neon, and 8-Bit Matrix.\n" +
                                "• Home Screen Widget: place the resident slider directly on your launcher!\n" +
                                "• Magnifying glass lens thumb refracts the room in real time.\n" +
                                "• Built-in Lost Woods audio preview to test sound level anytime.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showGuideDialog = false }) {
                    Text("Got it")
                }
            }
        )
    }

    // Manual Widget Pinning Dialog (if pinned widget unsupported or launcher fallback)
    if (showWidgetDialog) {
        AlertDialog(
            onDismissRequest = { showWidgetDialog = false },
            icon = { Icon(Icons.Default.Widgets, contentDescription = null, tint = moodColor) },
            title = { Text("Add Widget to Home Screen", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "To place the Resident Volume slider on your Home Screen:",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "1. Long-press any empty space on your Home Screen.\n" +
                                "2. Select 'Widgets' from the pop-up menu.\n" +
                                "3. Scroll to 'Resident Volume' and drag the widget onto your screen!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showWidgetDialog = false }) {
                    Text("Understood")
                }
            }
        )
    }
}

private fun requestAddWidget(context: Context, onFallback: () -> Unit) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val appWidgetManager = AppWidgetManager.getInstance(context)
        val myProvider = ComponentName(context, ResidentVolumeWidgetProvider::class.java)
        if (appWidgetManager.isRequestPinAppWidgetSupported) {
            val flags = PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            val successCallback = PendingIntent.getBroadcast(
                context,
                0,
                Intent(context, ResidentVolumeWidgetProvider::class.java),
                flags
            )
            appWidgetManager.requestPinAppWidget(myProvider, null, successCallback)
            Toast.makeText(context, "Adding Resident Volume widget...", Toast.LENGTH_SHORT).show()
        } else {
            onFallback()
        }
    } else {
        onFallback()
    }
}

@Composable
private fun GuideItem(
    icon: String,
    title: String,
    desc: String
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(text = icon, fontSize = 20.sp)
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
            )
            Text(
                text = desc,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
