package com.example.ui.screens

import android.app.Activity
import android.content.pm.ActivityInfo
import android.speech.tts.TextToSpeech
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.FullscreenExit
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ChapterNote
import com.example.data.OfflineVideoEntity
import com.example.data.StudyLanguage
import com.example.ui.components.LanguageSwitcherBar
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenTint
import com.example.video.OfflineVideoManager
import com.example.video.SlideKind
import com.example.video.WhiteboardLessonBuilder
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.io.File
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WhiteboardVideoPlayerScreen(
    chapter: ChapterNote,
    selectedLanguage: StudyLanguage,
    onSelectLanguage: (StudyLanguage) -> Unit,
    existingOfflineVideo: OfflineVideoEntity?,
    onVideoSaved: (OfflineVideoEntity) -> Unit,
    onPlayOfflineMp4: (String) -> Unit,
    onMessage: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val activity = context as? Activity

    var isFullscreen by remember { mutableStateOf(false) }

    fun exitFullscreenAndBack() {
        if (isFullscreen) {
            isFullscreen = false
            activity?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
        } else {
            activity?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
            onBack()
        }
    }

    BackHandler(onBack = { exitFullscreenAndBack() })

    val slides = remember(chapter.id, selectedLanguage) {
        WhiteboardLessonBuilder.buildSlides(chapter, selectedLanguage)
    }
    val speeds = remember { listOf(0.75f, 1.0f, 1.25f, 1.5f, 2.0f) }

    var slideIndex by remember(chapter.id, selectedLanguage) { mutableIntStateOf(0) }
    var slideProgress by remember(chapter.id, selectedLanguage) { mutableFloatStateOf(0f) }
    var isPlaying by remember { mutableStateOf(true) }
    var voiceEnabled by remember { mutableStateOf(true) }
    var speedIdx by remember { mutableIntStateOf(1) }
    val playbackSpeed = speeds[speedIdx]

    var isGenerating by remember { mutableStateOf(false) }
    var genProgress by remember { mutableIntStateOf(0) }
    var pendingSaveFile by remember { mutableStateOf<File?>(null) }

    val saveMp4Launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("video/mp4")
    ) { uri ->
        val src = pendingSaveFile
        if (uri != null && src != null) {
            scope.launch {
                runCatching {
                    OfflineVideoManager.copyVideoToUri(context, src, uri)
                }.onSuccess {
                    onMessage("Video phone mein save ho gaya! 🎬")
                }.onFailure {
                    onMessage("Video save karne mein issue aaya.")
                }
            }
        }
        pendingSaveFile = null
    }

    // Real Android TextToSpeech teacher voice
    var ttsReady by remember { mutableStateOf(false) }
    val tts = remember(context) {
        var instance: TextToSpeech? = null
        instance = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                ttsReady = true
            }
        }
        instance
    }

    DisposableEffect(Unit) {
        onDispose {
            runCatching {
                tts.stop()
                tts.shutdown()
            }
            activity?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
        }
    }

    // Configure voice language & rate
    LaunchedEffect(ttsReady, selectedLanguage, playbackSpeed) {
        if (!ttsReady) return@LaunchedEffect
        val targetLocale = if (selectedLanguage == StudyLanguage.HINDI) {
            Locale("hi", "IN")
        } else {
            Locale("en", "IN")
        }
        val res = tts.setLanguage(targetLocale)
        if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
            tts.setLanguage(Locale.getDefault())
        }
        tts.setSpeechRate(playbackSpeed)
    }

    val safeSlideIndex = slideIndex.coerceIn(0, (slides.size - 1).coerceAtLeast(0))
    val currentSlide = slides[safeSlideIndex]

    // Speak active slide when playing & voice enabled
    LaunchedEffect(safeSlideIndex, isPlaying, voiceEnabled, ttsReady, selectedLanguage) {
        if (!ttsReady) return@LaunchedEffect
        if (isPlaying && voiceEnabled) {
            tts.speak(
                currentSlide.narrationText,
                TextToSpeech.QUEUE_FLUSH,
                null,
                "slide_${chapter.id}_$safeSlideIndex"
            )
        } else {
            tts.stop()
        }
    }

    // Smooth auto-advance timer synced to slide duration & speed
    LaunchedEffect(safeSlideIndex, isPlaying, playbackSpeed, slides.size) {
        if (!isPlaying) return@LaunchedEffect
        val stepMs = 100L
        val durationMs = (currentSlide.durationSec * 1000L / playbackSpeed).toLong().coerceAtLeast(2500L)
        val delta = stepMs.toFloat() / durationMs.toFloat()
        while (isPlaying && slideProgress < 1f) {
            delay(stepMs)
            slideProgress = (slideProgress + delta).coerceAtMost(1f)
        }
        if (isPlaying && slideProgress >= 1f) {
            if (safeSlideIndex < slides.lastIndex) {
                slideProgress = 0f
                slideIndex = safeSlideIndex + 1
            } else {
                isPlaying = false
            }
        }
    }

    val videoStage: @Composable (Modifier) -> Unit = { stageModifier ->
        Column(
            modifier = stageModifier
                .clip(if (isFullscreen) RoundedCornerShape(0.dp) else RoundedCornerShape(20.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(Color(0xFF0F172A), Color(0xFF1E1B4B))
                    )
                )
        ) {
            // Top Stage Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.25f))
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    color = currentSlide.accentColor.copy(alpha = 0.85f),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = currentSlide.badge,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "${safeSlideIndex + 1} / ${slides.size}",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color(0xFFCBD5E1)
                    )
                    IconButton(
                        onClick = {
                            isFullscreen = !isFullscreen
                            activity?.requestedOrientation = if (isFullscreen) {
                                ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
                            } else {
                                ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
                            }
                        },
                        modifier = Modifier.testTag("whiteboard_fullscreen_btn")
                    ) {
                        Icon(
                            imageVector = if (isFullscreen) Icons.Rounded.FullscreenExit else Icons.Rounded.Fullscreen,
                            contentDescription = if (isFullscreen) "Exit fullscreen" else "Fullscreen",
                            tint = Color.White
                        )
                    }
                }
            }

            // Animated Slide Canvas
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                AnimatedContent(
                    targetState = currentSlide,
                    transitionSpec = {
                        (fadeIn() + slideInHorizontally { it / 6 }) togetherWith
                            (fadeOut() + slideOutHorizontally { -it / 6 })
                    },
                    label = "whiteboard_slide_transition"
                ) { slide ->
                    Column(
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = slide.title,
                            style = if (slide.kind == SlideKind.INTRO) {
                                MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                            } else {
                                MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                            },
                            color = Color.White,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        val visibleBullets = ((slideProgress * (slide.bullets.size + 1)).toInt() + 1)
                            .coerceIn(1, slide.bullets.size.coerceAtLeast(1))
                        slide.bullets.take(visibleBullets).forEachIndexed { idx, pt ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Box(
                                    modifier = Modifier
                                        .padding(top = 7.dp)
                                        .size(7.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (idx == visibleBullets - 1 && isPlaying) Color(0xFFFBBF24)
                                            else slide.accentColor
                                        )
                                )
                                Text(
                                    text = pt,
                                    fontFamily = if (slide.kind == SlideKind.FORMULA) JetBrainsMonoFontFamily else null,
                                    fontSize = if (slide.kind == SlideKind.FORMULA) 13.sp else 14.sp,
                                    lineHeight = 19.sp,
                                    color = Color(0xFFE2E8F0),
                                    maxLines = 4,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }

            // Seek Slider & Transport Controls
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.35f))
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                val overallProgress = ((safeSlideIndex + slideProgress) / slides.size.coerceAtLeast(1))
                    .coerceIn(0f, 1f)
                Slider(
                    value = overallProgress,
                    onValueChange = { frac ->
                        val total = frac * slides.size
                        slideIndex = total.toInt().coerceIn(0, slides.lastIndex)
                        slideProgress = (total - slideIndex).coerceIn(0f, 0.99f)
                    },
                    colors = SliderDefaults.colors(
                        thumbColor = currentSlide.accentColor,
                        activeTrackColor = currentSlide.accentColor,
                        inactiveTrackColor = Color.White.copy(alpha = 0.25f)
                    ),
                    modifier = Modifier.fillMaxWidth().height(26.dp)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = {
                                if (safeSlideIndex > 0) {
                                    slideIndex = safeSlideIndex - 1
                                    slideProgress = 0f
                                } else {
                                    slideProgress = 0f
                                }
                            },
                            modifier = Modifier.testTag("whiteboard_prev_btn")
                        ) {
                            Icon(Icons.Rounded.SkipPrevious, contentDescription = "Previous slide", tint = Color.White)
                        }
                        IconButton(
                            onClick = {
                                if (!isPlaying && safeSlideIndex == slides.lastIndex && slideProgress >= 1f) {
                                    slideIndex = 0
                                    slideProgress = 0f
                                }
                                isPlaying = !isPlaying
                            },
                            modifier = Modifier.testTag("whiteboard_play_pause_btn")
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                contentDescription = if (isPlaying) "Pause" else "Play",
                                tint = Color.White,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                        IconButton(
                            onClick = {
                                if (safeSlideIndex < slides.lastIndex) {
                                    slideIndex = safeSlideIndex + 1
                                    slideProgress = 0f
                                }
                            },
                            modifier = Modifier.testTag("whiteboard_next_btn")
                        ) {
                            Icon(Icons.Rounded.SkipNext, contentDescription = "Next slide", tint = Color.White)
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { voiceEnabled = !voiceEnabled },
                            modifier = Modifier.testTag("whiteboard_voice_btn")
                        ) {
                            Icon(
                                imageVector = if (voiceEnabled) Icons.AutoMirrored.Rounded.VolumeUp else Icons.AutoMirrored.Rounded.VolumeOff,
                                contentDescription = if (voiceEnabled) "Mute voice" else "Enable voice",
                                tint = if (voiceEnabled) Color(0xFFFBBF24) else Color.White.copy(alpha = 0.6f)
                            )
                        }
                        Surface(
                            color = Color.White.copy(alpha = 0.16f),
                            shape = RoundedCornerShape(8.dp),
                            onClick = { speedIdx = (speedIdx + 1) % speeds.size },
                            modifier = Modifier.testTag("whiteboard_speed_btn")
                        ) {
                            Text(
                                text = "${playbackSpeed}x",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }
        }
    }

    if (isFullscreen) {
        Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
            videoStage(Modifier.fillMaxSize())
        }
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "In-App Video Class",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Text(
                            text = "Ch ${chapter.chapterNumber}: ${chapter.title}",
                            style = MaterialTheme.typography.labelSmall,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            color = chapter.subjectId.accentColor
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { exitFullscreenAndBack() }, modifier = Modifier.testTag("whiteboard_back_btn")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                videoStage(
                    Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth()
                        .aspectRatio(16f / 10.5f)
                )
            }

            item {
                LanguageSwitcherBar(
                    selected = selectedLanguage,
                    onSelect = onSelectLanguage,
                    modifier = Modifier.widthIn(max = 680.dp)
                )
            }

            // Real MP4 Offline Download Card
            item {
                Card(
                    modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(
                        1.dp,
                        if (existingOfflineVideo != null) SuccessGreen.copy(alpha = 0.45f)
                        else chapter.subjectId.accentColor.copy(alpha = 0.3f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = if (existingOfflineVideo != null) Icons.Rounded.CheckCircle else Icons.Rounded.Download,
                                contentDescription = null,
                                tint = if (existingOfflineVideo != null) SuccessGreen else chapter.subjectId.accentColor
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (existingOfflineVideo != null) "Offline MP4 Video Ready!"
                                    else "Is Video Ko App Mein Download Karo (.mp4)",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                )
                                Text(
                                    text = if (existingOfflineVideo != null) {
                                        "${OfflineVideoManager.formatFileSize(existingOfflineVideo.fileSizeBytes)} • ${OfflineVideoManager.formatDuration(existingOfflineVideo.durationMs)} • Bina internet ke chalao"
                                    } else {
                                        "720p HD MP4 seedha phone par banega (${selectedLanguage.label} slides) — bina net ke chalega!"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        if (isGenerating) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                LinearProgressIndicator(
                                    progress = { genProgress / 100f },
                                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(99.dp)),
                                    color = chapter.subjectId.accentColor
                                )
                                Text(
                                    text = "MP4 video ban raha hai... $genProgress%",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = chapter.subjectId.accentColor
                                )
                            }
                        }

                        if (existingOfflineVideo != null) {
                            Surface(color = SuccessGreenTint, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "✓ Saved in My Downloads (${existingOfflineVideo.languageTag})",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = SuccessGreen
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = { onPlayOfflineMp4(existingOfflineVideo.id) },
                                    modifier = Modifier.weight(1f).height(48.dp).testTag("whiteboard_play_mp4_btn"),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)
                                ) {
                                    Icon(Icons.Rounded.PlayArrow, null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.size(4.dp))
                                    Text("Play MP4")
                                }
                                OutlinedButton(
                                    onClick = {
                                        val file = File(existingOfflineVideo.localFilePath)
                                        if (file.exists()) {
                                            pendingSaveFile = file
                                            saveMp4Launcher.launch("Class9_Ch${chapter.chapterNumber}_${selectedLanguage.badge}.mp4")
                                        } else {
                                            onMessage("MP4 file nahi mili — dobara download karein.")
                                        }
                                    },
                                    modifier = Modifier.weight(1f).height(48.dp).testTag("whiteboard_save_gallery_btn"),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(Icons.Rounded.Download, null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.size(4.dp))
                                    Text("Save Phone")
                                }
                                IconButton(
                                    onClick = {
                                        val file = File(existingOfflineVideo.localFilePath)
                                        if (file.exists()) {
                                            OfflineVideoManager.shareVideoFile(context, file, existingOfflineVideo.title)
                                        }
                                    },
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    Icon(Icons.Rounded.Share, contentDescription = "Share MP4")
                                }
                            }
                        } else {
                            Button(
                                onClick = {
                                    if (isGenerating) return@Button
                                    isGenerating = true
                                    genProgress = 0
                                    scope.launch {
                                        runCatching {
                                            OfflineVideoManager.generateChapterMp4(
                                                context = context,
                                                chapter = chapter,
                                                language = selectedLanguage,
                                                onProgress = { genProgress = it }
                                            )
                                        }.onSuccess { entity ->
                                            onVideoSaved(entity)
                                            onMessage("MP4 Download Complete! My Downloads mein save ho gaya 🎬")
                                        }.onFailure { err ->
                                            onMessage("Video banne mein issue aaya: ${err.localizedMessage ?: "Try again"}")
                                        }
                                        isGenerating = false
                                    }
                                },
                                enabled = !isGenerating,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("whiteboard_download_mp4_btn"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = chapter.subjectId.accentColor)
                            ) {
                                Icon(Icons.Rounded.Download, null, modifier = Modifier.size(20.dp))
                                Spacer(Modifier.size(8.dp))
                                Text(if (isGenerating) "Downloading $genProgress%..." else "Download MP4 Offline")
                            }
                        }
                    }
                }
            }

            // Live Subtitle / Voice Script Card
            item {
                Surface(
                    modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "LIVE CAPTION / TEACHER VOICE SCRIPT",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = chapter.subjectId.accentColor
                        )
                        Text(
                            text = currentSlide.narrationText,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            item { Spacer(Modifier.height(14.dp)) }
        }
    }
}
