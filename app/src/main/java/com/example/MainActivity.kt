package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.content.StudyContentCatalog
import com.example.ui.AppDestination
import com.example.ui.BottomTab
import com.example.ui.StudyViewModel
import com.example.ui.screens.ChapterReaderScreen
import com.example.ui.screens.EnglishGrammarLabScreen
import com.example.ui.screens.FunZoneScreen
import com.example.ui.screens.GrammarChapterDetailScreen
import com.example.ui.screens.HalwaLessonDetailScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LocalVideoPlayerScreen
import com.example.ui.screens.MathHalwaZoneScreen
import com.example.ui.screens.QuizHubScreen
import com.example.ui.screens.QuizPlayScreen
import com.example.ui.screens.SubjectHubScreen
import com.example.ui.screens.VideoLibraryScreen
import com.example.ui.screens.WhiteboardVideoPlayerScreen
import com.example.ui.theme.Class9GuruTheme
import com.example.ui.theme.HalwaAmber
import com.example.video.OfflineVideoManager

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Class9GuruTheme {
                Class9GuruApp()
            }
        }
    }
}

@Composable
fun Class9GuruApp(viewModel: StudyViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val backStack by viewModel.backStack.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.toastMessage) {
        val msg = uiState.toastMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.consumeToast()
        }
    }

    val currentDest = backStack.lastOrNull() ?: AppDestination.Root
    val showTopLevelNav = currentDest is AppDestination.Root

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (showTopLevelNav && !useRail) {
                    NavigationBar(
                        windowInsets = WindowInsets.navigationBars,
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 3.dp
                    ) {
                        BottomTab.entries.forEach { tab ->
                            val selected = selectedTab == tab
                            val (selectedIcon, unselectedIcon) = tabIcons(tab)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) selectedIcon else unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) },
                                colors = if (tab == BottomTab.HALWA) {
                                    NavigationBarItemDefaults.colors(
                                        selectedIconColor = HalwaAmber,
                                        selectedTextColor = HalwaAmber
                                    )
                                } else NavigationBarItemDefaults.colors(),
                                modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showTopLevelNav && useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier
                            .fillMaxHeight()
                            .windowInsetsPadding(WindowInsets.navigationBars)
                    ) {
                        BottomTab.entries.forEach { tab ->
                            val selected = selectedTab == tab
                            val (selectedIcon, unselectedIcon) = tabIcons(tab)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) selectedIcon else unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) },
                                modifier = Modifier.testTag("rail_tab_${tab.name.lowercase()}")
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    when (val dest = currentDest) {
                        is AppDestination.Root -> {
                            Crossfade(targetState = selectedTab, label = "tab_crossfade") { tab ->
                                when (tab) {
                                    BottomTab.HOME -> HomeScreen(
                                        uiState = uiState,
                                        onSubjectClick = { viewModel.navigateTo(AppDestination.SubjectHub(it)) },
                                        onOpenMathHalwa = { viewModel.selectTab(BottomTab.HALWA) },
                                        onOpenGrammarLab = { viewModel.navigateTo(AppDestination.GrammarLab) },
                                        onOpenVideos = { viewModel.navigateTo(AppDestination.VideoLibrary) },
                                        onOpenQuiz = { viewModel.selectTab(BottomTab.QUIZ) },
                                        onOpenFunZone = { viewModel.selectTab(BottomTab.FUN) },
                                        onOpenChapter = { viewModel.navigateTo(AppDestination.ChapterReader(it)) }
                                    )
                                    BottomTab.HALWA -> MathHalwaZoneScreen(
                                        uiState = uiState,
                                        onOpenLesson = { viewModel.navigateTo(AppDestination.HalwaLessonDetail(it)) }
                                    )
                                    BottomTab.QUIZ -> QuizHubScreen(
                                        uiState = uiState,
                                        onStartQuiz = { viewModel.navigateTo(AppDestination.QuizPlay(it)) },
                                        onResetDeck = { viewModel.resetQuizDeck(it) }
                                    )
                                    BottomTab.FUN -> FunZoneScreen(
                                        uiState = uiState,
                                        onToggleFlashcardMastered = { id, m -> viewModel.toggleFlashcardMastered(id, m) },
                                        onGameWon = { xp -> viewModel.recordFunWin(xp) }
                                    )
                                }
                            }
                        }

                        is AppDestination.SubjectHub -> SubjectHubScreen(
                            subjectId = dest.subjectId,
                            uiState = uiState,
                            onBack = { viewModel.navigateBack() },
                            onOpenChapter = { viewModel.navigateTo(AppDestination.ChapterReader(it)) },
                            onToggleBookmark = { viewModel.toggleBookmark(it) },
                            onStartSubjectQuiz = { viewModel.navigateTo(AppDestination.QuizPlay(it)) },
                            onOpenMathHalwa = { viewModel.selectTab(BottomTab.HALWA) },
                            onOpenGrammarLab = { viewModel.navigateTo(AppDestination.GrammarLab) },
                            onOpenFunZone = { viewModel.selectTab(BottomTab.FUN) }
                        )

                        is AppDestination.ChapterReader -> {
                            val chapter = StudyContentCatalog.chapterById(dest.chapterId)
                            if (chapter != null) {
                                val prog = uiState.chapterProgressMap[chapter.id]
                                ChapterReaderScreen(
                                    chapter = chapter,
                                    selectedLanguage = uiState.preferredLanguage,
                                    onSelectLanguage = { viewModel.selectLanguage(it) },
                                    isBookmarked = prog?.isBookmarked == true,
                                    isCompleted = prog?.isCompleted == true,
                                    onBack = { viewModel.navigateBack() },
                                    onToggleBookmark = { viewModel.toggleBookmark(chapter.id) },
                                    onToggleComplete = { viewModel.toggleChapterComplete(chapter.id) },
                                    onStartQuiz = { viewModel.navigateTo(AppDestination.QuizPlay(it)) },
                                    onOpenInAppVideo = { chId -> viewModel.navigateTo(AppDestination.WhiteboardPlayer(chId)) },
                                    onMessage = { viewModel.showToast(it) }
                                )
                            } else {
                                LaunchedEffect(dest.chapterId) { viewModel.navigateBack() }
                            }
                        }

                        is AppDestination.HalwaLessonDetail -> {
                            val lesson = StudyContentCatalog.halwaLessonById(dest.lessonId)
                            if (lesson != null) {
                                HalwaLessonDetailScreen(
                                    lesson = lesson,
                                    selectedLanguage = uiState.preferredLanguage,
                                    onSelectLanguage = { viewModel.selectLanguage(it) },
                                    isCompleted = uiState.completedHalwaIds.contains(lesson.id),
                                    onBack = { viewModel.navigateBack() },
                                    onMarkMastered = { viewModel.completeHalwaLesson(lesson.id) }
                                )
                            } else {
                                LaunchedEffect(dest.lessonId) { viewModel.navigateBack() }
                            }
                        }

                        is AppDestination.QuizPlay -> QuizPlayScreen(
                            subjectId = dest.subjectId,
                            seenIds = uiState.seenQuizIds,
                            onBack = { viewModel.navigateBack() },
                            onQuizFinished = { score, total, answered ->
                                viewModel.saveQuizResult(dest.subjectId, score, total, answered)
                            },
                            onResetDeck = { viewModel.resetQuizDeck(dest.subjectId) }
                        )

                        is AppDestination.GrammarLab -> EnglishGrammarLabScreen(
                            selectedLanguage = uiState.preferredLanguage,
                            onSelectLanguage = { viewModel.selectLanguage(it) },
                            onBack = { viewModel.navigateBack() },
                            onOpenChapter = { viewModel.navigateTo(AppDestination.GrammarDetail(it)) },
                            onStartEnglishQuiz = {
                                viewModel.navigateTo(AppDestination.QuizPlay(com.example.data.SubjectId.ENGLISH))
                            }
                        )

                        is AppDestination.GrammarDetail -> {
                            val grammarCh = StudyContentCatalog.grammarChapterById(dest.chapterId)
                            if (grammarCh != null) {
                                GrammarChapterDetailScreen(
                                    chapter = grammarCh,
                                    selectedLanguage = uiState.preferredLanguage,
                                    onSelectLanguage = { viewModel.selectLanguage(it) },
                                    onBack = { viewModel.navigateBack() },
                                    onStartQuiz = { viewModel.navigateTo(AppDestination.QuizPlay(it)) }
                                )
                            } else {
                                LaunchedEffect(dest.chapterId) { viewModel.navigateBack() }
                            }
                        }

                        is AppDestination.VideoLibrary -> VideoLibraryScreen(
                            selectedLanguage = uiState.preferredLanguage,
                            onSelectLanguage = { viewModel.selectLanguage(it) },
                            offlineVideos = uiState.offlineVideos,
                            onOpenWhiteboardPlayer = { chId -> viewModel.navigateTo(AppDestination.WhiteboardPlayer(chId)) },
                            onOpenLocalVideo = { vidId -> viewModel.navigateTo(AppDestination.LocalVideoPlayer(vidId)) },
                            onSaveOfflineVideo = { viewModel.saveOfflineVideo(it) },
                            onDeleteOfflineVideo = { viewModel.deleteOfflineVideo(it) },
                            onMessage = { viewModel.showToast(it) },
                            onBack = { viewModel.navigateBack() }
                        )

                        is AppDestination.WhiteboardPlayer -> {
                            val chapter = StudyContentCatalog.chapterById(dest.chapterId)
                            if (chapter != null) {
                                val expectedId = OfflineVideoManager.generatedVideoId(chapter.id, uiState.preferredLanguage)
                                val existingVideo = uiState.offlineVideos.find { it.id == expectedId }
                                WhiteboardVideoPlayerScreen(
                                    chapter = chapter,
                                    selectedLanguage = uiState.preferredLanguage,
                                    onSelectLanguage = { viewModel.selectLanguage(it) },
                                    existingOfflineVideo = existingVideo,
                                    onVideoSaved = { viewModel.saveOfflineVideo(it) },
                                    onPlayOfflineMp4 = { vidId -> viewModel.navigateTo(AppDestination.LocalVideoPlayer(vidId)) },
                                    onMessage = { viewModel.showToast(it) },
                                    onBack = { viewModel.navigateBack() }
                                )
                            } else {
                                LaunchedEffect(dest.chapterId) { viewModel.navigateBack() }
                            }
                        }

                        is AppDestination.LocalVideoPlayer -> {
                            val video = uiState.offlineVideos.find { it.id == dest.videoId }
                            if (video != null) {
                                LocalVideoPlayerScreen(
                                    video = video,
                                    onDelete = { viewModel.deleteOfflineVideo(it) },
                                    onMessage = { viewModel.showToast(it) },
                                    onBack = { viewModel.navigateBack() }
                                )
                            } else {
                                LaunchedEffect(dest.videoId) { viewModel.navigateBack() }
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun tabIcons(tab: BottomTab) = when (tab) {
    BottomTab.HOME -> Icons.Rounded.Home to Icons.Outlined.Home
    BottomTab.HALWA -> Icons.Rounded.AutoAwesome to Icons.Outlined.AutoAwesome
    BottomTab.QUIZ -> Icons.Rounded.Quiz to Icons.Outlined.Quiz
    BottomTab.FUN -> Icons.Rounded.SportsEsports to Icons.Outlined.SportsEsports
}
