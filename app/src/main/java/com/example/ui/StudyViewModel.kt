package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.ChapterProgressEntity
import com.example.data.OfflineVideoEntity
import com.example.data.QuizAttemptEntity
import com.example.data.QuizQuestion
import com.example.data.StudyLanguage
import com.example.data.StudyRepository
import com.example.data.SubjectId
import com.example.data.UserStatsEntity
import com.example.data.content.StudyContentCatalog
import com.example.video.OfflineVideoManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class BottomTab(val label: String) {
    HOME("Home"),
    HALWA("Math Halwa"),
    QUIZ("Quiz"),
    FUN("Fun Zone")
}

sealed interface AppDestination {
    data object Root : AppDestination
    data class SubjectHub(val subjectId: SubjectId) : AppDestination
    data class ChapterReader(val chapterId: String) : AppDestination
    data class HalwaLessonDetail(val lessonId: String) : AppDestination
    data class QuizPlay(val subjectId: SubjectId?) : AppDestination
    data object GrammarLab : AppDestination
    data class GrammarDetail(val chapterId: String) : AppDestination
    data object VideoLibrary : AppDestination
    data class WhiteboardPlayer(val chapterId: String) : AppDestination
    data class LocalVideoPlayer(val videoId: String) : AppDestination
}

data class StudyUiState(
    val chapterProgressMap: Map<String, ChapterProgressEntity> = emptyMap(),
    val completedHalwaIds: Set<String> = emptySet(),
    val quizAttempts: List<QuizAttemptEntity> = emptyList(),
    val seenQuizIds: Set<String> = emptySet(),
    val offlineVideos: List<OfflineVideoEntity> = emptyList(),
    val masteredFlashcardIds: Set<String> = emptySet(),
    val stats: UserStatsEntity = UserStatsEntity(),
    val preferredLanguage: StudyLanguage = StudyLanguage.HINGLISH,
    val toastMessage: String? = null
) {
    fun completedChaptersCount(subject: SubjectId? = null): Int {
        return chapterProgressMap.values.count {
            it.isCompleted && (subject == null || it.chapterId.startsWith(subject.prefixKey()))
        }
    }

    fun bestScorePercent(subjectKey: String): Int? {
        val matching = quizAttempts.filter { it.subjectKey == subjectKey && it.totalQuestions > 0 }
        if (matching.isEmpty()) return null
        return matching.maxOf { ((it.score.toFloat() / it.totalQuestions) * 100).toInt() }
    }

    fun attemptsCount(subjectKey: String): Int =
        quizAttempts.count { it.subjectKey == subjectKey }

    fun unseenQuestionsCount(subject: SubjectId?): Int {
        val pool = StudyContentCatalog.poolFor(subject)
        return pool.count { !seenQuizIds.contains(it.id) }
    }
}

private fun SubjectId.prefixKey(): String = when (this) {
    SubjectId.MATH -> "mth_"
    SubjectId.SCIENCE -> "sci_"
    SubjectId.SST -> "sst_"
    SubjectId.ENGLISH -> "eng_"
    SubjectId.HINDI -> "hin_"
}

class StudyViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = StudyRepository(AppDatabase.getInstance(application).studyDao())

    private val _selectedTab = MutableStateFlow(BottomTab.HOME)
    val selectedTab: StateFlow<BottomTab> = _selectedTab.asStateFlow()

    private val _backStack = MutableStateFlow<List<AppDestination>>(listOf(AppDestination.Root))
    val backStack: StateFlow<List<AppDestination>> = _backStack.asStateFlow()

    private val _preferredLanguage = MutableStateFlow(StudyLanguage.HINGLISH)
    private val _toastMessage = MutableStateFlow<String?>(null)

    private val baseDataFlow = combine(
        repository.chapterProgressFlow,
        repository.halwaProgressFlow,
        repository.quizAttemptsFlow,
        repository.seenQuizQuestionsFlow,
        repository.flashcardMasteryFlow
    ) { chapters, halwa, quizzes, seen, flashcards ->
        StudyUiState(
            chapterProgressMap = chapters.associateBy { it.chapterId },
            completedHalwaIds = halwa.filter { it.isCompleted }.map { it.lessonId }.toSet(),
            quizAttempts = quizzes,
            seenQuizIds = seen.map { it.questionId }.toSet(),
            masteredFlashcardIds = flashcards.filter { it.mastered }.map { it.flashcardId }.toSet()
        )
    }

    val uiState: StateFlow<StudyUiState> = combine(
        baseDataFlow,
        repository.offlineVideosFlow,
        repository.userStatsFlow,
        _preferredLanguage,
        _toastMessage
    ) { base, offlineVideos, stats, lang, toast ->
        base.copy(
            offlineVideos = offlineVideos,
            stats = stats ?: UserStatsEntity(),
            preferredLanguage = lang,
            toastMessage = toast
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = StudyUiState()
    )

    fun selectTab(tab: BottomTab) {
        _selectedTab.value = tab
        _backStack.value = listOf(AppDestination.Root)
    }

    fun selectLanguage(lang: StudyLanguage) {
        _preferredLanguage.value = lang
    }

    fun navigateTo(destination: AppDestination) {
        _backStack.value = _backStack.value + destination
        if (destination is AppDestination.ChapterReader) {
            viewModelScope.launch { repository.markChapterOpened(destination.chapterId) }
        }
    }

    fun navigateBack(): Boolean {
        val current = _backStack.value
        return if (current.size > 1) {
            _backStack.value = current.dropLast(1)
            true
        } else {
            false
        }
    }

    fun toggleBookmark(chapterId: String) {
        viewModelScope.launch {
            repository.toggleBookmark(chapterId)
            val nowBookmarked = uiState.value.chapterProgressMap[chapterId]?.isBookmarked != true
            showToast(if (nowBookmarked) "Bookmark ho gaya!" else "Bookmark hata diya")
        }
    }

    fun toggleChapterComplete(chapterId: String) {
        viewModelScope.launch {
            val done = repository.toggleChapterCompleted(chapterId)
            showToast(if (done) "Shabash! +25 XP mile 🎉" else "Chapter unchecked")
        }
    }

    fun completeHalwaLesson(lessonId: String) {
        viewModelScope.launch {
            val already = uiState.value.completedHalwaIds.contains(lessonId)
            if (!already) {
                repository.markHalwaLessonCompleted(lessonId)
                showToast("Math Halwa Mastered! +30 XP 🥣")
            }
        }
    }

    fun saveQuizResult(subjectId: SubjectId?, score: Int, total: Int, answeredQuestions: List<QuizQuestion>) {
        val key = subjectId?.name ?: "MIXED"
        viewModelScope.launch {
            repository.markQuestionsSeen(answeredQuestions)
            val xp = repository.saveQuizAttempt(key, score, total)
            showToast("Quiz complete! +$xp XP earned 🏆")
        }
    }

    fun resetQuizDeck(subjectId: SubjectId?) {
        viewModelScope.launch {
            repository.resetSeenQuestions(subjectId)
            showToast("Fresh question deck reset ho gaya! 🔄")
        }
    }

    fun toggleFlashcardMastered(flashcardId: String, mastered: Boolean) {
        viewModelScope.launch {
            repository.setFlashcardMastered(flashcardId, mastered)
            if (mastered) showToast("Yaad ho gaya! +5 XP ⭐")
        }
    }

    fun recordFunWin(bonusXp: Int = 20) {
        viewModelScope.launch {
            repository.recordFunGameWin(bonusXp)
            showToast("Champion! +$bonusXp XP 🎉")
        }
    }

    fun saveOfflineVideo(video: OfflineVideoEntity) {
        viewModelScope.launch {
            repository.upsertOfflineVideo(video)
        }
    }

    fun deleteOfflineVideo(video: OfflineVideoEntity) {
        viewModelScope.launch {
            OfflineVideoManager.deleteLocalFile(video.localFilePath)
            repository.deleteOfflineVideo(video.id)
            showToast("Video delete ho gaya.")
        }
    }

    fun showToast(message: String) {
        _toastMessage.value = message
    }

    fun consumeToast() {
        _toastMessage.value = null
    }
}
