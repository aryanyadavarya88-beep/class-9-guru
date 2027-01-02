package com.example.data

import kotlinx.coroutines.flow.Flow
import java.util.concurrent.TimeUnit

class StudyRepository(private val dao: StudyDao) {

    val chapterProgressFlow: Flow<List<ChapterProgressEntity>> = dao.observeChapterProgress()
    val halwaProgressFlow: Flow<List<HalwaProgressEntity>> = dao.observeHalwaProgress()
    val quizAttemptsFlow: Flow<List<QuizAttemptEntity>> = dao.observeQuizAttempts()
    val seenQuizQuestionsFlow: Flow<List<SeenQuizQuestionEntity>> = dao.observeSeenQuizQuestions()
    val offlineVideosFlow: Flow<List<OfflineVideoEntity>> = dao.observeOfflineVideos()
    val flashcardMasteryFlow: Flow<List<FlashcardMasteryEntity>> = dao.observeFlashcardMastery()
    val userStatsFlow: Flow<UserStatsEntity?> = dao.observeUserStats()

    suspend fun toggleBookmark(chapterId: String) {
        val existing = dao.getChapterProgress(chapterId)
        val updated = existing?.copy(isBookmarked = !existing.isBookmarked)
            ?: ChapterProgressEntity(chapterId = chapterId, isBookmarked = true)
        dao.upsertChapterProgress(updated)
    }

    suspend fun markChapterOpened(chapterId: String) {
        val existing = dao.getChapterProgress(chapterId)
        val updated = existing?.copy(lastOpenedAt = System.currentTimeMillis())
            ?: ChapterProgressEntity(chapterId = chapterId, lastOpenedAt = System.currentTimeMillis())
        dao.upsertChapterProgress(updated)
    }

    suspend fun toggleChapterCompleted(chapterId: String): Boolean {
        val existing = dao.getChapterProgress(chapterId)
        val newState = !(existing?.isCompleted ?: false)
        val updated = existing?.copy(isCompleted = newState, lastOpenedAt = System.currentTimeMillis())
            ?: ChapterProgressEntity(
                chapterId = chapterId,
                isCompleted = newState,
                lastOpenedAt = System.currentTimeMillis()
            )
        dao.upsertChapterProgress(updated)
        if (newState) addXpAndTouchStreak(25)
        return newState
    }

    suspend fun markHalwaLessonCompleted(lessonId: String) {
        dao.upsertHalwaProgress(
            HalwaProgressEntity(
                lessonId = lessonId,
                isCompleted = true,
                completedAt = System.currentTimeMillis()
            )
        )
        addXpAndTouchStreak(30)
    }

    suspend fun saveQuizAttempt(subjectKey: String, score: Int, total: Int): Int {
        val xp = (score * 10) + if (score == total && total > 0) 20 else 5
        dao.insertQuizAttempt(
            QuizAttemptEntity(
                subjectKey = subjectKey,
                score = score,
                totalQuestions = total,
                xpEarned = xp
            )
        )
        addXpAndTouchStreak(xp)
        return xp
    }

    suspend fun markQuestionsSeen(questions: List<QuizQuestion>) {
        if (questions.isEmpty()) return
        val now = System.currentTimeMillis()
        dao.insertSeenQuizQuestions(
            questions.map { q ->
                SeenQuizQuestionEntity(
                    questionId = q.id,
                    subjectKey = q.subjectId.name,
                    seenAt = now
                )
            }
        )
    }

    suspend fun resetSeenQuestions(subjectId: SubjectId?) {
        if (subjectId == null) dao.clearAllSeenQuestions()
        else dao.clearSeenForSubject(subjectId.name)
    }

    suspend fun upsertOfflineVideo(video: OfflineVideoEntity) {
        dao.upsertOfflineVideo(video)
    }

    suspend fun deleteOfflineVideo(videoId: String) {
        dao.deleteOfflineVideo(videoId)
    }

    suspend fun setFlashcardMastered(flashcardId: String, mastered: Boolean) {
        dao.upsertFlashcardMastery(FlashcardMasteryEntity(flashcardId = flashcardId, mastered = mastered))
        if (mastered) addXpAndTouchStreak(5)
    }

    suspend fun recordFunGameWin(bonusXp: Int = 20) {
        val current = dao.getUserStats() ?: UserStatsEntity()
        val today = currentEpochDay()
        val newStreak = computeNewStreak(current, today)
        dao.upsertUserStats(
            current.copy(
                totalXp = current.totalXp + bonusXp,
                streakDays = newStreak,
                lastStudyEpochDay = today,
                funGamesWon = current.funGamesWon + 1
            )
        )
    }

    private suspend fun addXpAndTouchStreak(xpDelta: Int) {
        val current = dao.getUserStats() ?: UserStatsEntity()
        val today = currentEpochDay()
        val newStreak = computeNewStreak(current, today)
        dao.upsertUserStats(
            current.copy(
                totalXp = current.totalXp + xpDelta,
                streakDays = newStreak,
                lastStudyEpochDay = today
            )
        )
    }

    private fun currentEpochDay(): Long =
        TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis())

    private fun computeNewStreak(current: UserStatsEntity, today: Long): Int {
        return when {
            current.lastStudyEpochDay == 0L -> 1
            current.lastStudyEpochDay == today -> current.streakDays.coerceAtLeast(1)
            current.lastStudyEpochDay == today - 1L -> current.streakDays + 1
            else -> 1
        }
    }
}
