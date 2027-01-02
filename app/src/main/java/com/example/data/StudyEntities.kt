package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chapter_progress")
data class ChapterProgressEntity(
    @PrimaryKey val chapterId: String,
    val isBookmarked: Boolean = false,
    val isCompleted: Boolean = false,
    val lastOpenedAt: Long = 0L
)

@Entity(tableName = "halwa_progress")
data class HalwaProgressEntity(
    @PrimaryKey val lessonId: String,
    val isCompleted: Boolean = false,
    val completedAt: Long = 0L
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subjectKey: String,
    val score: Int,
    val totalQuestions: Int,
    val xpEarned: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "flashcard_mastery")
data class FlashcardMasteryEntity(
    @PrimaryKey val flashcardId: String,
    val mastered: Boolean = true
)

@Entity(tableName = "seen_quiz_questions")
data class SeenQuizQuestionEntity(
    @PrimaryKey val questionId: String,
    val subjectKey: String,
    val seenAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "offline_videos")
data class OfflineVideoEntity(
    @PrimaryKey val id: String,
    val title: String,
    val subjectKey: String,
    val sourceType: String,
    val chapterId: String? = null,
    val localFilePath: String,
    val sourceUrl: String = "",
    val fileSizeBytes: Long = 0L,
    val durationMs: Long = 0L,
    val languageTag: String = "HI-EN",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "user_stats")
data class UserStatsEntity(
    @PrimaryKey val id: Int = 1,
    val totalXp: Int = 0,
    val streakDays: Int = 1,
    val lastStudyEpochDay: Long = 0L,
    val funGamesWon: Int = 0
)
