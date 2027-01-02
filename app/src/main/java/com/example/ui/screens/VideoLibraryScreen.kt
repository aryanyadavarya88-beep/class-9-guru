package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AddLink
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.FolderOpen
import androidx.compose.material.icons.rounded.OndemandVideo
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.VideoLibrary
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.OfflineVideoEntity
import com.example.data.StudyLanguage
import com.example.data.SubjectId
import com.example.data.content.StudyContentCatalog
import com.example.data.content.VideoLibraryData
import com.example.ui.components.LanguageSwitcherBar
import com.example.ui.components.VideoLaunchHelper
import com.example.ui.components.adaptiveTint
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.HalwaAmber
import com.example.ui.theme.HalwaCream
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.OnHalwaCream
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenTint
import com.example.video.OfflineVideoManager
import com.example.video.WhiteboardLessonBuilder
import kotlinx.coroutines.launch
import java.io.File

private enum class VideoTab(val label: String) {
    IN_APP_CLASS("In-App Class"),
    MY_DOWNLOADS("My Downloads"),
    YOUTUBE("YouTube")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VideoLibraryScreen(
    selectedLanguage: StudyLanguage,
    onSelectLanguage: (StudyLanguage) -> Unit,
    offlineVideos: List<OfflineVideoEntity>,
    onOpenWhiteboardPlayer: (String) -> Unit,
    onOpenLocalVideo: (String) -> Unit,
    onSaveOfflineVideo: (OfflineVideoEntity) -> Unit,
    onDeleteOfflineVideo: (OfflineVideoEntity) -> Unit,
    onMessage: (String) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var activeTab by remember { mutableStateOf(VideoTab.IN_APP_CLASS) }
    var selectedSubject by remember { mutableStateOf<SubjectId?>(null) }

    val generationProgress = remember { mutableStateMapOf<String, Int>() }
    var showUrlDialog by remember { mutableStateOf(false) }
    var isDownloadingUrl by remember { mutableStateOf(false) }
    var urlDownloadProgress by remember { mutableIntStateOf(0) }
    var urlDownloadTitle by remember { mutableStateOf("") }

    // Zero-permission Android Photo Picker (VideoOnly)
    val pickVideoLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                onMessage("Video app mein copy ho raha hai...")
                runCatching {
                    OfflineVideoManager.importPhoneVideo(
                        context = context,
                        sourceUri = uri,
                        subjectId = selectedSubject ?: SubjectId.MATH
                    )
                }.onSuccess { entity ->
                    onSaveOfflineVideo(entity)
                    activeTab = VideoTab.MY_DOWNLOADS
                    onMessage("Video import ho gaya! Offline play karo 🎬")
                }.onFailure { err ->
                    onMessage("Import fail hua: ${err.localizedMessage ?: "Try again"}")
                }
            }
        }
    }

    val offlineById = remember(offlineVideos) { offlineVideos.associateBy { it.id } }

    if (showUrlDialog) {
        DownloadDirectMp4Dialog(
            defaultSubject = selectedSubject ?: SubjectId.MATH,
            onDismiss = { showUrlDialog = false },
            onStartDownload = { url, title, subject ->
                showUrlDialog = false
                isDownloadingUrl = true
                urlDownloadProgress = 0
                urlDownloadTitle = title.ifBlank { "Lecture Video" }
                activeTab = VideoTab.MY_DOWNLOADS
                scope.launch {
                    runCatching {
                        OfflineVideoManager.downloadDirectVideo(
                            context = context,
                            rawUrl = url,
                            title = title,
                            subjectId = subject,
                            onProgress = { urlDownloadProgress = it }
                        )
                    }.onSuccess { entity ->
                        onSaveOfflineVideo(entity)
                        onMessage("Video download complete! Ab offline dekho 🎬")
                    }.onFailure { err ->
                        onMessage(err.localizedMessage ?: "Download nahi ho paaya.")
                    }
                    isDownloadingUrl = false
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Video Classes & Downloads", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                        Text(
                            text = "${offlineVideos.size} offline video app mein saved",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (offlineVideos.isNotEmpty()) SuccessGreen else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("video_lib_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PrimaryTabRow(
                selectedTabIndex = activeTab.ordinal,
                modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth()
            ) {
                VideoTab.entries.forEach { tab ->
                    Tab(
                        selected = activeTab == tab,
                        onClick = { activeTab = tab },
                        text = {
                            val label = if (tab == VideoTab.MY_DOWNLOADS && offlineVideos.isNotEmpty()) {
                                "Saved (${offlineVideos.size})"
                            } else tab.label
                            Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        },
                        modifier = Modifier.testTag("video_tab_${tab.name.lowercase()}")
                    )
                }
            }

            when (activeTab) {
                VideoTab.IN_APP_CLASS -> {
                    val chapters = remember(selectedSubject) {
                        if (selectedSubject == null) StudyContentCatalog.allChapters
                        else StudyContentCatalog.chaptersFor(selectedSubject!!)
                    }
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        item {
                            Surface(
                                color = SuccessGreenTint,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth()
                            ) {
                                Text(
                                    text = "Har chapter ka apna Video Class app ke andar hi hai! Awaaz (Teacher Voice) ke saath dekho ya 'Download MP4' karke bina net ke chalao.",
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                    color = SuccessGreen,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }

                        item {
                            LanguageSwitcherBar(
                                selected = selectedLanguage,
                                onSelect = onSelectLanguage,
                                modifier = Modifier.widthIn(max = 680.dp)
                            )
                        }

                        item {
                            SubjectFilterRow(
                                selectedSubject = selectedSubject,
                                onSelect = { selectedSubject = it },
                                allLabel = "All (${StudyContentCatalog.allChapters.size})"
                            )
                        }

                        items(chapters, key = { it.id }) { chapter ->
                            val genId = OfflineVideoManager.generatedVideoId(chapter.id, selectedLanguage)
                            val savedEntity = offlineById[genId]
                            val progress = generationProgress[genId]
                            val slideCount = remember(chapter.id, selectedLanguage) {
                                WhiteboardLessonBuilder.buildSlides(chapter, selectedLanguage).size
                            }
                            Card(
                                modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth(),
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(
                                    1.dp,
                                    if (savedEntity != null) SuccessGreen.copy(alpha = 0.4f)
                                    else MaterialTheme.colorScheme.outlineVariant
                                )
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(50.dp)
                                                .clip(RoundedCornerShape(14.dp))
                                                .background(chapter.subjectId.adaptiveTint())
                                                .clickable { onOpenWhiteboardPlayer(chapter.id) },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.OndemandVideo,
                                                contentDescription = "Play video class",
                                                tint = chapter.subjectId.accentColor,
                                                modifier = Modifier.size(28.dp)
                                            )
                                        }
                                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                            Row(
                                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Surface(color = chapter.subjectId.adaptiveTint(), shape = RoundedCornerShape(6.dp)) {
                                                    Text(
                                                        text = "${chapter.subjectId.shortCode} • CH ${chapter.chapterNumber}",
                                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                        color = chapter.subjectId.accentColor,
                                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                    )
                                                }
                                                Text(
                                                    text = "$slideCount slides • Voice",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                            Text(
                                                text = chapter.title,
                                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = if (savedEntity != null) {
                                                    "✓ Downloaded (${OfflineVideoManager.formatFileSize(savedEntity.fileSizeBytes)})"
                                                } else chapter.subtitle,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = if (savedEntity != null) SuccessGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }

                                    if (progress != null) {
                                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                            LinearProgressIndicator(
                                                progress = { progress / 100f },
                                                modifier = Modifier.fillMaxWidth().height(7.dp).clip(RoundedCornerShape(99.dp)),
                                                color = chapter.subjectId.accentColor
                                            )
                                            Text(
                                                text = "Offline MP4 ban raha hai... $progress%",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = chapter.subjectId.accentColor
                                            )
                                        }
                                    }

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Button(
                                            onClick = { onOpenWhiteboardPlayer(chapter.id) },
                                            modifier = Modifier.weight(1f).height(48.dp).testTag("watch_in_app_${chapter.id}"),
                                            shape = RoundedCornerShape(12.dp),
                                            colors = ButtonDefaults.buttonColors(containerColor = chapter.subjectId.accentColor)
                                        ) {
                                            Icon(Icons.Rounded.PlayArrow, null, modifier = Modifier.size(18.dp))
                                            Spacer(Modifier.size(4.dp))
                                            Text("Watch")
                                        }
                                        if (savedEntity != null) {
                                            OutlinedButton(
                                                onClick = { onOpenLocalVideo(savedEntity.id) },
                                                modifier = Modifier.weight(1f).height(48.dp),
                                                shape = RoundedCornerShape(12.dp)
                                            ) {
                                                Icon(Icons.Rounded.CheckCircle, null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                                                Spacer(Modifier.size(4.dp))
                                                Text("Play MP4", color = SuccessGreen)
                                            }
                                        } else {
                                            OutlinedButton(
                                                onClick = {
                                                    if (progress != null) return@OutlinedButton
                                                    generationProgress[genId] = 1
                                                    scope.launch {
                                                        runCatching {
                                                            OfflineVideoManager.generateChapterMp4(
                                                                context = context,
                                                                chapter = chapter,
                                                                language = selectedLanguage,
                                                                onProgress = { pct -> generationProgress[genId] = pct }
                                                            )
                                                        }.onSuccess { entity ->
                                                            onSaveOfflineVideo(entity)
                                                            onMessage("${chapter.title} MP4 save ho gaya! 🎬")
                                                        }.onFailure { err ->
                                                            onMessage("MP4 banane mein error: ${err.localizedMessage ?: "Try again"}")
                                                        }
                                                        generationProgress.remove(genId)
                                                    }
                                                },
                                                enabled = progress == null,
                                                modifier = Modifier.weight(1f).height(48.dp).testTag("dl_mp4_${chapter.id}"),
                                                shape = RoundedCornerShape(12.dp)
                                            ) {
                                                Icon(Icons.Rounded.Download, null, modifier = Modifier.size(18.dp))
                                                Spacer(Modifier.size(4.dp))
                                                Text(if (progress != null) "$progress%" else "Download")
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        item { Spacer(Modifier.height(14.dp)) }
                    }
                }

                VideoTab.MY_DOWNLOADS -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        item {
                            Row(
                                modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Button(
                                    onClick = { showUrlDialog = true },
                                    modifier = Modifier.weight(1f).height(50.dp).testTag("video_add_url_btn"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = IndigoPrimary)
                                ) {
                                    Icon(Icons.Rounded.AddLink, null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.size(6.dp))
                                    Text("MP4 Link")
                                }
                                OutlinedButton(
                                    onClick = {
                                        pickVideoLauncher.launch(
                                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.VideoOnly)
                                        )
                                    },
                                    modifier = Modifier.weight(1f).height(50.dp).testTag("video_import_phone_btn"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Icon(Icons.Rounded.FolderOpen, null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.size(6.dp))
                                    Text("Phone Video")
                                }
                            }
                        }

                        if (isDownloadingUrl) {
                            item {
                                Card(
                                    modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth(),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = HalwaCream)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(14.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = "Downloading: $urlDownloadTitle ($urlDownloadProgress%)",
                                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                            color = OnHalwaCream
                                        )
                                        LinearProgressIndicator(
                                            progress = { urlDownloadProgress / 100f },
                                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(99.dp)),
                                            color = HalwaAmber
                                        )
                                    }
                                }
                            }
                        }

                        if (offlineVideos.isEmpty() && !isDownloadingUrl) {
                            item {
                                Card(
                                    modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth(),
                                    shape = RoundedCornerShape(20.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                ) {
                                    Column(
                                        modifier = Modifier.fillMaxWidth().padding(24.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            Icons.Rounded.VideoLibrary,
                                            contentDescription = null,
                                            tint = IndigoPrimary,
                                            modifier = Modifier.size(44.dp)
                                        )
                                        Text(
                                            text = "Abhi koi video saved nahi hai",
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                        )
                                        Text(
                                            text = "'In-App Class' se chapter ka MP4 download karo, ya upar se koi direct .mp4 link / phone video add karo!",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        } else {
                            items(offlineVideos, key = { it.id }) { vid ->
                                val badge = when (vid.sourceType) {
                                    OfflineVideoManager.SOURCE_GENERATED_MP4 -> "CLASS MP4 • ${vid.languageTag}"
                                    OfflineVideoManager.SOURCE_DOWNLOADED_URL -> "DOWNLOADED MP4"
                                    else -> "PHONE VIDEO"
                                }
                                Card(
                                    modifier = Modifier
                                        .widthIn(max = 680.dp)
                                        .fillMaxWidth()
                                        .clickable { onOpenLocalVideo(vid.id) },
                                    shape = RoundedCornerShape(18.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.35f))
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(50.dp)
                                                .clip(RoundedCornerShape(14.dp))
                                                .background(SuccessGreenTint),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(Icons.Rounded.PlayArrow, contentDescription = "Play video", tint = SuccessGreen, modifier = Modifier.size(30.dp))
                                        }
                                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                            Surface(color = SuccessGreenTint, shape = RoundedCornerShape(6.dp)) {
                                                Text(
                                                    text = badge,
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                    color = SuccessGreen,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                            Text(
                                                text = vid.title,
                                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = "${OfflineVideoManager.formatFileSize(vid.fileSizeBytes)} • ${OfflineVideoManager.formatDuration(vid.durationMs)}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        IconButton(
                                            onClick = {
                                                val file = File(vid.localFilePath)
                                                if (file.exists()) OfflineVideoManager.shareVideoFile(context, file, vid.title)
                                                else onMessage("File nahi mili.")
                                            },
                                            modifier = Modifier.size(48.dp)
                                        ) {
                                            Icon(Icons.Rounded.Share, contentDescription = "Share video")
                                        }
                                        IconButton(
                                            onClick = { onDeleteOfflineVideo(vid) },
                                            modifier = Modifier.size(48.dp)
                                        ) {
                                            Icon(Icons.Rounded.Delete, contentDescription = "Delete video", tint = ErrorRose)
                                        }
                                    }
                                }
                            }
                        }
                        item { Spacer(Modifier.height(14.dp)) }
                    }
                }

                VideoTab.YOUTUBE -> {
                    val videos = remember(selectedSubject) { VideoLibraryData.videosFor(selectedSubject) }
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        item {
                            Surface(
                                color = Color(0xFFFFF1F2),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth()
                            ) {
                                Text(
                                    text = "YouTube policy ke karan YouTube videos direct app mein download nahi ho sakte. Offline app video ke liye 'In-App Class' se MP4 download karo!",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF881337),
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }

                        item {
                            SubjectFilterRow(
                                selectedSubject = selectedSubject,
                                onSelect = { selectedSubject = it },
                                allLabel = "All (${VideoLibraryData.allVideos.size})"
                            )
                        }

                        items(videos, key = { it.id }) { vid ->
                            Card(
                                modifier = Modifier
                                    .widthIn(max = 680.dp)
                                    .fillMaxWidth()
                                    .clickable { VideoLaunchHelper.openVideoSearch(context, vid.searchQuery) },
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(48.dp)
                                            .clip(CircleShape)
                                            .background(Color(0xFFDC2626)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(Icons.Rounded.PlayArrow, contentDescription = "Watch on YouTube", tint = Color.White, modifier = Modifier.size(28.dp))
                                    }
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Surface(color = vid.subjectId.adaptiveTint(), shape = RoundedCornerShape(6.dp)) {
                                                Text(
                                                    text = vid.subjectId.shortCode,
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                    color = vid.subjectId.accentColor,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                            Text(
                                                text = "${vid.languageTag} • ${vid.durationHint}",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Text(vid.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                                        Text(vid.channelHint, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        }

                        item { Spacer(Modifier.height(14.dp)) }
                    }
                }
            }
        }
    }
}

@Composable
private fun SubjectFilterRow(
    selectedSubject: SubjectId?,
    onSelect: (SubjectId?) -> Unit,
    allLabel: String
) {
    LazyRow(
        modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            FilterChip(
                selected = selectedSubject == null,
                onClick = { onSelect(null) },
                label = { Text(allLabel) }
            )
        }
        items(SubjectId.entries) { sub ->
            FilterChip(
                selected = selectedSubject == sub,
                onClick = { onSelect(sub) },
                label = { Text(sub.title) }
            )
        }
    }
}

@Composable
private fun DownloadDirectMp4Dialog(
    defaultSubject: SubjectId,
    onDismiss: () -> Unit,
    onStartDownload: (url: String, title: String, subject: SubjectId) -> Unit
) {
    var url by remember { mutableStateOf("") }
    var title by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf(defaultSubject) }
    var errorText by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Direct .mp4 Video Download") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Kisi bhi direct .mp4 / .webm link ko paste karo — app ke andar offline save ho jayega. (YouTube links allowed nahi hain.)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Video Title (e.g. Atoms One-Shot)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = url,
                    onValueChange = {
                        url = it
                        errorText = null
                    },
                    label = { Text("Direct https://...mp4 Link") },
                    singleLine = true,
                    isError = errorText != null,
                    supportingText = errorText?.let { msg -> { Text(msg) } },
                    modifier = Modifier.fillMaxWidth()
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(SubjectId.entries) { sub ->
                        FilterChip(
                            selected = subject == sub,
                            onClick = { subject = sub },
                            label = { Text(sub.shortCode) }
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val trimmed = url.trim()
                    when {
                        trimmed.isBlank() -> errorText = "Link daalein."
                        OfflineVideoManager.isYouTubeUrl(trimmed) -> {
                            errorText = "YouTube link download nahi hoga — In-App Class use karein."
                        }
                        !trimmed.startsWith("http://", true) && !trimmed.startsWith("https://", true) -> {
                            errorText = "Valid https:// link daalein."
                        }
                        else -> onStartDownload(trimmed, title, subject)
                    }
                }
            ) {
                Text("Download")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
